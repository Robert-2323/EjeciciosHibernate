import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestorProductosHibernate {
    SessionFactory sessionFactory;
    Session session;

    public GestorProductosHibernate(SessionFactory sf,Session session){
        this.sessionFactory=sf;
        this.session=session;
    }

    /*public void insertarProducto(){
        Scanner sc= new Scanner(System.in);

        System.out.println("Introduce los datos del producto->");
        System.out.println("Nombre: ");
        String nombre=sc.next();
        System.out.println("Precio");
        double precio=sc.nextDouble();
        System.out.println("Stock: ");
        int stock=sc.nextInt();
        System.out.println("Categoria: ");
        int id_categoria=sc.nextInt();



        Transaction tx=session.beginTransaction();
        Producto producto=new Producto();

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setId_Categoria(id_categoria);

        session.persist(producto);

        tx.commit();

        System.out.println("Producto insertado correctamente");
    }*/

    public void consultarProductosPrecioMayorA(){
        Scanner sc= new Scanner(System.in);

        System.out.println("Introduce el precio por el que quieres filtrar: ");
        double precio=sc.nextDouble();

        Query <Producto> query=session.createQuery("from Producto  where precio>:precio",Producto.class);
        query.setParameter("precio",precio);
        List<Producto> productos=query.getResultList();

        for(Producto producto:productos){
            System.out.println(producto);
        }
    }

    public void mostrarProductosPorStock(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Introduce el stock del producto: ");
        int stock=sc.nextInt();

        Query <Producto> query=session.createQuery("from Producto  where precio<:stock",Producto.class);
        query.setParameter("stock",stock);
        List<Producto> productos=query.getResultList();

        for(Producto producto:productos){
            System.out.println(producto);
        }
    }

    public void mostrarProductosCategoria(){
        Query<Producto> query=session.createQuery("from Producto p join p.categoria",Producto.class);
        List<Producto> productos=query.getResultList();
        for(Producto producto:productos){
            System.out.println(producto.getNombre()+" "+producto.getCategoria());
        }
    }

   /* public void mosdificarProducto(){
        Scanner sc= new Scanner(System.in);

        System.out.println("Introduce el ID del producto que quieres modificar el precio y stock: ");
        int id=sc.nextInt();
        System.out.println("Nuevo precio: ");
        double newPrecio=sc.nextDouble();
        System.out.println("Nuevo Stock: ");
        int newStock=sc.nextInt();

        Transaction tx=session.beginTransaction();

        Producto producto=session.get(Producto.class,id);


        producto.setPrecio(newPrecio);
        producto.setStock(newStock);

        tx.commit();
        System.out.println("Producto actualizado correctamente");
    }

    public void borrarProductos(){
        Scanner sc= new Scanner(System.in);

        System.out.println("Introduce el ID del producto que quieres borrar: ");
        int id=sc.nextInt();

        Transaction tx=session.beginTransaction();

        Producto prod=session.get(Producto.class,id);

        session.remove(prod);

        System.out.println("Producto borrado correctamente");

    }*/
}
