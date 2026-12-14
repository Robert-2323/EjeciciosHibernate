package Ejercicios_Hibernate;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GestionLocalidad gestionLoc=new GestionLocalidad();
        SessionFactory sf=HibernateUtil.getSessionFactory();
        Session session=sf.openSession();



        int option=0;
        while(option!=6){
            System.out.println("Elija una opcion:");
            System.out.println("1. Añadir una localidad\n" +
                    "2. Consultar una localidad\n" +
                    "3. Actualizar el censo\n" +
                    "4. Eliminar una localidad\n" +
                    "5. Mostrar todas las localidades\n" +
                    "6. Salir");

            if (option>6 || option<0){
                System.out.println("Opcion no permitida");
            }
            System.out.print("Opcion: ");
            option=sc.nextInt();
            if(option==1){
                gestionLoc.insertar(sf,session,sc);
            }
            if(option==2){
                gestionLoc.mostrarLocalidad(sf,session,sc);
            }
            if(option==3){
                gestionLoc.modificarCenso(sf,session,sc);
            }
            if(option==4){
                gestionLoc.borrarLocalidad(sf,session,sc);
            }
            if(option==5){
                gestionLoc.mostrarAllLocalidades(sf,session,sc);
            }
        }
        session.close();
        sf.close();
    }
}
