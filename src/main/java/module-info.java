module org.example.calculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.wulfe.calculator to javafx.fxml;
    exports org.wulfe.calculator;
    exports org.wulfe.calculator.contollers;
    opens org.wulfe.calculator.contollers to javafx.fxml;
}