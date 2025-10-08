package micoservicio.modelo.dto;

import java.io.Serializable;
import java.time.LocalDate;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import micoservicio.modelo.entities.Pedido;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(of="idPedido")
@Builder
public class PedidoDto implements Serializable{
		
	private static final long serialVersionUID = 1L;
	
	private static final  ModelMapper modelMapper = new ModelMapper();
	
	
	private int idPedido;
	private double importe;
	private LocalDate fecha;
	private int idCliente;
	private int idComercial;
	
	public Pedido convertTopedido() {
		
		return modelMapper.map(this, Pedido.class);
		
		
		
	}

}
