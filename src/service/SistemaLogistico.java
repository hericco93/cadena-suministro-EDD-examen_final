package service;

import graph.GrafoLogistico;
import model.ElementoLogistico;
import model.UbicacionRed;
import tree.ArbolLogistico;

public class SistemaLogistico {
    private ArbolLogistico arbol;
    private GrafoLogistico grafo;

    public SistemaLogistico() {
        ElementoLogistico raiz = new ElementoLogistico(
                "RED-01", "Red Logística Nacional", "RED", "Operación principal de cadena de suministro"
        );
        this.arbol = new ArbolLogistico(raiz);
        this.grafo = new GrafoLogistico();
        cargarDatosIniciales();
    }

    public ArbolLogistico getArbol() {
        return arbol;
    }

    public GrafoLogistico getGrafo() {
        return grafo;
    }

    // Integración: al registrar un Centro en el árbol, también se agrega como vértice en el grafo
    public boolean registrarElementoIntegrado(String idPadre, ElementoLogistico elemento, String ciudad) {
        boolean insertadoEnArbol = arbol.insertar(idPadre, elemento);
        if (insertadoEnArbol && elemento.getTipo().equalsIgnoreCase("CENTRO")) {
            UbicacionRed centroEnRed = new UbicacionRed(
                    elemento.getId(), elemento.getNombre(), "CENTRO", ciudad
            );
            grafo.agregarVertice(centroEnRed);
        }
        return insertadoEnArbol;
    }

    private void cargarDatosIniciales() {
        // --- 1. ÁRBOL JERÁRQUICO (17 nodos en 4 niveles) ---
        // Nivel 1: Regiones
        arbol.insertar("RED-01", new ElementoLogistico("REG-CAR", "Región Caribe", "REGION", "Zona norte costera"));
        arbol.insertar("RED-01", new ElementoLogistico("REG-AND", "Región Andina", "REGION", "Zona centro y montaña"));
        arbol.insertar("RED-01", new ElementoLogistico("REG-PAC", "Región Pacífica", "REGION", "Zona suroccidente"));

        // Nivel 2: Centros de Distribución (integrados también en el grafo)
        registrarElementoIntegrado("REG-CAR", new ElementoLogistico("CD-CTG", "CD Cartagena", "CENTRO", "Hub portuario Caribe"), "Cartagena");
        registrarElementoIntegrado("REG-CAR", new ElementoLogistico("CD-BAQ", "CD Barranquilla", "CENTRO", "Hub industrial Atlántico"), "Barranquilla");
        registrarElementoIntegrado("REG-AND", new ElementoLogistico("CD-BOG", "CD Bogotá", "CENTRO", "Hub central nacional"), "Bogotá");
        registrarElementoIntegrado("REG-AND", new ElementoLogistico("CD-MDE", "CD Medellín", "CENTRO", "Hub manufactura Antioquia"), "Medellín");
        registrarElementoIntegrado("REG-PAC", new ElementoLogistico("CD-CLO", "CD Cali", "CENTRO", "Hub logístico Valle"), "Cali");

        // Nivel 3: Unidades Logísticas
        arbol.insertar("CD-CTG", new ElementoLogistico("UNI-CTG1", "Bodega Refrigerada CTG", "UNIDAD", "Almacenamiento en frío"));
        arbol.insertar("CD-CTG", new ElementoLogistico("UNI-CTG2", "Zona Despacho Portuario", "UNIDAD", "Salida de contenedores"));
        arbol.insertar("CD-BAQ", new ElementoLogistico("UNI-BAQ1", "Bodega Carga Seca BAQ", "UNIDAD", "Productos no perecederos"));
        arbol.insertar("CD-BOG", new ElementoLogistico("UNI-BOG1", "Almacén Central BOG", "UNIDAD", "Inventario de alta rotación"));
        arbol.insertar("CD-BOG", new ElementoLogistico("UNI-BOG2", "Zona Cross-Docking BOG", "UNIDAD", "Transferencia rápida"));
        arbol.insertar("CD-MDE", new ElementoLogistico("UNI-MDE1", "Bodega Textil MDE", "UNIDAD", "Insumos y confección"));
        arbol.insertar("CD-MDE", new ElementoLogistico("UNI-MDE2", "Zona Empaque MDE", "UNIDAD", "Embalaje y etiquetado"));
        arbol.insertar("CD-CLO", new ElementoLogistico("UNI-CLO1", "Bodega Carga Pesada CLO", "UNIDAD", "Maquinaria y granel"));

        // --- 2. GRAFO DE RED DE TRANSPORTE (12 vértices y 19 rutas dirigidas) ---
        // Proveedores (3)
        grafo.agregarVertice(new UbicacionRed("PROV-01", "Proveedor Puerto Cartagena", "PROVEEDOR", "Cartagena"));
        grafo.agregarVertice(new UbicacionRed("PROV-02", "Proveedor Industrial Antioquia", "PROVEEDOR", "Medellín"));
        grafo.agregarVertice(new UbicacionRed("PROV-03", "Proveedor Agro Valle", "PROVEEDOR", "Cali"));

        // Destinos finales (4) - Los 5 Centros ya se agregaron automáticamente arriba
        grafo.agregarVertice(new UbicacionRed("DEST-SMR", "Mercado Santa Marta", "DESTINO", "Santa Marta"));
        grafo.agregarVertice(new UbicacionRed("DEST-BGA", "Mercado Bucaramanga", "DESTINO", "Bucaramanga"));
        grafo.agregarVertice(new UbicacionRed("DEST-PEI", "Mercado Pereira", "DESTINO", "Pereira"));
        grafo.agregarVertice(new UbicacionRed("DEST-PSO", "Mercado Pasto", "DESTINO", "Pasto"));

        // Conexiones dirigidas con distancia en km (19 aristas)
        grafo.agregarConexion("PROV-01", "CD-CTG", 15);
        grafo.agregarConexion("PROV-01", "CD-BAQ", 125);
        grafo.agregarConexion("PROV-02", "CD-MDE", 20);
        grafo.agregarConexion("PROV-02", "CD-BOG", 415);
        grafo.agregarConexion("PROV-03", "CD-CLO", 25);
        grafo.agregarConexion("PROV-03", "CD-MDE", 420);

        grafo.agregarConexion("CD-CTG", "CD-BAQ", 120);
        grafo.agregarConexion("CD-CTG", "CD-MDE", 640);
        grafo.agregarConexion("CD-BAQ", "DEST-SMR", 105);
        grafo.agregarConexion("CD-BAQ", "DEST-BGA", 580);
        grafo.agregarConexion("CD-BAQ", "CD-BOG", 990);

        grafo.agregarConexion("CD-MDE", "CD-BOG", 415);
        grafo.agregarConexion("CD-MDE", "DEST-PEI", 215);
        grafo.agregarConexion("CD-MDE", "CD-CLO", 420);

        grafo.agregarConexion("CD-BOG", "DEST-BGA", 400);
        grafo.agregarConexion("CD-BOG", "DEST-PEI", 320);
        grafo.agregarConexion("CD-BOG", "CD-CLO", 460);

        grafo.agregarConexion("CD-CLO", "DEST-PEI", 210);
        grafo.agregarConexion("CD-CLO", "DEST-PSO", 385);
    }

    public void mostrarResumenSistema() {
        System.out.println("\n=== RESUMEN DEL SISTEMA DE CADENA DE SUMINISTRO ===");
        System.out.println("-> Árbol Jerárquico: " + arbol.recorridoPorNiveles().size() +
                " elementos | Altura actual: " + arbol.calcularAltura());
        System.out.println("-> Grafo de Transporte: " + grafo.obtenerTodosLosVertices().size() +
                " ubicaciones (vértices) | " + grafo.contarAristas() + " rutas (aristas)");
        System.out.println("-> Integración: Los Centros de Distribución (CD-*) operan simultáneamente en ambas estructuras.");
    }
}