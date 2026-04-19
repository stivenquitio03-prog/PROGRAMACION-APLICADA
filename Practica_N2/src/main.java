import java.util.Scanner;
import java.util.ArrayList;
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner leer=new Scanner(System.in);
      ArrayList<Estudiantes> lista = new ArrayList<>();
      int cont = 0;
      int opt;
      do {
    	  System.out.println("Bienvenidos a mi programa :D");
    	  System.out.println("Menu");
    	  System.out.println("1.-Registro");
    	  System.out.println("2.-Reserva");
    	  System.out.println("3.-Cancelar Reserva");
    	  System.out.println("4.-Reportes");
    	  System.out.println("5.-Salir");
    	  System.out.println("Seleccione una opcion:");
    	  opt=leer.nextInt();
    	  switch(opt) {
    	  case 1:{
    		  System.out.println("Ingrese la cedula:");
    		  int ci = leer.nextInt();
    		  leer.nextLine();

    		  boolean repetido = false;

    		  for (int i = 0; i < lista.size(); i++) {
    		      if (lista.get(i).getCI() == ci) {
    		          repetido = true;
    		          break;
    		      }
    		  }

    		  if (repetido) {
    		      System.out.println("Ya existe un estudiante con esa cedula");
    		      break;
    		  }

              System.out.println("Ingrese el nombre:");
              String nombre = leer.nextLine();

              System.out.println("Ingrese la carrera:");
              String carrera = leer.nextLine();

              System.out.println("Ingrese el nivel:");
              int nivel = leer.nextInt();
              lista.add(new Estudiantes(ci, nombre, carrera, nivel, false));

              System.out.println("Estudiante registrado correctamente");
    		  break;
    	  }
    	  case 2: {
    		    System.out.println("Ingrese la cedula del estudiante:");
    		    int buscarCi = leer.nextInt();
    		    leer.nextLine();

    		    int posEst = -1;

    		    for (int i = 0; i < lista.size(); i++) {
    		        if (lista.get(i).getCI() == buscarCi) {
    		            posEst = i;
    		            break;
    		        }
    		    }

    		    if (posEst == -1) {
    		        System.out.println("Usuario no registrado");
    		        break;
    		    }

    		    System.out.println("Seleccione un laboratorio:");

    		    for (LaboratorioEnum lab : LaboratorioEnum.values()) {
    		        Laboratorios l = lab.getLaboratorio();

    		        System.out.println(
    		        	    l.getId() + ". " +
    		        	    l.getlab() + " - " +
    		        	    l.getdias() + " - " +
    		        	    l.gethorarios() + ":00 - " +
    		        	    "Ocupados: " + l.getOcupados() + "/" + l.getpuestos()
    		        	);
    		    }

    		    System.out.println("Ingrese el ID del laboratorio:");
    		    int idLab = leer.nextInt();
    		    leer.nextLine();

    		    boolean encontrado = false;

    		    for (LaboratorioEnum lab : LaboratorioEnum.values()) {
    		        Laboratorios l = lab.getLaboratorio();

    		        if (l.getId() == idLab) {
    		            encontrado = true;
    		            if (l.hayEspacio()) {
    		                l.setOcupados(l.getOcupados() + 1);

    		                if (l.getOcupados() == l.getpuestos()) {
    		                    l.setdisponible(false);
    		                }

    		                lista.get(posEst).setReservacion(true);

    		                System.out.println("Reserva realizada correctamente");
    		                System.out.println(
    		                    "Puestos ocupados: " +
    		                    l.getOcupados() + "/" + l.getpuestos()
    		                );
    		            } else {
    		                System.out.println("Laboratorio lleno");
    		                System.out.println("Desea entrar en lista de espera?");
    		                System.out.println("1. Si");
    		                System.out.println("2. No");

    		                int opcionEspera = leer.nextInt();
    		                leer.nextLine();

    		                if (opcionEspera == 1) {
    		                    l.agregarEspera(buscarCi);
    		                    System.out.println("Estudiante agregado a lista de espera");
    		                    System.out.println("Personas en espera: " + l.getContEspera());
    		                }
    		            }
    		            break;
    		        }
    		    }

    		    if (!encontrado) {
    		        System.out.println("ID de laboratorio no encontrado");
    		    }

    		    break;
    		}
    	  case 3: {
    		  System.out.println("Ingrese la cedula del estudiante:");
    		  int buscarCi = leer.nextInt();
    		  leer.nextLine();

    		  int posEst = -1;

    		  for (int i = 0; i < lista.size(); i++) {
    		      if (lista.get(i).getCI() == buscarCi) {
    		          posEst = i;
    		          break;
    		      }
    		  }

    		  if (posEst == -1) {
    		      System.out.println("Usuario no registrado");
    		      break;
    		  }

    		  if (!lista.get(posEst).getreservacion()) {
    		      System.out.println("El estudiante no tiene una reserva activa");
    		      break;
    		  }

    		  System.out.println("Laboratorios:");

    		  for (LaboratorioEnum lab : LaboratorioEnum.values()) {
    		      Laboratorios l = lab.getLaboratorio();

    		      System.out.println(
    		          l.getId() + ". " +
    		          l.getlab() + " - " +
    		          l.getdias() + " - " +
    		          l.gethorarios() + ":00"
    		      );
    		  }

    		  System.out.println("Ingrese el ID del laboratorio a cancelar:");
    		  int idCancelar = leer.nextInt();
    		  leer.nextLine();

    		  boolean encontrado = false;

    		  for (LaboratorioEnum lab : LaboratorioEnum.values()) {
    		      Laboratorios l = lab.getLaboratorio();

    		      if (l.getId() == idCancelar) {
    		          encontrado = true;

    		          if (l.getOcupados() > 0) {
    		              l.setOcupados(l.getOcupados() - 1);

    		              if (l.getOcupados() < l.getpuestos()) {
    		                  l.setdisponible(true);
    		              }
    		              lista.get(posEst).setReservacion(false);
    		           
    		              if (l.getContEspera() > 0) {
    		                  int siguiente = l.obtenerPrimeroEspera();

    		                  l.setOcupados(l.getOcupados() + 1);

    		                  System.out.println("El cupo fue asignado automaticamente");
    		                  System.out.println("CI del estudiante asignado: " + siguiente);
    		              }

    		              System.out.println("Reserva cancelada correctamente");
    		              System.out.println(
    		                  "Puestos ocupados: " +
    		                  l.getOcupados() + "/" + l.getpuestos()
    		              );
    		          } else {
    		              System.out.println("Ese laboratorio no tiene reservas");
    		          }

    		          break;
    		      }
    		  }

    		  if (!encontrado) {
    		      System.out.println("ID de laboratorio no encontrado");
    		  }
    		    break;
    		}
    	  case 4:
    	  {
    		    int totalReservas = 0;
    		    int laboratoriosLlenos = 0;
    		    int laboratorioMasUsado = 0;
    		    int maxReservas = 0;

    		    for (LaboratorioEnum lab : LaboratorioEnum.values()) {
    		        Laboratorios l = lab.getLaboratorio();

    		        totalReservas += l.getOcupados();

    		        if (l.getOcupados() == l.getpuestos()) {
    		            laboratoriosLlenos++;
    		        }

    		        if (l.getOcupados() > maxReservas) {
    		            maxReservas = l.getOcupados();
    		            laboratorioMasUsado = l.getId();
    		        }
    		    }

    		    System.out.println("===== REPORTES =====");
    		    System.out.println("Estudiantes registrados: " + lista.size());
    		    System.out.println("Reservas activas: " + totalReservas);
    		    System.out.println("Laboratorios llenos: " + laboratoriosLlenos);

    		    if (laboratorioMasUsado != 0) {
    		        for (LaboratorioEnum lab : LaboratorioEnum.values()) {
    		            Laboratorios l = lab.getLaboratorio();

    		            if (l.getId() == laboratorioMasUsado) {
    		                System.out.println(
    		                    "Laboratorio mas usado: " +
    		                    l.getlab() +
    		                    " - " +
    		                    l.getdias() +
    		                    " - " +
    		                    l.gethorarios() + ":00"
    		                );
    		            }
    		        }
    		    }

    		    break;
    		}
    	 
    	  case 5:
    	  {
    		  System.out.println("Saliendo........");
    		  break;
    	  }
    	  default:
    	  {
    		  System.out.println("ERROR SELECIONE UNA OPCION CORRERATA D:!!!");
    		  break;
    	  }
    	  }
      }while(opt !=5);
      leer.close();
	}
	
}
