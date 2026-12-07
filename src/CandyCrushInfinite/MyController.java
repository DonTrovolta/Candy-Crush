package CandyCrushInfinite;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class MyController {

    @FXML
    private Label lblOutput;
    @FXML
    private TextField txtFieldName;

    private Stage mainWindow;

    public void setMainWindow(Stage stage) {
        this.mainWindow = stage;
    }

    @FXML
    void onButton11(ActionEvent event) {
        lblOutput.setText("1");
    }

    @FXML
    void onButton12(ActionEvent event) {
        lblOutput.setText("2");
    }

    @FXML
    void onButton13(ActionEvent event) {
        lblOutput.setText("3");
    }

    @FXML
    void onButton21(ActionEvent event) {
        lblOutput.setText("4");
    }

    @FXML
    void onButton22(ActionEvent event) {
        lblOutput.setText("5");
    }

    @FXML
    void onButton23(ActionEvent event) {
        lblOutput.setText("6");
    }

    @FXML
    void onButton31(ActionEvent event) {
        lblOutput.setText("7");
    }

    @FXML
    void onButton32(ActionEvent event) {
        lblOutput.setText("8");
    }

    @FXML
    void onButton33(ActionEvent event) {
        lblOutput.setText("9");
    }

    @FXML
    void onBtnClick(ActionEvent event) {
        mainWindow.setTitle(txtFieldName.getText());
    }

    @FXML
    void onCandyClick(ActionEvent event) {
        lblOutput.setText("You clicked the candy!");
    }

}
