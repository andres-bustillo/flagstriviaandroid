package aplicacion;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PreguntaBandera extends Pregunta {
    public PreguntaBandera(){
    super();
    super.setEnunciado("¿De qué país es esta bandera?");}
    @Override 
    public Button botones(int i){
        return new Button(super.getOpciones().get(i).getNombre());
    }
    @Override 
    public ImageView imagenPregunta(){
        String ruta= "/banderas/" + super.getPais().getBandera();
        Image ib=new Image(Scenecontroller.class.getResource(ruta).toExternalForm());
        ImageView vb;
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