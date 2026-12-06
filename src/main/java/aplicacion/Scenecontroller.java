package aplicacion;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Random;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class Scenecontroller {
    private static int malas=0;
    private static int buenas=0; // Contadores de respuestas

    private static void configurarWrap(Label... etiquetas) { // Hace que las etiquetas ajusten el texto en varias líneas y se centren
        for (Label l : etiquetas) {
            l.setWrapText(true);
            l.setMaxWidth(Double.MAX_VALUE);
            l.setTextAlignment(TextAlignment.CENTER);
            l.setAlignment(Pos.CENTER);
        }
    }

    private static void configurarBotones(Button... botones) { // Hace que el texto de los botones ajuste en varias líneas y se centre
        for (Button b : botones) {
            b.setWrapText(true);
            b.setTextAlignment(TextAlignment.CENTER);
        }
    }

    public static void Next(Stage stage, Pregunta q,Pais p){
        if (q.verificarRespuesta(p)){buenas++;}
        else{malas++;} // Verifica la pregunta anterior
        
        Random random=new Random();
        int proba=random.nextInt(3); // Escoge la siguiente pregunta
        Pregunta p1;
        if (proba==0){p1=new PreguntaBandera();} // Obtiene el valor de la nueva pregunta
        else if(proba==1){p1=new PreguntaCapital();} // Obtiene el valor de la nueva pregunta
        else{p1=new PreguntaMapa();} // Obtiene el valor de la nueva pregunta

        Label etiqueta=new Label(p1.getEnunciado()); // Enunciado según el tipo de pregunta
        Label etiqueta2=new Label(p1.getPais().getNombre()); // Nombre del país
        Label inc=new Label("incorrectas: "+String.valueOf(malas)); // Contador de malas
        Label cor=new Label("correctas: "+String.valueOf(buenas)); // Contador de buenas
        Button boton1=p1.botones(0);
        Button boton2=p1.botones(1);
        Button boton3=p1.botones(2);
        Button boton4=p1.botones(3); // Los 4 botones
        Button botonx =new Button("Salir");
        botonx.getStyleClass().add("boton-salir"); // Botón de salir, con tag específica para modificar su tamaño 
        configurarWrap(etiqueta, etiqueta2, inc, cor);
        configurarBotones(botonx, boton1, boton2, boton3, boton4); // Wrap de las etiquetas y los botones para que no se salgan de pantalla
        ImageView vb=p1.imagenPregunta(); // Obtiene la imagen de la pregunta específica
        VBox raiz=p1.getRaiz(inc, cor, vb, etiqueta, etiqueta2, boton1, boton2, boton3, boton4, botonx); // Obtiene la interfaz de la pregunta
        boton1.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(0))); // Recrea esta escena, que checa
        boton2.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(1))); // si la respuesta es buena o mala
        boton3.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(2))); // Y pasa a la siguiente pregunta
        boton4.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(3))); // Para seguir la trivia
        botonx.setOnAction(e -> Scenecontroller.Menu(stage)); // Se regresa al menu principal
        raiz.setAlignment(Pos.CENTER);
        raiz.setFillWidth(true);
        raiz.setSpacing(8); // Alineación de todo
        Scene escena=new Scene(raiz,Color.MEDIUMPURPLE); // Crea la ecena
        // Ruta con '/' al inicio
        escena.getStylesheets().add(Scenecontroller.class.getResource("/estilos.css").toExternalForm()); // Aplica los estilos a la interfaz
        stage.setScene(escena);
        stage.show(); // Muestra la interfaz necesaria
    }  

    public static void Menu(Stage stage){
        buenas = 0;
        malas = 0; // Setear para por si se sale del juego
        Label etiqueta=new Label("Flags Trivia!");
        Button boton1=new Button("Comenzar"); // Boton que acciona la trivia
        configurarWrap(etiqueta);
        configurarBotones(boton1);
        boton1.setOnAction(e -> Scenecontroller.Trivia1(stage)); // Si se pica el botón se va a la escena principal
        VBox raiz=new VBox(etiqueta,boton1); // La caja de interfaz
        raiz.setAlignment(Pos.CENTER);
        raiz.setFillWidth(true);
        raiz.setSpacing(30); // Alineación
        Scene escena=new Scene(raiz,Color.MEDIUMPURPLE); // Escena
        // Ruta con '/' al inicio
        escena.getStylesheets().add(Scenecontroller.class.getResource("/estilos.css").toExternalForm());
        stage.setScene(escena);
        stage.show(); // Muestra la interfaz al usuario
    }

    public static void Trivia1(Stage stage){
        PreguntaBandera p1 = new PreguntaBandera(); // El juego siempre empieza con una pregunta a bandera
        // Ruta con '/' al inicio
        String ruta= "/banderas/" + p1.getPais().getBandera();
        Image ib=new Image(Scenecontroller.class.getResource(ruta).toExternalForm()); 
        ImageView vb= new ImageView(ib); // Obtiene la bandera de la pregunta
        vb.setFitHeight(150); 
        vb.setPreserveRatio(true); // Tamaños de la bandera

        Label etiqueta=new Label(p1.getEnunciado()); // Getter
        Label inc=new Label("incorrectas: "+String.valueOf(malas));
        Label cor=new Label("correctas: "+String.valueOf(buenas)); // Contador que empieza en 0
        Button boton1=p1.botones(0); 
        Button boton2=p1.botones(1);
        Button boton3=p1.botones(2);
        Button boton4=p1.botones(3);
        Button botonx =new Button("Salir"); // Inicialización de los botones de las opciones y el salir
        botonx.getStyleClass().add("boton-salir"); // Salir con tipo específico para hacerlo más pequeño
        configurarWrap(etiqueta, inc, cor);
        configurarBotones(botonx, boton1, boton2, boton3, boton4); // Wrappers para que no se salga de la pantalla
        boton1.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(0))); // Recrea esta escena, que checa
        boton2.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(1))); // si la respuesta es buena o mala
        boton3.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(2))); // Y pasa a la siguiente pregunta
        boton4.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(3))); // Para seguir la trivia
        botonx.setOnAction(e -> Scenecontroller.Menu(stage)); // Si le pica a salir se va al menú principal
        VBox raiz=new VBox(inc,cor,vb,etiqueta,boton1,boton2,boton3,boton4,botonx); // la box de la interfaz
        raiz.setAlignment(Pos.CENTER);
        raiz.setFillWidth(true);
        raiz.setSpacing(8);
        Scene escena=new Scene(raiz,Color.MEDIUMPURPLE); // La alineación y base de la caja
        // Ruta con '/' al inicio
        escena.getStylesheets().add(Scenecontroller.class.getResource("/estilos.css").toExternalForm());
        stage.setScene(escena);
        stage.show(); // Muestra la int
    }
}