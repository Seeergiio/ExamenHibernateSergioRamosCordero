import modelo.Pedido;
import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.*;

import java.time.LocalDate;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) { // Firma estándar
        Pedido pedido = new Pedido("Sergio@gmail.com", LocalDate.now(),"CREADO");

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(pedido);
        tx.commit();

        System.out.println("Pedido guardado: " + pedido);

        session.close();
        HibernateUtil.shutdown();
    }
}