package micoservicio.modelo.service;

import java.util.List;
import java.util.Map;

import micoservicio.modelo.dto.PedidoDto;
import micoservicio.modelo.entities.Pedido;

public interface PedidoService {
	
	Pedido buscarUno(int idpedido);
	List<Pedido> pedidosPorCliente(int idCliente);
	 List<Pedido> pedidosPorComercial(int idComercial);
	 Map<String, Double> totalPedidosPorComercial();

}
