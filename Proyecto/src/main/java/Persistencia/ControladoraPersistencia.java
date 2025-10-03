package Persistencia;

import Logica.Contacto;
import java.util.ArrayList;
import java.util.List;


public class ControladoraPersistencia {
    ContactoJpaController conJPA =  new ContactoJpaController();

    public void crearContacto(Contacto contacto) {
        conJPA.create(contacto);
    }
    public void eliminarContacto(int id){
        try{
            conJPA.destroy(id);
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }

    public void modificarContacto(Contacto contacto) {
        try{
            conJPA.edit(contacto);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public Contacto traerContacto(int id) {
       
        return conJPA.findContacto(id);
    }

    public ArrayList<Contacto> traerListaContactos() {
        
        List<Contacto> lista = conJPA.findContactoEntities();
        ArrayList<Contacto> listaContacto = new ArrayList<Contacto>(lista);
        return listaContacto;
    }
}
