package micoservicio.modelo.dto;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import micoservicio.modelo.entities.Comercial;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idComercial")
@Builder

public class ComercialDto {
	
	private static ModelMapper modelMapper;
	private int idComercial;
	private String nombre;
	private String apellido1;
	private String apellido2;
	
	
	public Comercial covertToComercial() {
		modelMapper = new ModelMapper();
		
		
		Comercial comercial = new Comercial();
		
		modelMapper.map(this, comercial);
		
		return comercial;
		
		
		
		
		
		
	}

}
