package micoservicio.modelo.service;

import java.util.List;

import micoservicio.modelo.entities.Cliente;
import micoservicio.modelo.entities.Comercial;

public interface ClienteService {
	
Cliente altaCliente(Cliente cliente);
    
    int eliminarCliente(int idCliente);
    
    Cliente buscarUno(int idCliente);
    
    List<Cliente> findAll();
    
    

}
