/**
 * Esta clase representa a una persona que puede tener asignado un boleto para el museo.
 * Cada persona tiene un nombre, una identificación y un boleto asignado.
 * @author Melody Coto Viera
 * @version 1.0
 */
public class Persona {   
    /**
     * Nombre de la persona.
     */
    private String nombre;
    /**
     * Identificación de la persona.
     */
    private String identificacion;
    /**
     * Boleto asignado a la persona.
     */
    private BoletoMuseo miBoleto;
    
    /**
     * Constructor que crea una persona con el nombre y la identificación especificados.
     * @param nombre Nombre de la persona.
     * @param ident Identificación de la persona.
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }
    
    /**
     * Constructor que crea una persona solo con el nombre.
     * @param nombre Nombre de la persona.
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Establece la identificación de la persona.
     * @param pIdentificacion Identificación de la persona.
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }
    
    /**
     * Asigna un boleto a la persona.
     * @param pMiBoleto Boleto que se asignará a la persona.
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }
    
    /**
     * Consulta el número del boleto asignado a la persona.
     * @return El número del boleto asignado.
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }
    
    /**
     * Genera una representación en formato de texto de la persona y su boleto asignado.
     * @return Una cadena con la información detallada de la persona y su boleto.
     */
    public String toString() {
        String msg = "Persona\n";
        msg += "Nombre: " + nombre + "\n";
        msg += "Identificación: " + identificacion + "\n";
        if (miBoleto != null) {
            msg += "Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += "Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}