

package com.mycompany.codigo_asutoestopista;

import java.util.*;
public class Codigo_asutoestopista {

    public static void main(String[] args) {
       Scanner leer = new Scanner(System.in);
       int posActual = 1;
       int galaxiAnterior = 0;
       boolean seguir = true;
       tablero(posActual);
       while (seguir && posActual != -1) {
           String direccion = galaxia();
           int galaxia2 = reducirDireccion(direccion);
           System.out.println("Tirando dados \n...");
           System.out.println("Ha salido la Galaxia " + direccion);
           int diferencia = diferencia(galaxiAnterior, galaxia2);
           System.out.println("La diferencia entre galaxias es: " + diferencia);
           if (diferencia <= 4) {
               System.out.println("Activar el transporte intergalactico es seguro. Avanza: " + diferencia + " casillas");
               posActual = posActual + diferencia;
           } else {
               System.out.println("Activar el transporte intergalactico supondría riesgos así que estamos mejor en esta galaxia. Avanza: 0 casillas");
           }

           switch (posActual) {
               case 31:
                   System.out.println("Se ha encontrado con unos alienigenas muy poderosos, LOS FLORES, te escoltaran lejos de aqui. Posicion actual: 13");
                   posActual = 13;
                   break;
               case 33:
                   System.out.println("¡Has entrado en el agujero negro! Aqui acabo tu vida");
                   posActual = -1;
                   break;
               case 42:
                   System.out.println("¡Llegaste a buen puerto felicidades Terrícola!");
                   posActual = -1;
                   break;
               default:
                   if (posActual > 42) {
                       System.out.println("¡Los yadrats se han enterado de tu existencia! Te enviaran de vuelta a la casilla 1, no quieren verte de vuelta por aqui");
                       posActual = 1;
                   }
                   break;
           }
           // actualizar galaxia anterior para la siguiente tirada
           galaxiAnterior = galaxia2;
           tablero(posActual);
        
           System.out.println("Escriba cualquier caracter para continuar o S para salir");
           String salir = leer.nextLine();
           if (salir.equalsIgnoreCase("S")) {
               seguir = false;
           }
       }
       System.out.println("Juego terminado.");
       leer.close();
   }
    public static void tablero(int posActual) {
		System.out.println("Este es el tablero: ");
		int tablero[][]= new int [7][6];
		int contador=0;
		for (int i=0; i<=6; i++) {
			for(int j=0; j<=5; j++) {
				contador++;
				tablero[i][j]=contador;
			}
		}
		for (int i=0; i<=6; i++) {
			for(int j=0; j<=5; j++) {
				if(posActual==tablero[i][j]) {
					System.out.print("[X] \t");
				}else {
					System.out.print("["+ tablero[i][j] + "] \t");
				}
			}
			System.out.println();
		}
	}
	public static String galaxia () {
		int num1= (int)(Math.random()*9)+1;
		int num2= (int)(Math.random()*9)+1;
		int num3= (int)(Math.random()*9)+1;
		return String.valueOf(num1)+String.valueOf(num2)+String.valueOf(num3);
	}
	public static int reducirDireccion (String direccion) {
		int distancia=0;
		for(int i=0; i<=direccion.length()-1; i++ ) {
			distancia=distancia+Character.getNumericValue(direccion.charAt(i));
		}
		if(distancia>9) {
			return reducirDireccion(String.valueOf(distancia));
		}
		return distancia;
	}
	
	public static int diferencia (int galaxiaActual, int sigGalaxia ) {
		int diferencia= sigGalaxia-galaxiaActual;
		if (diferencia<0) {
			diferencia= diferencia*-1;
		}
		return diferencia;
	}

}
