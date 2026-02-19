import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class CRUDREAD {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            Long pedidoIdBuscado = 2L;


            String hql = "FROM PedidoLinea l WHERE l.pedido.id = :pedidoId ORDER BY l.producto";
            Query<PedidoLinea> query = session.createQuery(hql, PedidoLinea.class);
            query.setParameter("pedidoId", pedidoIdBuscado);

            List<PedidoLinea> lineas = query.list();


            for (PedidoLinea linea : lineas) {
                System.out.println("ID: " + linea.getId() + " Producto: " + linea.getProducto() + " Cantidad: " + linea.getCantidad());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}
