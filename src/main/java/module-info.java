module com.demo.helloworldjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.demo.helloworldjavafx to javafx.fxml;
    exports com.demo.helloworldjavafx;
}