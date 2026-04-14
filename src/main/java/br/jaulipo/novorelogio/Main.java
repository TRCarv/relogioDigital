package br.jaulipo.novorelogio;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label; 
import javafx.scene.layout.VBox;  
import javafx.stage.Stage;
import javafx.util.Duration;    
import java.time.LocalDateTime;   
import java.time.format.DateTimeFormatter;


public class Main extends Application{

	final DateTimeFormatter STD = DateTimeFormatter.ofPattern("HH:mm:ss");

	@Override
	public void start(Stage palco){

		Label rotuloTempo = new Label();
		rotuloTempo.getStyleClass().add("rotuloTempo");

		KeyFrame keyframeAtualizar = new KeyFrame(Duration.ZERO, e -> {
			rotuloTempo.setText(LocalDateTime.now().format(STD));
		} );



		KeyFrame keyFrameIntevalo = new KeyFrame(Duration.seconds(1));

		Timeline relogio = new Timeline();
		relogio.getKeyFrames().addAll(keyframeAtualizar, keyFrameIntevalo);



		relogio.setCycleCount(Animation.INDEFINITE);
		relogio.play();

		VBox layout = new VBox(rotuloTempo);
		layout.setAlignment(Pos.CENTER);
		layout.getStyleClass().add("layout");



		Scene cena = new Scene(layout, 250, 100);
		cena.getStylesheets().add("styles.css");
		palco.setTitle("Relógio Digital");
		palco.setScene(cena);
		palco.show();

	}

	public static void main(String[] args) {
		launch(args);
	}
}