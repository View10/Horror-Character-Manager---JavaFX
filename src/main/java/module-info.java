module kevin.horror_character {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires javafx.base;
    requires javafx.graphics;

    opens kevin.horror_character to javafx.fxml;
    exports kevin.horror_character;
}