package Ejercicios_Hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

public class GestionLocalidad {

    public GestionLocalidad() {}

    public  void insertar(SessionFactory sf,Session session,Scanner sc){
        Transaction tx=null;
        try {
            tx=session.beginTransaction();

            System.out.println("Introduce los datos de la localidad que desea insertar: ");
            System.out.println("Introduce el codigo de la localidad: ");
            String cod_loc = sc.next();
            System.out.println("Introduce el nombre de la localidad: ");
            String nombre = sc.next();
            System.out.println("Introduce el censo de la localidad: ");
            int censo = sc.nextInt();
            System.out.println("Introduce el habitantes de la localidad: ");
            int habitantes = sc.nextInt();
            System.out.println("Introduce el nombre de la provincia: ");
            String nombre_provincia = sc.next();

            Localidad localidad = new Localidad(cod_loc,nombre,censo,habitantes,nombre_provincia);
            session.persist(localidad);
            tx.commit();

        }catch (Exception e){
            System.out.println("Error al insertar los datos de la localidad: "+e.getMessage());
            tx.rollback();
        }




    }

    public void mostrarLocalidad(SessionFactory sf, Session session, Scanner sc){
        System.out.println("Introduce la ID de la localidad que desea buscar: ");
        String cod_loc = sc.next();

        if (cod_loc.length()>4 || cod_loc.isEmpty()){
            System.out.println("La localidad que desea buscar no es valida");
        }else {
            Localidad localidad =session.get(Localidad.class,cod_loc);

            if(localidad==null){
                System.out.println("La localidad introducida no existe");
            }else {
                System.out.println(localidad);
            }
        }
    }

    public void modificarCenso(SessionFactory sf, Session session, Scanner sc){
        Transaction tx=null;
        try {
            tx=session.beginTransaction();
            System.out.println("Introduce la ID de la localidad que desea buscar: ");
            String cod_loc = sc.next();
            if (cod_loc.length()>4 || cod_loc.isEmpty()){
                System.out.println("La localidad que desea buscar no es valida");
            }else {
                Localidad localidad =session.get(Localidad.class,cod_loc);

                if(localidad==null){
                    System.out.println("La localidad introducida no existe");
                }else {
                    System.out.println("Introduce el nuevo censo: ");
                    localidad.setCenso(sc.nextInt());
                    session.merge(localidad);
                    tx.commit();
                }
            }

        } catch (Exception e) {
            System.out.println("Error al modificar los datos de la localidad: "+e.getMessage());
            tx.rollback();
        }
    }

    public void borrarLocalidad(SessionFactory sf, Session session, Scanner sc){
        Transaction tx=null;
        try {
            tx=session.beginTransaction();
            System.out.println("Introduce la ID de la localidad que desea buscar: ");
            String cod_loc = sc.next();
            if (cod_loc.length()>4 || cod_loc.isEmpty()){
                System.out.println("La localidad que desea buscar no es valida");
            }else {
                Localidad localidad =session.get(Localidad.class,cod_loc);

                if(localidad==null){
                    System.out.println("La localidad introducida no existe");
                }else {
                    System.out.println("Introduce el nuevo censo: ");
                    session.remove(localidad);
                    tx.commit();
                }
            }

        } catch (Exception e) {
            System.out.println("Error al modificar los datos de la localidad: "+e.getMessage());
            tx.rollback();
        }

    }

    public void mostrarAllLocalidades(SessionFactory sf, Session session, Scanner sc){
        List<Localidad> localidades = session.createQuery("FROM Localidad", Localidad.class).getResultList();

        for (Localidad r : localidades) {
            System.out.println(r);
        }
    }
}
