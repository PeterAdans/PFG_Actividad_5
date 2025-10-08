package micoservicio.modelo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import micoservicio.modelo.dto.PedidoDto;
import micoservicio.modelo.entities.Comercial;
import micoservicio.modelo.entities.Pedido;
import micoservicio.repository.PedidoRepository;
@Service
public class PedidoServiceImpl implements PedidoService {
	@Autowired
	PedidoRepository prepo;

	@Override
	public Pedido buscarUno(int idpedido) {
		return prepo.findById(idpedido).orElse(null);
		
	}
	
	
	@Override
	public List<Pedido> pedidosPorCliente(int idCliente) {
	    List<Pedido> todosLosPedidos = prepo.findAll(); // Obtiene todos los pedidos
	    List<Pedido> pedidosDelCliente = new ArrayList<>();

	    for (Pedido pedido : todosLosPedidos) {
	        if (pedido.getCliente().getIdCliente() == idCliente) {
	            pedidosDelCliente.add(pedido);
	        }
	    }

	    return pedidosDelCliente;
	}


	@Override
	public List<Pedido> pedidosPorComercial(int idComercial) {
	    List<Pedido> todosLosPedidos = prepo.findAll();
	    List<Pedido> pedidosDelComercial = new ArrayList<>();

	    for (Pedido pedido : todosLosPedidos) {
	        if (pedido.getComercial().getIdComercial() == idComercial) {
	            pedidosDelComercial.add(pedido);
	        }
	    }

	    return pedidosDelComercial;
	}


	@Override
	public Map<String, Double> totalPedidosPorComercial() {
	    List<Pedido> pedidos = prepo.findAll(); // Obtener todos los pedidos

	    return pedidos.stream()
	            .filter(pedido -> pedido.getComercial() != null) // Evitar comerciales nulos
	            .collect(Collectors.groupingBy(
	                    pedido -> {
	                        Comercial comercial = pedido.getComercial();
	                        String nombreCompleto = comercial.getNombre() + " " + comercial.getApellido1();
	                        if (comercial.getApellido2() != null) {
	                            nombreCompleto += " " + comercial.getApellido2();
	                        }
	                        return nombreCompleto;
	                    },
	                    Collectors.summingDouble(Pedido::getImporte) // Sumar importes por comercial
	            ));
	}



}
