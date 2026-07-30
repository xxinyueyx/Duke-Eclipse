module CharacterOne {
    requires transitive javafx.controls;
    requires transitive javafx.graphics;
    requires transitive javafx.media;
    requires transitive javafx.base;
    requires transitive javafx.fxml;

    exports application;
    opens application to javafx.graphics, javafx.controls, javafx.fxml;
}