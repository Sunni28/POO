
package umag.com.datos;

public class Habitacion {
    private int numHabitacion;
    private int cantPersonas;
    private int estrato;
    private boolean tieneAire;

    public Habitacion() {
    }

    public Habitacion(int numHabitacion, int cantPersonas, int estrato, boolean tieneAire) {
        this.numHabitacion = numHabitacion;
        this.cantPersonas = cantPersonas;
        this.estrato = estrato;
        this.tieneAire = tieneAire;
    }

    public int getNumHabitacion() {
        return numHabitacion;
    }

    public void setNumHabitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
    }

    public int getCantPersonas() {
        return cantPersonas;
    }

    public void setCantPersonas(int cantPersonas) {
        this.cantPersonas = cantPersonas;
    }

    public int getEstrato() {
        return estrato;
    }

    public void setEstrato(int estrato) {
        this.estrato = estrato;
    }

    public boolean isTieneAire() {
        return tieneAire;
    }

    public void setTieneAire(boolean tieneAire) {
        this.tieneAire = tieneAire;
    }

    @Override
    public String toString() {
        return "Habitacion(" + "num Habitacion = " 
                + numHabitacion 
                + ", cant Personas = " 
                + cantPersonas 
                + ", estrato = " 
                + estrato 
                + ", tieneAire = " 
                + tieneAire + ')';
    }
    
    //*******************MÉTODOS*******************
    
    public float costoPorDia(){
        float costo;
        if (cantPersonas == 1) {
            costo = 70000;
        } else {
            if (cantPersonas == 2) {
                costo = 100000;
            }else{
                costo = 130000;
            }
        }
        return costo;
    }
    
    public float esConAire(){
        float adicional = 0;
        if (tieneAire) {
            adicional = 20000;
        } 
        return adicional;
    }
    
    public float adicionEstrato(){
        float adicionEstrato = 0;
        if (estrato == 5 || estrato == 6) {
            adicionEstrato = 30000;
        }
        return adicionEstrato;
    }
    
    public float costoTotal(){
        return costoPorDia() + esConAire() + adicionEstrato();
    }
}
