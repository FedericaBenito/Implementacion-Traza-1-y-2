package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
public class ArticuloManufacturado {
    private Long id;
    private String denominacion;
    private Double precioVenta;
    @Builder.Default
    private Set<ArticuloInsumo> articuloInsumos = new HashSet<>();
}
