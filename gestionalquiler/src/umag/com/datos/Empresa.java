package umag.com.datos;

import umag.com.datos.Habitacion;

public class Empresa {

    Habitacion vectHabitacion[] = new Habitacion[1000];
    int cantHabitaciones;

    public Empresa() {
    }

    public Habitacion[] getVectHabitacion() {
        return vectHabitacion;
    }

    public void setVectHabitacion(Habitacion[] vectHabitacion) {
        this.vectHabitacion = vectHabitacion;
    }

    public int getCantHabitaciones() {
        return cantHabitaciones;
    }

    public void setCantHabitaciones(int cantHabitaciones) {
        this.cantHabitaciones = cantHabitaciones;
    }

    @Override
    public String toString() {
        String list = "";
        for (int i = 0; i < cantHabitaciones; i++) {
            list += vectHabitacion[i].toString();
        }
        return list;
    }

    public void addHabitacion(Habitacion x) {
        vectHabitacion[cantHabitaciones++] = x;
    }

    public Habitacion listarXPersona(int cantPersonas) {
        Habitacion datos = null;
        for (int i = 0; i < cantHabitaciones; i++) {
            if (vectHabitacion[i].getCantPersonas() == cantPersonas) {
                datos = vectHabitacion[i];
            }
        }
        return datos;
    }

    public float porcenEtratoSeis() {
        float porcentaje, conta = 0;
        for (int i = 0; i < cantHabitaciones; i++) {
            if (vectHabitacion[i].getEstrato() == 6) {
                conta++;
            }
        }
        porcentaje = (float) conta / cantHabitaciones * 100;
        return porcentaje;
    }

    public float promedioConAire() {
        float promedio, acum = 0, conta = 0;
        for (int i = 0; i < cantHabitaciones; i++) {
            if (vectHabitacion[i].isTieneAire()) {
                acum += vectHabitacion[i].costoTotal();
                conta++;
            }
        }
        promedio = acum / conta;
        return promedio;
    }

    public float consultaXCodigo(int codigoHabitacion) {
        float valor = 0;
        for (int i = 0; i < cantHabitaciones; i++) {
            if (vectHabitacion[i].getNumHabitacion() == codigoHabitacion) {
                valor = vectHabitacion[i].costoTotal();
            }
        }
        return valor;
    }

    public Habitacion menosCostosa() {
        Habitacion menosCostosa = vectHabitacion[0];
        float costoMenor = vectHabitacion[0].costoTotal();
        if (vectHabitacion.length == 1) {
            menosCostosa = vectHabitacion[0];
        } else {
            for (int i = 0; i < cantHabitaciones; i++) {
                if (vectHabitacion[i].costoTotal() < costoMenor) {
                    costoMenor = vectHabitacion[i].costoTotal();
                    menosCostosa = vectHabitacion[i];
                }
            }
        }
        return menosCostosa;
    }
}
