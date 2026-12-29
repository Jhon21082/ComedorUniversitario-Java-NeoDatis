package dao;

import modelo.Estudiante;
import modelo.Menu;
import modelo.Ticket;
import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.Objects;
import org.neodatis.odb.core.query.IQuery;
import org.neodatis.odb.core.query.criteria.Where;
import org.neodatis.odb.impl.core.query.criteria.CriteriaQuery;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las operaciones CRUD y la persistencia de estudiantes, menús
 * y tickets en la base de datos orientada a objetos NeoDatis ODB.
 *
 * @author Jhon21082 
 * @author Anderson50452
 * @author jhonespezanahuincopa-blip
 * @version 1.0
 */
public class ComedorDAO {
    private final String DB_NAME = "comedor.neodatis";
    // --- ESTUDIANTES ---
    /**
     * Registra un nuevo estudiante en la base de datos verificando que no
     * exista previamente otro con el mismo código.
     *
     * @param est Objeto Estudiante que se desea guardar.
     * @return true si el estudiante se registró correctamente, false si ya existía.
     */
    public boolean guardarEstudiante(Estudiante est) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(DB_NAME);
            IQuery query = new CriteriaQuery(Estudiante.class, Where.equal("codigo", est.getCodigo()));
            if (!odb.getObjects(query).isEmpty()) {
                return false; // Ya existe un estudiante con ese código
            }
            odb.store(est);
            return true;
        } finally {
            if (odb != null) odb.close();
        }
    }

    public List<Estudiante> listarEstudiantes() {
        ODB odb = null;
        List<Estudiante> lista = new ArrayList<>();
        try {
            odb = ODBFactory.open(DB_NAME);
            Objects<Estudiante> objs = odb.getObjects(Estudiante.class);
            while (objs.hasNext()) {
                lista.add(objs.next());
            }
        } finally {
            if (odb != null) odb.close();
        }
        return lista;
    }

    public Estudiante buscarEstudiantePorCodigo(String codigo) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(DB_NAME);
            IQuery query = new CriteriaQuery(Estudiante.class, Where.equal("codigo", codigo));
            Objects<Estudiante> objs = odb.getObjects(query);
            return objs.isEmpty() ? null : objs.getFirst();
        } finally {
            if (odb != null) odb.close();
        }
    }

    // --- MENÚS ---
    public void guardarMenu(Menu menu) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(DB_NAME);
            odb.store(menu);
        } finally {
            if (odb != null) odb.close();
        }
    }

    public List<Menu> listarMenus() {
        ODB odb = null;
        List<Menu> lista = new ArrayList<>();
        try {
            odb = ODBFactory.open(DB_NAME);
            Objects<Menu> objs = odb.getObjects(Menu.class);
            while (objs.hasNext()) {
                lista.add(objs.next());
            }
        } finally {
            if (odb != null) odb.close();
        }
        return lista;
    }

    // --- TICKETS (Descuenta stock del menú) ---
    public String emitirTicket(String codigoEstudiante, int idMenu, String hora) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(DB_NAME);
            
            IQuery qEst = new CriteriaQuery(Estudiante.class, Where.equal("codigo", codigoEstudiante));
            Objects<Estudiante> ests = odb.getObjects(qEst);
            if (ests.isEmpty()) return "Error: Estudiante no encontrado.";
            Estudiante est = ests.getFirst();

            IQuery qMenu = new CriteriaQuery(Menu.class, Where.equal("id", idMenu));
            Objects<Menu> menus = odb.getObjects(qMenu);
            if (menus.isEmpty()) return "Error: Menú no encontrado.";
            Menu menu = menus.getFirst();

            if (menu.getStock() <= 0) return "Error: No hay stock disponible para este menú.";

            int nuevoId = odb.getObjects(Ticket.class).size() + 1;
            menu.reducirStock();
            odb.store(menu); // Actualiza el stock en NeoDatis

            Ticket ticket = new Ticket(nuevoId, est, menu, hora);
            odb.store(ticket);
            return "Ticket emitido con éxito:\n" + ticket;
        } finally {
            if (odb != null) odb.close();
        }
    }

    public List<Ticket> listarTickets() {
        ODB odb = null;
        List<Ticket> lista = new ArrayList<>();
        try {
            odb = ODBFactory.open(DB_NAME);
            Objects<Ticket> objs = odb.getObjects(Ticket.class);
            while (objs.hasNext()) {
                lista.add(objs.next());
            }
        } finally {
            if (odb != null) odb.close();
        }
        return lista;
    }
}