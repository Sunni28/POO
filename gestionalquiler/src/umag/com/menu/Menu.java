
package umag.com.menu;

import javax.swing.JOptionPane;
import umag.com.datos.Empresa;
import umag.com.datos.Habitacion;

public class Menu {
    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        String men = "\n1. Agregar habitacion \n2. Listar \n3. Consultar por numero de habitacion \n4. Listar por personas \n5. Porcentaje de habitaciones estrato 6 \n6. Promedio habitaciones con aire \n7. Habitacion menos costosa \n8. Salir";
        int opcion = 0;
        
        Empresa objEmpresa = new Empresa();
        
        do {
            try{
                opcion = Integer.parseInt(JOptionPane.showInputDialog(men));

                switch (opcion) {
                    case 1:
                        int numHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de la habitacion: "));
                        int cantPersonas = Integer.parseInt(JOptionPane.showInputDialog("Digite la cantidad de personas: "));
                        if (cantPersonas > 3) {
                            JOptionPane.showMessageDialog(null, "Solo pueden estar 3 personas como maximo en la habitacion ");
                            break;
                        }
                        int habConAire = Integer.parseInt(JOptionPane.showInputDialog("La habitacion tiene aire 1 -> Sí 2 -> No: "));
                        boolean tiene;
                        if (habConAire == 1) {
                            tiene = true;
                        }else{
                            if (habConAire == 2) {
                                tiene = false;
                            }else{
                                JOptionPane.showMessageDialog(null, "Opcion no valida... ");
                                break;
                            }
                        }   
                        int estrato = Integer.parseInt(JOptionPane.showInputDialog("Digite el estrato: "));
                        Habitacion objHabitacion = new Habitacion(numHabitacion, cantPersonas, estrato, tiene);
                        objEmpresa.addHabitacion(objHabitacion);

                        JOptionPane.showMessageDialog(null, "Habitacion agregada...");
                        break;
                    case 2:
                        String list = objEmpresa.toString();
                        JOptionPane.showMessageDialog(null, list);
                        break;
                    case 3:
                        int habitacionBuscar = Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de habitacion a buscar: "));
                        JOptionPane.showMessageDialog(null, objEmpresa.consultaXCodigo(habitacionBuscar));
                        break;
                    case 4:
                        int listarPersonas = Integer.parseInt(JOptionPane.showInputDialog("Digite la cantidad de personas: "));
                        Habitacion listar = objEmpresa.listarXPersona(listarPersonas);
                        if (listar != null) {
                            JOptionPane.showMessageDialog(null, listar.toString());
                        }else{
                            JOptionPane.showMessageDialog(null, "No se encontró ninguna habitacion con esa cantidad de personas");
                        }
                        break;
                    case 5:
                        JOptionPane.showMessageDialog(null, "Porcentaje habitaciones estrato 6: " + objEmpresa.porcenEtratoSeis());
                        break;
                    case 6:
                        JOptionPane.showMessageDialog(null, "Promedio del costo de habitaciones con aire: " + objEmpresa.promedioConAire());
                        break;
                    case 7:
                        JOptionPane.showMessageDialog(null, "Habitacion menos costosa: \n" + objEmpresa.menosCostosa());
                        break;
                    case 8:
                        
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion no valida... ", "ADVERTENCIA", JOptionPane.ERROR_MESSAGE);
                }
            }catch(NumberFormatException x){
                JOptionPane.showMessageDialog(null, "Datos mal digitados... ", "ADVERTENCIA", JOptionPane.ERROR_MESSAGE);
            }
        } while (opcion != 8);
    }
}

