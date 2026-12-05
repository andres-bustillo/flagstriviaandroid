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
    private static int buenas=0;

    // Hace que las etiquetas ajusten el texto en varias líneas y se centren
    private static void configurarWrap(Label... etiquetas) {
        for (Label l : etiquetas) {
            l.setWrapText(true);
            l.setMaxWidth(Double.MAX_VALUE);
            l.setTextAlignment(TextAlignment.CENTER);
            l.setAlignment(Pos.CENTER);
        }
    }

    // Hace que el texto de los botones ajuste en varias líneas y se centre
    private static void configurarBotones(Button... botones) {
        for (Button b : botones) {
            b.setWrapText(true);
            b.setTextAlignment(TextAlignment.CENTER);
        }
    }

    public static void Next(Stage stage, Pregunta q,Pais p){
        Random random=new Random();
        int proba=random.nextInt(2);
        if (q.verificarRespuesta(p)){buenas++;}
        else{malas++;}
        
        Pregunta p1;
        if (proba==0){p1=new PreguntaBandera();}
        else if(proba==1){p1=new PreguntaCapital();}
        else{p1=new PreguntaMapa();}

        Label etiqueta=new Label(p1.getEnunciado());
        Label etiqueta2=new Label(p1.getPais().getNombre());
        Label inc=new Label("incorrectas: "+String.valueOf(malas));
        Label cor=new Label("correctas: "+String.valueOf(buenas));
        Button boton1=p1.botones(0);
        Button boton2=p1.botones(1);
        Button boton3=p1.botones(2);
        Button boton4=p1.botones(3);
        Button botonx =new Button("Salir");
        botonx.getStyleClass().add("boton-salir");
        configurarWrap(etiqueta, etiqueta2, inc, cor);
        configurarBotones(botonx, boton1, boton2, boton3, boton4);
        ImageView vb=p1.imagenPregunta();
        VBox raiz=p1.getRaiz(inc, cor, vb, etiqueta, etiqueta2, boton1, boton2, boton3, boton4, botonx);
        boton1.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(0)));
        boton2.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(1)));
        boton3.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(2)));
        boton4.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(3)));
        botonx.setOnAction(e -> Scenecontroller.Menu(stage));
        raiz.setAlignment(Pos.CENTER);
        raiz.setFillWidth(true);
        raiz.setSpacing(8);
        Scene escena=new Scene(raiz,Color.MEDIUMPURPLE);
        // Ruta con '/' al inicio
        escena.getStylesheets().add(Scenecontroller.class.getResource("/estilos.css").toExternalForm());
        stage.setScene(escena);
        stage.show();
    }  

    public static void Menu(Stage stage){
        buenas = 0;
        malas = 0;
        Label etiqueta=new Label("Flags Trivia!");
        Button boton1=new Button("Comenzar");
        configurarWrap(etiqueta);
        configurarBotones(boton1);
        boton1.setOnAction(e -> Scenecontroller.Trivia1(stage));
        VBox raiz=new VBox(etiqueta,boton1);
        raiz.setAlignment(Pos.CENTER);
        raiz.setFillWidth(true);
        raiz.setSpacing(30);
        Scene escena=new Scene(raiz,Color.MEDIUMPURPLE);
        // Ruta con '/' al inicio
        escena.getStylesheets().add(Scenecontroller.class.getResource("/estilos.css").toExternalForm());
        stage.setScene(escena);
        stage.show();
    }

    public static void Trivia1(Stage stage){
        PreguntaBandera p1 = new PreguntaBandera();
        // Ruta con '/' al inicio
        String ruta= "/banderas/" + p1.getPais().getBandera();
        Image ib=new Image(Scenecontroller.class.getResource(ruta).toExternalForm());
        ImageView vb= new ImageView(ib);
        vb.setFitHeight(150); 
        vb.setPreserveRatio(true);

        Label etiqueta=new Label(p1.getEnunciado());
        Label inc=new Label("incorrectas: "+String.valueOf(malas));
        Label cor=new Label("correctas: "+String.valueOf(buenas));
        Button boton1=p1.botones(0);
        Button boton2=p1.botones(1);
        Button boton3=p1.botones(2);
        Button boton4=p1.botones(3);
        Button botonx =new Button("Salir");
        botonx.getStyleClass().add("boton-salir");
        configurarWrap(etiqueta, inc, cor);
        configurarBotones(botonx, boton1, boton2, boton3, boton4);
        boton1.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(0)));
        boton2.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(1)));
        boton3.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(2)));
        boton4.setOnAction(e -> Next(stage,p1,p1.getOpciones().get(3)));
        botonx.setOnAction(e -> Scenecontroller.Menu(stage));
        VBox raiz=new VBox(inc,cor,vb,etiqueta,boton1,boton2,boton3,boton4,botonx);
        raiz.setAlignment(Pos.CENTER);
        raiz.setFillWidth(true);
        raiz.setSpacing(8);
        Scene escena=new Scene(raiz,Color.MEDIUMPURPLE);
        // Ruta con '/' al inicio
        escena.getStylesheets().add(Scenecontroller.class.getResource("/estilos.css").toExternalForm());
        stage.setScene(escena);
        stage.show();
    }
}