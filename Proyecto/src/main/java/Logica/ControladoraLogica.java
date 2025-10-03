
package Logica;
import Persistencia.ControladoraPersistencia;
import java.util.ArrayList;

public class ControladoraLogica {
    
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public void crearContacto(Contacto contacto){
        controlPersis.crearContacto(contacto);
    };
    
    public void eliminarContacto(int id){
        controlPersis.eliminarContacto(id);
    };
    
    public void modificarContacto(int id, Contacto nuevo){
        Contacto contacto = traerContacto(id);
        contacto.setNombre(nuevo.getNombre());        
        contacto.setApellido(nuevo.getApellido());
        contacto.setTelefono(nuevo.getTelefono());
        contacto.setEdad(nuevo.getEdad());
        contacto.setDireccion(nuevo.getDireccion());

        
        controlPersis.modificarContacto(contacto);
    }
    
    public Contacto traerContacto(int id){
        return controlPersis.traerContacto(id);
    }
    
    public ArrayList<Contacto> traerListaContactos(){
        return controlPersis.traerListaContactos();
    }
}
