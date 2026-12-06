package aplicacion;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PreguntaBandera extends Pregunta {
    public PreguntaBandera(){
    super(); // Llama al constructor de pregunta
    super.setEnunciado("¿De qué país es esta bandera?"); // El enunciado de pregunta
    }
    @Override 
    public Button botones(int i){
        return new Button(super.getOpciones().get(i).getNombre()); // Regresa el botón especificado
    }
    @Override 
    public ImageView imagenPregunta(){
        String ruta= "/banderas/" + super.getPais().getBandera(); // Ruta de la imagen, /banderas busca en todo el proyecto
        Image ib=new Image(Scenecontroller.class.getResource(ruta).toExternalForm()); // Obtiene la imagen nueva
        ImageView vb;
        vb=new ImageView(ib); // Crea el viewer para la imagen de la bandera
        vb.setFitHeight(150); 
        vb.setPreserveRatio(true); // Tamaño de la bandera
        return vb;
    }
    @Override 
    public VBox getRaiz(Label inc, Label cor,ImageView vb, Label etiqueta, Label etiqueta2, Button botonx, Button boton1, Button boton2, Button boton3, Button boton4){
        return new VBox(inc,cor,vb,etiqueta,botonx,boton1,boton2,boton3,boton4); // Regresa la interfaz gráfica de esta pregunta
    }
}