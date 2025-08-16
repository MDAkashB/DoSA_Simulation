module cse.dosasimulation {
    requires javafx.controls;
    requires javafx.fxml;


    opens cse.dosasimulation to javafx.fxml;
    exports cse.dosasimulation;
}