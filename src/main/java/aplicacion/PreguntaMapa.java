package aplicacion;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;

public class PreguntaMapa extends Pregunta{
    public PreguntaMapa(){
    super();
    super.setEnunciado("¿A qué país pertenece este mapa?");}
    @Override 
    public Button botones(int i){
        return new Button(super.getOpciones().get(i).getNombre());
    }
    @Override 
    public ImageView imagenPregunta(){
        ImageView vb;
        String nombreBandera=super.getPais().getBandera();
        String iso=nombreBandera.replace(".png", "");            
        String ruta = "/mapas/"+iso+"/256.png";
        Image ib=new Image(Scenecontroller.class.getResource(ruta).toExternalForm());
        vb=new ImageView(ib);
        vb.setFitHeight(150); 
        vb.setPreserveRatio(true);
        return vb;
    }
    @Override 
    public VBox getRaiz(Label inc, Label cor,ImageView vb, Label etiqueta, Label etiqueta2, Button botonx, Button boton1, Button boton2, Button boton3, Button boton4){
        return new VBox(inc,cor,vb,etiqueta,botonx,boton1,boton2,boton3,boton4);
    }
}