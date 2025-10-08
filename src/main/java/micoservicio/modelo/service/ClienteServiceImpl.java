package micoservicio.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import micoservicio.modelo.entities.Cliente;
import micoservicio.modelo.entities.Comercial;
import micoservicio.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService{
	
	@Autowired
	private ClienteRepository clienteRepository;

	@Override
	public Cliente altaCliente(Cliente cliente) {
		try {
			if (clienteRepository.existsById(cliente.getIdCliente()))
				return null;
			else
				return clienteRepository.save(cliente);
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public int eliminarCliente(int idCliente) {
		try {
			if (clienteRepository.existsById(idCliente)) {
				clienteRepository.deleteById(idCliente);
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
	public Cliente buscarUno(int idCliente) {
		return clienteRepository.findById(idCliente).orElse(null);
	}

	

	@Override
	public List<Cliente> findAll() {
		
		return clienteRepository.findAll();
	}

	

}
