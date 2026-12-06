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
        Pais.cargarDatos(); //Crea el objeto con todos los datos de los países necesarios
        Label etiqueta=new Label("Flags Trivia!");
        Button boton1 = new Button("Comenzar");

        java.net.URL urlBold = App.class.getResource("/fuentes/GoogleSans-Bold.ttf");
        java.net.URL urlRegular = App.class.getResource("/fuentes/GoogleSans-Regular.ttf");
        System.err.println("URL bold: " + urlBold);
        System.err.println("URL regular: " + urlRegular);

        Font bold = (urlBold == null) ? null : Font.loadFont(urlBold.toExternalForm(), 12);
        Font regular = (urlRegular == null) ? null : Font.loadFont(urlRegular.toExternalForm(), 12);
        System.err.println("Bold: " + (bold == null ? "NULL" : bold.getFamily() + " | " + bold.getName()));
        System.err.println("Regular: " + (regular == null ? "NULL" : regular.getFamily() + " | " + regular.getName()));
        
        boton1.setOnMouseClicked(e -> Scenecontroller.Trivia1(stage)); // Avisa para que el botón se pique y pueda comenzar la aplciación
        
        VBox raiz=new VBox(etiqueta,boton1);
        raiz.setSpacing(30);
        raiz.setAlignment(Pos.CENTER);
        Scene escena=new Scene(raiz); // Crea la interfaz y la centra en la aplicación
        
        escena.getStylesheets().add(getClass().getResource("/estilos.css").toExternalForm()); // Activa la apariencia de la aplicación
        Image icon = new Image(getClass().getResource("/banderas/mx.png").toExternalForm());
        stage.getIcons().add(icon);
        
        stage.setTitle("¡Trivia de países!");
        stage.setWidth(600);
        stage.setHeight(1000);
        stage.setResizable(false);
        stage.setScene(escena); // Carga la interfaz
        
        stage.show();
    }

    public static void main(String[] cross){
        launch(cross); // Carga todo
    }
}