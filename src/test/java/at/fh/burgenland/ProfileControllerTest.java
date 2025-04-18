package at.fh.burgenland;

import at.fh.burgenland.controller.ProfileController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.framework.junit5.Start;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ApplicationExtension.class)
public class ProfileControllerTest {

  private ProfileController controller;

  @Start
  public void start(Stage stage) throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/fh/burgenland/profile.fxml"));
    AnchorPane root = loader.load();
    controller = loader.getController();
    Scene scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
  }

  @BeforeEach
  void setup() {
    // Optional setup
  }

  @Test
  void testSubmitWithEmptyFields(FxRobot robot) {
    robot.clickOn("#submit");
    assertEquals("Bitte füllen Sie alle Felder aus.", controller.errorMessage.getText());
  }

  @Test
  void testInvalidAgeInput(FxRobot robot) {
    robot.clickOn("#nameField").write("Max");
    robot.clickOn("#ageField").write("abc");
    robot.clickOn("#genderChoiceBox").clickOn("Mann");
    robot.clickOn("#submit");

    assertEquals("Bitte geben Sie eine gültige Zahl ein.", controller.errorMessage.getText());
  }

  @Test
  void testClearButton(FxRobot robot) {
    robot.clickOn("#nameField").write("Anna");
    robot.clickOn("#ageField").write("25");
    robot.clickOn("#genderChoiceBox").clickOn("Frau");

    robot.clickOn("#clear");

    assertEquals("", controller.nameField.getText());
    assertEquals("", controller.ageField.getText());
    assertNull(controller.genderChoiceBox.getValue());
  }
}
