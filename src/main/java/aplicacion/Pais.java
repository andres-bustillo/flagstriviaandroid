package aplicacion;
import java.io.InputStream;
import java.io.InputStreamReader;
import com.google.gson.Gson;

public class Pais{
    private String nombre;
    private String bandera;
    private String capital;
    public static int contador=0;
    public static Pais[] registro=new Pais[242]; // Los países que están involucrados formar parte de la clase misma.

    public Pais(String nombre, String bandera, String capital){
        this.nombre=nombre;
        this.bandera=bandera;
        this.capital=capital;  
        registro[contador]=this; // Guarda el país en el registro estático
        contador++; // Aumenta el contador de la cantidad de países que hay
    }
    public String getNombre() { // Getter
        return nombre;}
    public String getBandera() { // Getter
        return bandera;}
    public String getCapital() { // Getter
        return capital;}

    public static void cargarDatos() {
        try{
            InputStream is = Pais.class.getResourceAsStream("/datos.json"); // Busca el datos.json
            if (is == null) {
                System.out.println("No se encontró datos.json");
                throw new Exception("No encontrado el datos.json");
            }
            InputStreamReader lector=new InputStreamReader(is, "UTF-8"); // Lee los datos con UTF-8 para evitar problemasds con acentos o letras como ç
            Gson gson = new Gson(); // gson lee los datos del input stream
            Pais[] tmp = gson.fromJson(lector, Pais[].class); // Lee cada datos y lo convierte en un arreglo de objetos Pais
            if (tmp!=null){ // Si no está vacío
                for (Pais p:tmp){
                    new Pais(p.getNombre(),p.getBandera(),p.getCapital()); // Crea cada uno de los países estáticamente
                }
            }
            lector.close(); // Termina de leer los datos
            System.out.println("Se cargaron "+contador+" países desde json"); // Solo para la consola, lee que si se hayan cargado todos
        }catch(Exception e){
            System.out.println(e.getMessage()); // En caso de error
            e.printStackTrace();
        }
    }
}