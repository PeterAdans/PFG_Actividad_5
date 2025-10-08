package micoservicio.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import micoservicio.modelo.dto.ComercialDto;
import micoservicio.modelo.entities.Comercial;
import micoservicio.modelo.service.ComercialService;
import micoservicio.modelo.service.PedidoService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/jefecomercial")
public class ComercialrestController {
	
	@Autowired
	private ComercialService comercialservice;
	
	@Autowired 
	private PedidoService pserv;
	
	
	
	@PostMapping("/alta")
	public ResponseEntity<Comercial> alta(@RequestBody Comercial comercial) {
		
		return  new ResponseEntity<Comercial>(comercialservice.altaComercial(comercial), HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/eliminar/{idComercial}")
	public ResponseEntity<String> eliminar(@PathVariable int idComercial) {
		switch(comercialservice.eliminarComercial(idComercial)) {
		case 1: return new ResponseEntity<String>("Comercial eliminado correctamente", HttpStatus.OK);
		case 0: return new ResponseEntity<String>("Comercial no existe", HttpStatus.NOT_FOUND);
		case -1: return new ResponseEntity<String>("Problema en la base de datos. Llame a servicio técnico", HttpStatus.CONFLICT);
		default: return null;
		}
	}
	
	
	@GetMapping("/uno/{idComercial}")
	public ResponseEntity<?> uno(@PathVariable int idComercial) {
		Comercial comercial = comercialservice.buscarUno(idComercial);
		if (comercial != null)
			return new ResponseEntity<Comercial>(comercial, HttpStatus.OK);
		else 
		    return new ResponseEntity<String>("Producto no existe", HttpStatus.NOT_FOUND);
	}
	
	
	@GetMapping("/bycliente/{idCliente}")
	public ResponseEntity<List<Comercial>> byCliente(@PathVariable int idCliente) {
		List<Comercial> comercial = comercialservice.byCliente(idCliente);
		
		if (comercial.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		    return new ResponseEntity<>(comercial, HttpStatus.OK);
	}
	
	
	 @GetMapping("/sinpedidos") // <-- Nuevo endpoint
	    public ResponseEntity<List<Comercial>> sinPedidos() {
	        List<Comercial> comercial = comercialservice.sinPedidos();

	        if (comercial.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }
	        
	        return new ResponseEntity<>(comercial, HttpStatus.OK);
	    }

	
	
	
	
	
	

}
