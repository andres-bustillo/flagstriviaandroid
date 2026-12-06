package aplicacion;

import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PreguntaCapital extends Pregunta {
    public PreguntaCapital(){
    super();
    super.setEnunciado("¿Cuál es la cápital de este país?"); // El enunciado de esta pregunta
} 
    @Override 
    public Button botones(int i){
        return new Button(super.getOpciones().get(i).getCapital()); // Regresa el botón de un índice específico
    }
    @Override 
    public ImageView imagenPregunta(){
        return null; // No tiene bandera, es de país
    }
    @Override 
    public VBox getRaiz(Label inc, Label cor,ImageView vb, Label etiqueta, Label etiqueta2, Button botonx, Button boton1, Button boton2, Button boton3, Button boton4){
        return new VBox(inc,cor,etiqueta2,etiqueta,botonx,boton1,boton2,boton3,boton4); // Interfaz vertical de javafx
    }
}
