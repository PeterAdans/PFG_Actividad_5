package micoservicio.restcontroller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import micoservicio.modelo.dto.PedidoDto;
import micoservicio.modelo.entities.Comercial;
import micoservicio.modelo.entities.Pedido;
import micoservicio.modelo.service.ComercialService;
import micoservicio.modelo.service.PedidoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pedidos")
public class PedidorestController {
	
	@Autowired
	private PedidoService pserv;
	
	@Autowired
	private ModelMapper maper;
	
	@GetMapping("/uno/{idPedido}")
	public ResponseEntity<Pedido> uno(@PathVariable int idPedido) {
		Pedido pedido = pserv.buscarUno(idPedido);
		System.out.println(pedido);
		PedidoDto pdto = new PedidoDto();
		if (pedido != null) {
	//		maper.map(pdto, pedido);
			pdto = maper.map(pedido, PedidoDto.class);
			System.out.println(pdto);
		}
		return new ResponseEntity<Pedido>(pedido, HttpStatus.OK);
	}
	
	
	 @GetMapping("/{idComercial}")
	    public ResponseEntity<List<PedidoDto>> pedidosPorComercial(@PathVariable int idComercial) {
	        List<Pedido> pedidos = pserv.pedidosPorComercial(idComercial);

	        if (pedidos.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }

	        // Convertimos los pedidos a PedidoDto usando ModelMapper
	        List<PedidoDto> pedidosDto = pedidos.stream()
	                .map(pedido -> maper.map(pedido, PedidoDto.class)) // Cambio de modelMapper -> maper
	                .collect(Collectors.toList());

	        return new ResponseEntity<>(pedidosDto, HttpStatus.OK);
	    }
	 
	 @GetMapping("/totalpedidos")
	    public ResponseEntity<Map<String, Double>> totalPedidos() {
	        Map<String, Double> resultado = pserv.totalPedidosPorComercial();

	        if (resultado.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }

	        return new ResponseEntity<>(resultado, HttpStatus.OK);
	    }
	 
	 
	 
}
