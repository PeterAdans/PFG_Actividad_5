package micoservicio.modelo.service;

import java.util.List;

import micoservicio.modelo.entities.Comercial;
import micoservicio.modelo.entities.Pedido;

public interface ComercialService {
	Comercial altaComercial (Comercial comercial);
	int eliminarComercial(int idComercial);
	Comercial buscarUno(int idComercial);
	List<Comercial> findAll();
	List<Comercial> byCliente(int idCliente);
	List<Comercial> sinPedidos();
}
