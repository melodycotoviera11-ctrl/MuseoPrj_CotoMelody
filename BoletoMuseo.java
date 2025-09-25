import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Esta clase representa un boleto para un museo. Cada boleto tiene un precio, un número único de boleto y una fecha de emisión.
 * @author Melody Coto Viera
 * @version 1.0
 */
public class BoletoMuseo {
    /**
     * Precio del boleto.
     */
    private double precio;
    /**
     * Número único asignado al boleto.
     */
    private int numeroBoleto;
    /**
     * Fecha de emisión del boleto en formato "año-mes-día".
     */
    private String fechaEmision;
    /**
     * Contador estático para asignar números de boleto únicos.
     */
    private static int contador = 0;
    
    /**
     * Constructor que crea un boleto con el precio especificado, asigna un número único de boleto y establece la fecha de emisión.
     * @param precio Precio del boleto
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }
    
    /**
     * Método privado para obtener la fecha de emisión del boleto en formato "año-mes-día".
     * @return La fecha actual formateada como "yyyy-MM-dd".
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Obtiene el contador global de boletos creados.
     * @return El número total de boletos creados.
     */
    public static int getContador() {
        return contador;
    }
    
    /**
     * Obtiene el número de boleto único.
     * @return El número del boleto.
     */
    public int getNumeroBoleto() {
        return numeroBoleto;
    }
    
    /**
     * Obtiene el precio del boleto.
     * @return El precio del boleto.
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Genera una representación en formato de texto del boleto.
     * @return Una cadena con la información detallada del boleto.
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += "Numero: " + numeroBoleto + "\n";
        msg += "Precio: " + precio + "\n";
        msg += "Fecha Emisión: " + fechaEmision;
        return msg;
    }
}
