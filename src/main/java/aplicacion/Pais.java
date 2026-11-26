package aplicacion;
import java.io.InputStream;
import java.io.InputStreamReader;
import com.google.gson.Gson;

public class Pais{
    private String nombre;
    private String bandera;
    private String capital;
    public static int contador=0;
    public static Pais[] registro=new Pais[254];

    public Pais(String nombre, String bandera, String capital){
        this.nombre=nombre;
        this.bandera=bandera;
        this.capital=capital;  
        registro[contador]=this;
        contador++;
    }
    public String getNombre() {
        return nombre;}
    public String getBandera() {
        return bandera;}
    public String getCapital() {
        return capital;}

    public static void cargarDatos() {
        try{
            InputStream is = Pais.class.getResourceAsStream("/datos.json");
            if (is == null) {
                System.out.println("No se encontró datos.json");
                return;
            }
            InputStreamReader lector=new InputStreamReader(is, "UTF-8");
            Gson gson = new Gson();
            Pais[] tmp = gson.fromJson(lector, Pais[].class);
            if (tmp!=null){
                for (Pais p:tmp){
                    new Pais(p.getNombre(),p.getBandera(),p.getCapital());
                }
            }
            lector.close();
            System.out.println("Se cargaron "+contador+" banderas desde json");
        }catch(Exception e){
            System.out.println("error del json");
            e.printStackTrace();
        }
    }
}