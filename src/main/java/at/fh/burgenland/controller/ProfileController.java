package at.fh.burgenland.controller;

import at.fh.burgenland.model.Profile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ProfileController implements Initializable {

  public Button clear;
  public Button submit;
  private Stage stage;
  private Scene scene;
  private Parent root;


  @FXML
  public TextField nameField;

  @FXML
  public TextField ageField;

  @FXML
  public ChoiceBox<String> genderChoiceBox;

  @FXML
  public Label errorMessage;


  private String[] gender = {"Mann", "Frau"};


  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    genderChoiceBox.getItems().addAll(gender);
  }

  public void switchWelcome(ActionEvent event) throws IOException {
    Parent root = FXMLLoader.load(getClass().getResource("../welcome.fxml"));
    stage = (Stage)((Node)event.getSource()).getScene().getWindow();
    scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
  }

  public void submit(ActionEvent event){
    if(isValid()){
      errorMessage.setText("Bitte füllen Sie alle Felder aus.");
      return;
    }
    Boolean isAdult = isAdult(ageField.getText());
    if(isAdult==null){
      return;
    }
    Profile p = new Profile(isAdult, nameField.getText(), genderChoiceBox.getValue());
    System.out.println(p);
  }

  public void clear(ActionEvent event){
    nameField.clear();
    ageField.clear();
    genderChoiceBox.setValue(null);
  }
  private Boolean isAdult(String age) {
    try {
      int ageInt = Integer.parseInt(age);
      return ageInt >= 18;
    } catch (NumberFormatException e) {
      errorMessage.setText("Bitte geben Sie eine gültige Zahl ein.");
    }
    return null;
  }
  private boolean isValid() {
    if (nameField.getText().isEmpty() || ageField.getText().isEmpty() || genderChoiceBox.getValue() == null) {
      return true;
    }
    return false;
  }

}
