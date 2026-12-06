package aplicacion;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;

public class PreguntaMapa extends Pregunta{
    public PreguntaMapa(){
        super();
        super.setEnunciado("¿A qué país pertenece este mapa?"); // Enunciado de la pregunta
    } 
    @Override 
    public Button botones(int i){
        return new Button(super.getOpciones().get(i).getNombre()); // Botón de un índice
    }
    @Override 
    public ImageView imagenPregunta(){
        ImageView vb;
        String nombreBandera=super.getPais().getBandera(); // Nombre del mapa
        String iso=nombreBandera.replace(".png", "");            
        String ruta = "/mapas/"+iso+"/256.png"; // Obtiene la raíz del mapa dentro de los recursos
        Image ib=new Image(Scenecontroller.class.getResource(ruta).toExternalForm()); // Obtiene la imagen
        vb=new ImageView(ib); // Crea el viewer del mapa
        vb.setFitHeight(150); 
        vb.setPreserveRatio(true); // Tamaño del mapa
        return vb;
    }
    @Override 
    public VBox getRaiz(Label inc, Label cor,ImageView vb, Label etiqueta, Label etiqueta2, Button botonx, Button boton1, Button boton2, Button boton3, Button boton4){
        return new VBox(inc,cor,vb,etiqueta,botonx,boton1,boton2,boton3,boton4); // La VBox de los mapas
    }
}