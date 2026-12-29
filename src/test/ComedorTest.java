package test;

import dao.ComedorDAO;
import modelo.Estudiante;
import modelo.Menu;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComedorTest {

    @Test
    public void testNoPermiteEstudianteDuplicado() {
        ComedorDAO dao = new ComedorDAO();
        String codigoPrueba = "TEST999";
        
        Estudiante est1 = new Estudiante(codigoPrueba, "Ana Torres", "Derecho", true);
        dao.guardarEstudiante(est1); // Primer registro (o ya existente)
        
        // Intentar registrar otro con el mismo código debe devolver false
        boolean resultado = dao.guardarEstudiante(est1);
        assertFalse(resultado, "No debe permitir registrar dos estudiantes con el mismo código");
    }

    @Test
    public void testReducirStockMenu() {
        Menu menu = new Menu(999, "24/12/2026", "Almuerzo", "Lomo Saltado", 5);
        menu.reducirStock();
        assertEquals(4, menu.getStock(), "El stock debe bajar de 5 a 4");
    }

    @Test
    public void testEmitirTicketEstudianteInexistente() {
        ComedorDAO dao = new ComedorDAO();
        String respuesta = dao.emitirTicket("NO_EXISTE_123", 1, "12:00:00");
        assertTrue(respuesta.contains("Error: Estudiante no encontrado"), 
                "Debe mostrar error si el estudiante no existe");
    }
}