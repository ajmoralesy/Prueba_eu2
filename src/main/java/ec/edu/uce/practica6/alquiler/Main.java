package ec.edu.uce.practica6.alquiler;

import java.lang.classfile.ClassFile.Option;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.practica6.alquiler.application.BicicletaService;
import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;
import ec.edu.uce.practica6.alquiler.infrastracture.extension.ReporteConsola;
import ec.edu.uce.practica6.alquiler.infrastracture.extension.ReporteTXT;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private BicicletaService bicicletaService;
    @Inject
    private ReporteConsola reporteConsola;

    @Inject
    private ReporteTXT reporteTXT;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Buscar por codigo");
        Optional<Bicicleta> buscarPorCodigo = this.bicicletaService.buscarPorCodigo("B003");
        buscarPorCodigo.ifPresentOrElse(System.out::println, () -> System.out.println("No se encontro"));
        System.out.println("Listar bicicletas con tarifa > 6.00");
        List<Bicicleta> buscarMayorTarifa = this.bicicletaService.buscarMayorTarifa(6.00);
        if (buscarMayorTarifa.isEmpty()) {
            System.out.println("No se encontraron bicicletas");
        } else {
            buscarMayorTarifa.forEach(System.out::println);
        }
        System.out.println("Buscar por modelo");
        Optional<Bicicleta> buscarPorModelo = this.bicicletaService.buscarPorModelo("Urbana");
        buscarPorModelo.ifPresentOrElse(System.out::println, () -> System.out.println("No se encontro"));
        System.out.println("Listar bicicletas con tarifa <= 8.00");
        List<Bicicleta> buscarMenorTarifa = this.bicicletaService.buscarMenorTarifa(8.00);
        if (buscarMenorTarifa.isEmpty()) {
            System.out.println("No se encontraron bicicletas");
        } else {
            buscarMenorTarifa.forEach(System.out::println);
        }
        System.out.println("Buscar por codigo named");
        Optional<Bicicleta> buscarPorCodigoNamed = this.bicicletaService.buscarPorCodigoNamed("B001");
        buscarPorCodigoNamed.ifPresentOrElse(System.out::println, () -> System.out.println("No se encontro"));
        System.out.println("Listar bicicletas empiezan con e");
        List<Bicicleta> listarE = this.bicicletaService.ListarEmpiezaE("E");
        if (listarE.isEmpty()) {
            System.out.println("No se encontraron bicicletas");
        } else {
            listarE.forEach(System.out::println);
        }
        System.out.println("Buscar por modelo named native");
        Optional<Bicicleta> buscarPorModeloNative = this.bicicletaService.buscarPorModeloNative("Plegable");

        buscarPorModeloNative.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No se encontro"));

        System.out.println("Listar bicicletas con tarifa >= 8.00 named native");
        List<Bicicleta> buscarMayorTarifaNative = this.bicicletaService.buscarMayorTarifaNative(8.00);

        if (buscarMayorTarifaNative.isEmpty()) {
            System.out.println("No se encontraron bicicletas");
        } else {
            buscarMayorTarifaNative.forEach(System.out::println);
        }

        System.out.println("Buscar por codigo Criteria");
        Optional<Bicicleta> buscarPorCodigoCriteria = this.bicicletaService.buscarPorCodigoCriteria("B003");

        buscarPorCodigoCriteria.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No se encontro"));

        System.out.println("Listar bicicletas por filtro Criteria");
        List<Bicicleta> buscarFiltro = this.bicicletaService.buscarFiltro(6.00, 8.00);

        if (buscarFiltro.isEmpty()) {
            System.out.println("No se encontraron bicicletas");
        } else {
            buscarFiltro.forEach(System.out::println);
        }

        System.out.println("=== AUDITORIA ===");

        // Named Native A
        this.bicicletaService.buscarPorModeloNative("Plegable")
                .ifPresent(b -> System.out.println(b));

        // Named Native B
        this.bicicletaService.buscarMayorTarifaNative(5.00)
                .forEach(b -> System.out.println(b));

        // Criteria A
        this.bicicletaService.buscarFiltro(5.00, 8.00)
                .forEach(b -> System.out.println(b));

        // Criteria B
        this.bicicletaService.ListarEmpiezaE("E")
                .forEach(b -> System.out.println(b));

        // REGISTRAR B001
        Bicicleta bicicleta1 = new Bicicleta();
        bicicleta1.setCodigo("B001");
        bicicleta1.setModelo("Montañera");
        bicicleta1.setTarifa(8.00);

        this.bicicletaService.guardar(bicicleta1);

        // EXTENSION CONSOLA
        this.bicicletaService.notificar(
                bicicleta1, "REGISTRO", this.reporteConsola);

        // REGISTRAR B002
        Bicicleta bicicleta2 = new Bicicleta();
        bicicleta2.setCodigo("B002");
        bicicleta2.setModelo("Electrica");
        bicicleta2.setTarifa(10.00);

        this.bicicletaService.guardar(bicicleta2);

        // EXTENSION TXT
        this.bicicletaService.notificar(
                bicicleta2, "ACTUALIZACION", this.reporteTXT);

        return 0;
    }
}
