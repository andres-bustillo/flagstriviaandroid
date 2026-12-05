package aplicacion;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class App extends Application {

    @Override
    public void start(Stage stage){
        Pais.cargarDatos();
        Label etiqueta=new Label("Flags Trivia!");
        Button boton1 = new Button("Comenzar");

        Font bold = Font.loadFont(App.class.getResourceAsStream("/fuentes/GoogleSans-Bold.ttf"), 12);
        Font regular = Font.loadFont(App.class.getResourceAsStream("/fuentes/GoogleSans-Regular.ttf"), 12);
        System.err.println("Bold: " + (bold == null ? "NULL" : bold.getFamily() + " | " + bold.getName()));
        System.err.println("Regular: " + (regular == null ? "NULL" : regular.getFamily() + " | " + regular.getName()));
        
        boton1.setOnMouseClicked(e -> Scenecontroller.Trivia1(stage));
        
        VBox raiz=new VBox(etiqueta,boton1);
        raiz.setSpacing(30);
        raiz.setAlignment(Pos.CENTER);
        Scene escena=new Scene(raiz);
        
        escena.getStylesheets().add(getClass().getResource("/estilos.css").toExternalForm());
        Image icon = new Image(getClass().getResource("/banderas/mx.png").toExternalForm());
        stage.getIcons().add(icon);
        
        stage.setTitle("¡Trivia de países!");
        stage.setWidth(600);
        stage.setHeight(1000);
        stage.setResizable(false);
        stage.setScene(escena);
        
        stage.show();
    }

    public static void main(String[] cross){
        launch(cross); 
    }
}