package at.fh.burgenland.controller;

import be.tarsos.dsp.AudioDispatcher;
import be.tarsos.dsp.AudioEvent;
import be.tarsos.dsp.AudioProcessor;
import be.tarsos.dsp.io.jvm.AudioDispatcherFactory;
import be.tarsos.dsp.pitch.PitchProcessor;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import javax.sound.sampled.LineUnavailableException;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class TarsosController implements Initializable {

  private Stage stage;
  private Scene scene;
  private Parent root;

  @FXML
  private Label current;

  @FXML
  private Canvas canvas;

  private volatile float currentPitch = -1;
  private volatile double currentDb = Double.NEGATIVE_INFINITY;

  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    startAudioProcessing();
  }

  private void startAudioProcessing() {
    new Thread(() -> {
      try {
        int sampleRate = 44100;
        int bufferSize = 2048;
        int overlap = 0;

        AudioDispatcher dispatcher = AudioDispatcherFactory.fromDefaultMicrophone(sampleRate, bufferSize, overlap);

        dispatcher.addAudioProcessor(new PitchProcessor(
            PitchProcessor.PitchEstimationAlgorithm.YIN,
            sampleRate,
            bufferSize,
            (result, audioEvent) -> {
              currentPitch = result.getPitch();
              updateCanvas();
            }
        ));

        dispatcher.addAudioProcessor(new AudioProcessor() {
          @Override
          public boolean process(AudioEvent audioEvent) {
            float[] buffer = audioEvent.getFloatBuffer();
            double rms = 0;
            for (float sample : buffer) {
              rms += sample * sample;
            }
            rms = Math.sqrt(rms / buffer.length);
            currentDb = 20.0 * Math.log10(rms);
            updateCanvas();
            return true;
          }

          @Override
          public void processingFinished() {}
        });

        dispatcher.run();
      } catch (LineUnavailableException e) {
        e.printStackTrace();
      }
    }).start();
  }

  private void updateCanvas() {
    if (currentPitch == -1 || Double.isInfinite(currentDb)) return;
    Platform.runLater(() -> {
      GraphicsContext gc = canvas.getGraphicsContext2D();

      double canvasWidth = canvas.getWidth();
      double canvasHeight = canvas.getHeight();

      double maxFreq = 1000.0;
      double x = Math.min(currentPitch, maxFreq) / maxFreq * canvasWidth;

      double minDb = -80;
      double maxDb = 0;
      double y = (1 - (currentDb - minDb) / (maxDb - minDb)) * canvasHeight;

      gc.setFill(new Color(1, 1, 1, 0.05));
      gc.fillRect(0, 0, canvasWidth, canvasHeight);

      gc.setFill(Color.DEEPPINK);
      gc.fillOval(x - 3, y - 3, 6, 6);

      current.setText("current value: "+ String.format("Freq: %.1f Hz, dB: %.1f", currentPitch, currentDb));
    });
  }

  public void switchWelcome(ActionEvent event) throws IOException {
    Parent root = FXMLLoader.load(getClass().getResource("../welcome.fxml"));
    stage = (Stage)((Node)event.getSource()).getScene().getWindow();
    scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
  }


}
