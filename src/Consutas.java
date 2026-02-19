import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class Consutas {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {

            System.out.println("Consulta 1");
            Long b1PedidoId = 2L;
            String hqlB1 = "FROM PedidoLinea l WHERE l.pedido.id = :pedidoId ORDER BY l.producto";

            Query<PedidoLinea> queryB1 = session.createQuery(hqlB1, PedidoLinea.class);
            queryB1.setParameter("pedidoId", b1PedidoId);

            List<PedidoLinea> lineasB1 = queryB1.list();
            for (PedidoLinea l : lineasB1) {
                System.out.println("Producto: " + l.getProducto() + " Cantidad: " + l.getCantidad());
            }
            System.out.println();


            System.out.println("Consulta 2");
            String estadoAExcluir = "CANCELADO";
            String hqlB2 = "SELECT l.pedido.id, SUM(l.cantidad * l.precioUnitario) " +
                    "FROM PedidoLinea l " +
                    "WHERE l.pedido.estado <> :estadoExcluido " +
                    "GROUP BY l.pedido.id " +
                    "ORDER BY l.pedido.id";

            Query<Object[]> queryB2 = session.createQuery(hqlB2, Object[].class);
            queryB2.setParameter("estadoExcluido", estadoAExcluir);

            List<Object[]> resultadosB2 = queryB2.list();
            for (Object[] fila : resultadosB2) {
                Long idPedido = (Long) fila[0];
                Object total = fila[1];
                System.out.println("Pedido ID: " + idPedido + " Total acumulado: " + total);
            }
            System.out.println();


            System.out.println("Consulta 3");
            Long b3PedidoId = 2L;
            String hqlB3 = "SELECT new LineaDTO(l.producto, l.cantidad, l.precioUnitario) " +
                    "FROM PedidoLinea l " +
                    "WHERE l.pedido.id = :pedidoId " +
                    "ORDER BY l.producto";

            Query<LineaDTO> queryB3 = session.createQuery(hqlB3, LineaDTO.class);
            queryB3.setParameter("pedidoId", b3PedidoId);

            List<LineaDTO> resultadosB3 = queryB3.list();
            for (LineaDTO dto : resultadosB3) {

                System.out.println("- " + dto.toString());
            }
            System.out.println();


            System.out.println("Consulta 4");
            Long b4LineaId = 2L;

            String hqlB4 = "SELECT l FROM PedidoLinea l JOIN FETCH l.pedido WHERE l.id = :lineaId";
            Query<PedidoLinea> queryB4 = session.createQuery(hqlB4, PedidoLinea.class);
            queryB4.setParameter("lineaId", b4LineaId);

            PedidoLinea lineaB4 = queryB4.uniqueResult();

            if (lineaB4 != null) {
                System.out.println("Pertenece al cliente: " + lineaB4.getPedido().getClienteEmail());
            } else {
                System.out.println("No existe ninguna línea con el ID " + b4LineaId);
            }

        } catch (Exception e) {
            System.err.println("Ocurrió un error al ejecutar las consultas HQL:");
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}
