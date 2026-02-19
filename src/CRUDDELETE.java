import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class CRUDDELETE {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            Long lineaIdABorrar = 4L;


            PedidoLinea linea = session.get(PedidoLinea.class, lineaIdABorrar);

            if (linea != null) {

                session.remove(linea);

                tx.commit();
                System.out.println("Se ha borrado la ID " + lineaIdABorrar);
            } else {
                System.out.println("No se encontró la ID: " + lineaIdABorrar);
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
