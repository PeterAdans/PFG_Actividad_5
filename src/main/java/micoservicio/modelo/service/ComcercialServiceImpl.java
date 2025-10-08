package micoservicio.modelo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import micoservicio.modelo.entities.Comercial;
import micoservicio.modelo.entities.Pedido;
import micoservicio.repository.ComercialRepository;
import micoservicio.repository.PedidoRepository;

@Service
public class ComcercialServiceImpl implements ComercialService{
	
	@Autowired
	private ComercialRepository crepo;
	
	@Autowired
	private PedidoRepository prepo;

	@Override
	public Comercial altaComercial(Comercial comercial) {
		
		try {
			if (crepo.existsById(comercial.getIdComercial()))
				return null;
			else
				return crepo.save(comercial);
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	

	@Override
	public Comercial buscarUno(int idComercial) {
		
		return crepo.findById(idComercial).orElse(null);
	}

	@Override
	public List<Comercial> findAll() {
		// TODO Auto-generated method stub
		return crepo.findAll();
	}



	@Override
	public int eliminarComercial(int idComercial) {
		try {
			if (crepo.existsById(idComercial)) {
			    crepo.deleteById(idComercial);
			return 1;
		    }
			else
				return 0;
			
		} catch (Exception e) {
			e.printStackTrace();
			return -1;
		}
	}



	
	@Override
	public List<Comercial> byCliente(int idCliente) {
	    try {
	        // Obtener todos los pedidos y filtrar por idCliente
	        List<Pedido> pedidos = prepo.findAll();
	        List<Comercial> comerciales = new ArrayList<>();

	        for (Pedido pedido : pedidos) {
	            if (pedido.getCliente().getIdCliente() == idCliente) {
	                if (!comerciales.contains(pedido.getComercial())) {
	                    comerciales.add(pedido.getComercial());
	                }
	            }
	        }

	        return comerciales;
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>(); // Retornamos lista vacía en caso de error
	    }
	}



	@Override
	public List<Comercial> sinPedidos() {
	    try {
	        List<Comercial> todosLosComerciales = crepo.findAll(); // Obtener todos los comerciales
	        List<Pedido> todosLosPedidos = prepo.findAll(); // Obtener todos los pedidos

	        // Crear una lista para almacenar los comerciales sin pedidos
	        List<Comercial> comercialesSinPedidos = new ArrayList<>();

	        for (Comercial comercial : todosLosComerciales) {
	            boolean tienePedido = false;
	            
	            // Revisamos si el comercial aparece en la lista de pedidos
	            for (Pedido pedido : todosLosPedidos) {
	                if (pedido.getComercial().getIdComercial() == comercial.getIdComercial()) {
	                    tienePedido = true;
	                    break; // Si ya encontramos un pedido, no necesitamos seguir revisando
	                }
	            }
	            
	            // Si el comercial no tiene pedidos, lo agregamos a la lista final
	            if (!tienePedido) {
	                comercialesSinPedidos.add(comercial);
	            }
	        }

	        return comercialesSinPedidos;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>(); // Retornamos lista vacía en caso de error
	    }
	}





}
