module br.jaulipo.novorelogio {
    requires javafx.controls;
    requires javafx.fxml;


    opens br.jaulipo.novorelogio to javafx.fxml;
    exports br.jaulipo.novorelogio;
}