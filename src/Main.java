import Entidades.*;
import Repositorio.InMemoryRepository;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Inicializar repositorios
        InMemoryRepository<Categoria> categoriaRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> articuloManufacturadoRepository = new InMemoryRepository<>();
        InMemoryRepository<UnidadMedida> unidadMedidaRepository = new InMemoryRepository<>();
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        InMemoryRepository<Sucursal> sucursalRepository = new InMemoryRepository<>();

        System.out.println("----------- INICIALIZANDO EL SISTEMA -----------");

        // Crear unidades de medida
        UnidadMedida unidadKilo = UnidadMedida.builder().denominacion("Kilogramo").build();
        unidadMedidaRepository.save(unidadKilo);

        UnidadMedida unidadLitro = UnidadMedida.builder().denominacion("Litro").build();
        unidadMedidaRepository.save(unidadLitro);

        // Crear categorías
        Categoria categoriaBebidas = Categoria.builder().denominacion("Bebidas").build();
        categoriaRepository.save(categoriaBebidas);

        Categoria categoriaComida = Categoria.builder().denominacion("Comida").build();
        categoriaRepository.save(categoriaComida);

        // Crear artículos insumo
        ArticuloInsumo azucar = ArticuloInsumo.builder()
                .denominacion("Azúcar")
                .precioCompra(10.5)
                .precioVenta(15.75)
                .unidadMedida(unidadKilo)
                .categoria(categoriaComida)
                .build();
        articuloInsumoRepository.save(azucar);

        ArticuloInsumo cafe = ArticuloInsumo.builder()
                .denominacion("Café")
                .precioCompra(50.0)
                .precioVenta(75.0)
                .unidadMedida(unidadKilo)
                .categoria(categoriaBebidas)
                .build();
        articuloInsumoRepository.save(cafe);

        // Crear artículos manufacturados
        Set<ArticuloInsumo> insumosCafeConLeche = new HashSet<>();
        insumosCafeConLeche.add(azucar);
        insumosCafeConLeche.add(cafe);

        ArticuloManufacturado cafeConLeche = ArticuloManufacturado.builder()
                .denominacion("Café con Leche")
                .precioVenta(50.0)
                .articuloInsumos(insumosCafeConLeche)
                .build();
        articuloManufacturadoRepository.save(cafeConLeche);

        // Crear país, provincias, localidades y domicilios
        Pais argentina = Pais.builder().nombre("Argentina").build();

        Provincia buenosAires = Provincia.builder()
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();

        Localidad caba = Localidad.builder()
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        Domicilio domicilio1 = Domicilio.builder()
                .calle("Calle Falsa")
                .numero(123)
                .cp(1000)
                .piso(1)
                .nroDpto(1)
                .localidad(caba)
                .build();

        // Crear empresas
        Empresa empresa1 = Empresa.builder()
                .nombre("Cafetería Central")
                .razonSocial("Cafetería Central S.A.")
                .cuil(30112233445L)
                .build();
        empresaRepository.save(empresa1);

        // Crear sucursales
        Sucursal sucursal1 = Sucursal.builder()
                .nombre("Sucursal Centro")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(20, 0))
                .esCasaMatriz(true)
                .domicilio(domicilio1)
                .empresa(empresa1)
                .build();
        sucursalRepository.save(sucursal1);

        // Asignar sucursal a empresa
        Set<Sucursal> sucursalesEmpresa1 = new HashSet<>();
        sucursalesEmpresa1.add(sucursal1);
        empresa1.setSucursales(sucursalesEmpresa1);

        System.out.println("----------- DATOS INICIALIZADOS CORRECTAMENTE -----------");
    }
}
