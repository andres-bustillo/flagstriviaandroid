package aplicacion;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;

public class App extends Application {

    @Override
    public void start(Stage stage){
        Pais.cargarDatos(); //Crea el objeto con todos los datos de los países necesarios
        Label etiqueta=new Label("Flags Trivia!");
        Button boton1 = new Button("Comenzar");
        
        boton1.setOnMouseClicked(e -> Scenecontroller.Trivia1(stage)); // Avisa para que el botón se pique y pueda comenzar la aplciación
        
        VBox raiz=new VBox(etiqueta,boton1);
        raiz.setSpacing(30);
        raiz.setAlignment(Pos.CENTER);
        Scene escena=new Scene(raiz); // Crea la interfaz y la centra en la aplicación
        
        escena.getStylesheets().add(getClass().getResource("/estilos.css").toExternalForm()); // Activa la apariencia de la aplicación
        Image icon = new Image(getClass().getResource("/banderas/mx.png").toExternalForm());
        stage.getIcons().add(icon);
        
        stage.setTitle("¡Trivia de países!");
        stage.setTitle("¡Trivia de países!");
        String plataforma = System.getProperty("javafx.platform", ""); // Busca la plataforma en la que trabajamos
        System.err.println("Plataforma: " + plataforma); // Si hay algo que ocurre
        boolean movil = plataforma.equals("android") || plataforma.equals("ios"); // Si es en móvil

        if (movil) { // Si es en móvil obtiene los tamaños máximos de la pantalla
            Rectangle2D b = Screen.getPrimary().getVisualBounds(); // Rectángulo con los bounds
            stage.setX(b.getMinX());
            stage.setY(b.getMinY());
            stage.setWidth(b.getWidth());
            stage.setHeight(b.getHeight()); // Los tamaños
        } else { // Si es en computadora le ponemos un tamaño específico
            stage.setWidth(600);
            stage.setHeight(1000);
            stage.setResizable(false);
        }
        stage.setScene(escena); // Carga la interfaz
        
        stage.show();
    }

    public static void main(String[] cross){
        launch(cross); // Carga todo
    }
}