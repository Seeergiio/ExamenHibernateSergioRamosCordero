import modelo.Pedido;
import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;


public class CRUDCREATE  {

public static void main(String[] args) {

    Session session = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = session.beginTransaction();

    try {
        Pedido pedido = session.get(Pedido.class, 2L);

        if (pedido != null) {

            PedidoLinea nuevaLinea = new PedidoLinea();
            nuevaLinea.setPedido(pedido);
            nuevaLinea.setProducto("Teclado Gaming");
            nuevaLinea.setCantidad(1);
            nuevaLinea.setPrecioUnitario(new BigDecimal("120.99"));


            session.persist(nuevaLinea);
            tx.commit();
            System.out.println("Producto insertados: " + nuevaLinea.getId());
        } else {
            System.out.println("No existe un pedido con el ID 2");
        }
    } catch (Exception e) {
        if (tx != null) tx.rollback();
        e.printStackTrace();
    } finally {
        session.close();
        HibernateUtil.shutdown();
    }
}
}