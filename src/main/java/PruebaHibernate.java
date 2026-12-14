import Ejercicios_Hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Scanner;

public class PruebaHibernate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        SessionFactory sf= HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        GestorProductosHibernate gestorProductos=new GestorProductosHibernate(sf,session);

        int option=-1;
        while (option!=0){
            System.out.println("0-Salir\n" +
                                "1-Insertar Producto\n" +
                                "2-Mostrar productos\n" +
                                "3-Modificar un producto\n" +
                                "4-Eliminar un producto\n");
            System.out.println("Elige una opcion: ");
            option=sc.nextInt();

            if (option==1){
                //gestorProductos.insertarProducto();
            }
            if (option==2){
                int option2=-1;
                while (option2!=0){
                    System.out.println("1-Mostrar los productos cuyo precio sea superior a una cantidad indicada.\n" +
                            "2-Mostrar los productos cuyo stock sea inferior a una cantidad indicada.\n" +
                            "3-Buscar un producto por su nombre.\n" +
                            "4-Mostrar todos los productos ordenados por precio, de mayor a menor.\n" +
                            "5-Mostrar productos con categoria.");
                    System.out.println("Elige una opcion: ");
                    option2=sc.nextInt();
                    if (option2==1){
                        gestorProductos.consultarProductosPrecioMayorA();
                    }
                    if (option2==2){
                        gestorProductos.mostrarProductosPorStock();
                    }
                    if (option2==5){
                        gestorProductos.mostrarProductosCategoria();
                    }
                }
            }
            if (option==3){
                //gestorProductos.mosdificarProducto();
            }
            if (option==4){
                //gestorProductos.borrarProductos();
            }
        }
        session.close();
        sf.close();

        System.out.println("Programa cerrado. Adios!!");



    }
}
