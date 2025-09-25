import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Esta clase representa una venta del día en el museo. Contiene una lista de boletos vendidos y la fecha de la venta.
 * Permite registrar ventas, calcular el total de la venta del día y generar un informe detallado de la venta.
 * @author Melody Coto Viera
 * version 1.0
 */
public class VentaDelDia {
    /**
     * Fecha de la venta del día en formato "año-mes-día".
     */
    private String fechaDeLaVenta;
    /**
     * Lista de boletos vendidos durante el día.
     */
    private ArrayList<BoletoMuseo> boletosVendidos;
    
    /**
     * Constructor que inicializa la fecha de la venta y la lista de boletos vendidos.
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }
    
    /**
     * Registra una venta de boleto, agregando el boleto a la lista de boletos vendidos.
     * @param boleto Boleto que se está vendiendo.
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }
    
    /**
     * Calcula el total de la venta del día sumando los precios de todos los boletos vendidos.
     * @return El total de la venta del día.
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }
    
    /**
     * Establece la fecha de la venta utilizando la fecha actual en formato "año-mes-día".
     * @return La fecha actual formateada como "yyyy-MM-dd".
     */
    public String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Genera una representación en formato de texto de la venta del día, incluyendo la fecha, la cantidad de boletos vendidos,
     * y un resumen de cada boleto con su número y precio.
     * @return Una cadena con la información detallada de la venta del día.
     */
    public String toString() {
        String msg = "Venta del día \n";
        msg += "Fecha: " + fechaDeLaVenta + "\n";
        msg += "Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += "Detalle: \n";
        for (BoletoMuseo b : boletosVendidos) {
            msg += "-Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; 
        } 
        msg += "  Total: " + calcularTotalVentaDelDia(); 
        return msg; 
    }
}
