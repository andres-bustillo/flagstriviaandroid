package aplicacion;
import java.util.*;

import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public abstract class Pregunta{
    protected Pais pais;
    protected String enunciado;
    protected List<Pais> opciones;
    
    public Pregunta(){
        this.opciones= new ArrayList<>();
        opcionesRandom();
    }

    public abstract Button botones(int i);
    public abstract ImageView imagenPregunta();
    public abstract VBox getRaiz(Label inc, Label cor,ImageView vb, Label etiqueta, Label etiqueta2, Button botonx, Button boton1, Button boton2, Button boton3, Button boton4);

    private void opcionesRandom(){
        Random rand = new Random();
        int indiceCorrecto = rand.nextInt(Pais.contador);
        pais=Pais.registro[indiceCorrecto];
        opciones.add(pais);
        while (opciones.size()<4) {
            int indiceRandom=rand.nextInt(Pais.contador);
            Pais paisRandom=Pais.registro[indiceRandom];
            if (!opciones.contains(paisRandom)) {
                opciones.add(paisRandom);
            }
        }
        Collections.shuffle(opciones);
    }
    public void setEnunciado(String s){
        enunciado=s;
    }
    

    public String getEnunciado() {
        return enunciado;
    }

    public List<Pais> getOpciones() {
        return opciones;
    }
    public Pais getPais(){
        return pais;
    }
    public boolean verificarRespuesta(Pais selec) {
        return selec.equals(pais);
    }

}