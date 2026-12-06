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
        opcionesRandom(); // Al crear la pregunta, se le da un país aleatorio de datos.json
    }

    public abstract Button botones(int i); // Para las preguntas individuales
    public abstract ImageView imagenPregunta(); // Para las preguntas individuales
    public abstract VBox getRaiz(Label inc, Label cor,ImageView vb, Label etiqueta, Label etiqueta2, Button botonx, Button boton1, Button boton2, Button boton3, Button boton4); // Para las preguntas individuales

    private void opcionesRandom(){
        Random rand = new Random();
        int indiceCorrecto = rand.nextInt(Pais.contador); // Hace que la respuesta correcta no siempre sea la misma opción
        pais=Pais.registro[indiceCorrecto]; // Obtiene el país que le corresponde a la pregunta
        opciones.add(pais); // Se añade a la lista de opciones
        while (opciones.size()<4) {
            int indiceRandom=rand.nextInt(Pais.contador); 
            Pais paisRandom=Pais.registro[indiceRandom]; // Obtiene un país aleatoria
            if (!opciones.contains(paisRandom)) {
                opciones.add(paisRandom); // Si el país aleatorio no es el que tenemos, lo agrega a las opciones
            }
        }
        Collections.shuffle(opciones); // Revuelve las respuestas
    }
    public void setEnunciado(String s){
        enunciado=s; // Enunciado específico para cada tipo de pregunta
    }
    

    public String getEnunciado() { // Getter
        return enunciado;
    }

    public List<Pais> getOpciones() { // Getter de las opciones que están disponibles
        return opciones;
    }
    public Pais getPais(){ // Getter
        return pais;
    }
    public boolean verificarRespuesta(Pais selec) {
        return selec.equals(pais); // Ve si la respuesta es correcta a la mencionada. INcluso en la pregunta de capital, para el país al que pertenece la capital
    }

}