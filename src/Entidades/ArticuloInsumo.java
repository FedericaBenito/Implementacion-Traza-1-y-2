package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
public class ArticuloInsumo {
    private Long id;
    private String denominacion;
    private Double precioCompra;
    private Double precioVenta;
    private UnidadMedida unidadMedida;
    private Categoria categoria;
}
