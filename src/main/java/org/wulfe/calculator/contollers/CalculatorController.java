package org.wulfe.calculator.contollers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import org.wulfe.calculator.models.CalculatorModel;

public class CalculatorController {

    @FXML
    private Button addButton;

    @FXML
    private Button backspaceButton;

    @FXML
    private Button clearButton;

    @FXML
    private Button clearEntryButton;

    @FXML
    private TextField displayField;

    @FXML
    private Button divideButton;

    @FXML
    private Button dotButton;

    @FXML
    private Button eightBitton;

    @FXML
    private Button fiveButton;

    @FXML
    private Button fourButton;

    @FXML
    private Button inverseButton;

    @FXML
    private Button multiplyButton;

    @FXML
    private Button negateButton;

    @FXML
    private Button nineButton;

    @FXML
    private Button oneButton;

    @FXML
    private Button percentButton;

    @FXML
    private Button resultButton;

    @FXML
    private Button sevenButton;

    @FXML
    private Button sixButton;

    @FXML
    private Button sqrtButton;

    @FXML
    private Button squareButton;

    @FXML
    private Button subtractButton;

    @FXML
    private Button threeButton;

    @FXML
    private Button twoButton;

    @FXML
    private Button zeroButton;

    CalculatorModel calculator = new CalculatorModel();

    @FXML
    void onZeroButtonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("0");
        }
    }

    @FXML
    void onOneButtonClicked(ActionEvent event) {
        if (!displayField.getText().equals("0")) {
            displayField.appendText("1");
        } else {
            displayField.setText("1");
        }
    }

    @FXML
    void onTwoButtonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("2");
        } else {
            displayField.setText("2");
        }
    }

    @FXML
    void onTheeButtonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("3");
        } else {
            displayField.setText("3");
        }
    }

    @FXML
    void onFourButtonClicked(ActionEvent event) {
        if (!displayField.getText().equals("0")) {
            displayField.appendText("4");
        } else {
            displayField.setText("4");
        }
    }

    @FXML
    void onFiveButtonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("5");
        } else {
            displayField.setText("5");
        }
    }

    @FXML
    void onSixButtonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("6");
        } else {
            displayField.setText("6");
        }
    }

    @FXML
    void onSevenButtonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("7");
        } else {
            displayField.setText("7");
        }
    }

    @FXML
    void onEightBittonClicked(ActionEvent event) {
        if(!displayField.getText().equals("0")) {
            displayField.appendText("8");
        } else {
            displayField.setText("8");
        }
    }

    @FXML
    void onNineButtonClicked(ActionEvent event) {
        if (!displayField.getText().equals("0")) {
            displayField.appendText("9");
        } else {
            displayField.setText("9");
        }
    }

    @FXML
    void onAddButtonClicked(ActionEvent event) {
        try {
            double value = Double.parseDouble(displayField.getText());
            calculator.processInput(value, "+");
            displayField.clear();
        } catch (ArithmeticException e) {
            displayField.setText("Ошибка: деление на 0");
        }
    }

    @FXML
    void onBackspaceButtonClicked(ActionEvent event) {
        String currentText = displayField.getText();
        if (currentText == null || currentText.equals("0") || currentText.length() <= 1) {
            displayField.setText("0");
        } else {
            displayField.setText(currentText.substring(0, currentText.length() - 1));
        }
    }

    @FXML
    void onClearButtonClicked(ActionEvent event) {
        displayField.setText("0");
        calculator.clear();
    }

    @FXML
    void onClearEntryButtonClicked(ActionEvent event) {
        displayField.setText("0");
    }

    @FXML
    void onDivideButtonClicked(ActionEvent event) {
        try {
            if (displayField.getText().isEmpty()) {
                return;
            }
            double value = Double.parseDouble(displayField.getText());
            calculator.processInput(value, "/");
            displayField.clear();
        } catch (ArithmeticException e) {
            displayField.setText("Ошибка: деление на 0");
        }
    }

    @FXML
    void onDotButtonClicked(ActionEvent event) {
        String currentText = displayField.getText();
        if(currentText.contains(".")) {
            return;
        }
        displayField.appendText(".");
    }

    @FXML
    void onNegateButtonClicked(ActionEvent event) {
        if (displayField.getText().equals("0")) {
            return;
        }
        double value = Double.parseDouble(displayField.getText());
        value = -value;
        if (value == (long) value) {
            displayField.setText(String.valueOf((long) value));
        } else {
            displayField.setText(String.valueOf(value));
        }
    }

    @FXML
    void onMultiplyButtonClicked(ActionEvent event) {
        try {
            double value = Double.parseDouble(displayField.getText());
            calculator.processInput(value, "*");
            displayField.clear();
        } catch (ArithmeticException e) {
            displayField.setText("Ошибка: деление на 0");
        }
    }

    @FXML
    void onInverseButtonClicked(ActionEvent event) {
        if (displayField.getText().equals("0")) {
            return;
        }
        double value = Double.parseDouble(displayField.getText());
        if (value == (long) value) {
            displayField.setText(String.valueOf((long) 1 / value));
        } else {
            displayField.setText(String.valueOf(1 / value));
        }
    }

    @FXML
    void onPercentButtonClicked(ActionEvent event) {
        if (displayField.getText().equals("0")) {
            return;
        }
        double value = Double.parseDouble(displayField.getText());
        if (value == (long) value) {
            displayField.setText(String.valueOf((long) value / 100));
        } else {
            displayField.setText(String.valueOf(value / 100));
        }
    }

    @FXML
    void onResultButtonClicked(ActionEvent event) {
        try {
            double value = Double.parseDouble(displayField.getText());
            double result = calculator.processEquals(value);

            if (result == (long) result) {
                displayField.setText(String.valueOf((long) result));
            } else {
                displayField.setText(String.valueOf(result));
            }
        } catch (ArithmeticException e) {
            displayField.setText("Ошибка: деление на 0");
            calculator.clear();
        }
    }

    @FXML
    void onSqrtButtonClicked(ActionEvent event) {
        if (displayField.getText().equals("0") || Double.parseDouble(displayField.getText()) < 0) {
            return;
        }
        double value = Double.parseDouble(displayField.getText());
        value = Math.sqrt(value);
        if (value == (long) value) {
            displayField.setText(String.valueOf((long) value));
        }
        else {
            displayField.setText(String.valueOf(value));
        }
    }

    @FXML
    void onSquareButtonClicked(ActionEvent event) {
        if (displayField.getText().equals("0")) {
            return;
        }
        double value = Double.parseDouble(displayField.getText());
        value *= value;
        if (value == (long) value) {
            displayField.setText(String.valueOf((long) value));
        } else {
            displayField.setText(String.valueOf(value));
        }
    }

    @FXML
    void onSubtractButtonClicked(ActionEvent event) {
        try {
            double value = Double.parseDouble(displayField.getText());
            calculator.processInput(value, "-");
            displayField.clear();
        } catch (ArithmeticException e) {
            displayField.setText("Ошибка: деление на 0");
        }
    }
}
