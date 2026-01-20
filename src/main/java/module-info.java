module de.drknallfrosch.cursecalc {
    requires javafx.controls;
    requires javafx.fxml;


    opens de.drknallfrosch.cursecalc to javafx.fxml;
    exports de.drknallfrosch.cursecalc;
}