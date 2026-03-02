package projectleft;

import java.util.Scanner;

public class Metodos 
{
     public objProducto[][] llenar(objProducto[][]m, Scanner sc)
    {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
               objProducto o = new objProducto();
                System.out.print("Ingrese el nombre del producto: ");
                o.setNombre(sc.next());
                System.out.print("ingrese el precio: ");
                o.setVr(sc.nextInt());
                System.out.print("Ingrese la cantidad: ");
                o.setCant(sc.nextInt());
                System.out.println(" ");
                if (o.getCant()!= 0) 
                    o.setDisp(true);
                else 
                    o.setDisp(false);
                m[i][j] = o;
            }
        }
        return m;
    }
    public void MostrarMatriz(objProducto[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Nombre: " + m[i][j].getNombre());
                System.out.println("Precio: " + m[i][j].getVr());
                System.out.println("Cantidad: " + m[i][j].getCant());
                if (m[i][j].isDisp()) {
                    System.out.println("El producto está disponible");
                } else {
                    System.out.println("El producto NO está disponible");
                }
                System.out.println("'----------------------------------------- '\n");
            }
        }
    }
    public objProducto[][] Buscar(objProducto[][]m, int n)
    {
        objProducto[][] Nm = new objProducto[n][n];
        int fila=0, columna =0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                if (m[i][j].isDisp()) //significa true sin usar (== true)
                {
                    Nm[fila][columna] = m[i][j];
                    columna++;

                    //si se llena la columna, pasa a la sgt
                    if (columna == n) 
                    {
                        columna = 0;
                        fila++;
                    }
                }
            }
        }
        return Nm;
    }
}
