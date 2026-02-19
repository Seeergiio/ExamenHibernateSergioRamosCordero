import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class CRUDUPDATE {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            Long lineaIdAActualizar = 2L;


            PedidoLinea linea = session.get(PedidoLinea.class, lineaIdAActualizar);

            if (linea != null) {

                linea.setCantidad(120);

                tx.commit();
                System.out.println("Cantidda actualizada de la ID: " + lineaIdAActualizar);
            } else {
                System.out.println("No se ha encontrado esa ID: " + lineaIdAActualizar);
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
