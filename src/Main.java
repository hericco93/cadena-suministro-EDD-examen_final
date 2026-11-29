import graph.Edge;
import model.ElementoLogistico;
import model.UbicacionRed;
import service.SistemaLogistico;
import tree.TreeNode;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaLogistico sistema = new SistemaLogistico();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    System.out.print("ID del elemento padre (ej. REG-CAR, CD-CTG): ");
                    String idPadre = sc.nextLine().trim();
                    System.out.print("Nuevo ID (ej. UNI-CTG3 o CD-SMR): ");
                    String id = sc.nextLine().trim();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Tipo (REGION / CENTRO / UNIDAD): ");
                    String tipo = sc.nextLine().trim().toUpperCase();
                    System.out.print("Descripción: ");
                    String desc = sc.nextLine().trim();
                    String ciudad = "";
                    if (tipo.equals("CENTRO")) {
                        System.out.print("Ciudad del centro (para integrarlo en el grafo): ");
                        ciudad = sc.nextLine().trim();
                    }
                    boolean ok = sistema.registrarElementoIntegrado(idPadre, new ElementoLogistico(id, nombre, tipo, desc), ciudad);
                    System.out.println(ok ? "Elemento registrado correctamente." : "Error: Padre no encontrado o ID duplicado.");
                }
                case 2 -> {
                    System.out.println("\n--- ESTRUCTURA JERÁRQUICA DE LA OPERACIÓN ---");
                    sistema.getArbol().mostrarArbol();
                }
                case 3 -> {
                    System.out.print("ID del elemento a consultar: ");
                    String id = sc.nextLine().trim();
                    TreeNode<ElementoLogistico> nodo = sistema.getArbol().buscar(id);
                    if (nodo == null) {
                        System.out.println("No se encontró el elemento " + id);
                    } else {
                        System.out.println("Encontrado: " + nodo.getData() + " | " + nodo.getData().getDescripcion());
                        ElementoLogistico padre = sistema.getArbol().consultarPadre(id);
                        System.out.println("Padre directo: " + (padre != null ? padre : "Ninguno (Es la raíz)"));
                        List<ElementoLogistico> hijos = sistema.getArbol().consultarHijos(id);
                        System.out.println("Hijos directos (" + hijos.size() + "):");
                        hijos.forEach(h -> System.out.println("  - " + h));
                    }
                }
                case 4 -> {
                    System.out.print("ID del elemento a modificar: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Nuevo nombre: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Nueva descripción: ");
                    String desc = sc.nextLine().trim();
                    boolean ok = sistema.getArbol().modificar(id, nombre, desc);
                    System.out.println(ok ? "Información actualizada." : "Elemento no encontrado.");
                }
                case 5 -> {
                    System.out.print("ID del elemento a eliminar: ");
                    String id = sc.nextLine().trim();
                    System.out.println(sistema.getArbol().eliminar(id));
                }
                case 6 -> {
                    System.out.println("\n--- RECORRIDO EN PROFUNDIDAD (PREORDEN) ---");
                    sistema.getArbol().recorridoProfundidad().forEach(e -> System.out.println(" -> " + e));
                    System.out.println("\n--- RECORRIDO POR NIVELES ---");
                    sistema.getArbol().recorridoPorNiveles().forEach(e -> System.out.println(" -> " + e));
                }
                case 7 -> {
                    System.out.print("ID del elemento para consultar su nivel: ");
                    String id = sc.nextLine().trim();
                    int nivel = sistema.getArbol().consultarNivel(id);
                    System.out.println(nivel >= 0 ? "Nivel del elemento: " + nivel : "Elemento no encontrado.");
                    System.out.println("Altura total del árbol: " + sistema.getArbol().calcularAltura());
                }
                case 8 -> {
                    System.out.print("ID de la ubicación (ej. PROV-04, DEST-CUC): ");
                    String id = sc.nextLine().trim();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Tipo (PROVEEDOR / CENTRO / DESTINO): ");
                    String tipo = sc.nextLine().trim().toUpperCase();
                    System.out.print("Ciudad: ");
                    String ciudad = sc.nextLine().trim();
                    boolean ok = sistema.getGrafo().agregarVertice(new UbicacionRed(id, nombre, tipo, ciudad));
                    System.out.println(ok ? "Ubicación agregada a la red." : "Error: Ya existe una ubicación con ese ID.");
                }
                case 9 -> {
                    System.out.print("ID ubicación origen: ");
                    String origen = sc.nextLine().trim();
                    System.out.print("ID ubicación destino: ");
                    String destino = sc.nextLine().trim();
                    System.out.print("Distancia en km: ");
                    double km = Double.parseDouble(sc.nextLine().trim());
                    boolean ok = sistema.getGrafo().agregarConexion(origen, destino, km);
                    System.out.println(ok ? "Ruta creada correctamente." : "Error: Verifique los IDs o si la ruta ya existe.");
                }
                case 10 -> {
                    System.out.print("¿Eliminar (1) Ruta o (2) Ubicación completa?: ");
                    String tipoElim = sc.nextLine().trim();
                    if (tipoElim.equals("1")) {
                        System.out.print("ID origen: ");
                        String o = sc.nextLine().trim();
                        System.out.print("ID destino: ");
                        String d = sc.nextLine().trim();
                        System.out.println(sistema.getGrafo().eliminarConexion(o, d) ? "Ruta eliminada." : "Ruta no encontrada.");
                    } else if (tipoElim.equals("2")) {
                        System.out.print("ID de la ubicación a eliminar: ");
                        String id = sc.nextLine().trim();
                        System.out.println(sistema.getGrafo().eliminarVertice(id) ? "Ubicación y sus rutas eliminadas." : "Ubicación no encontrada.");
                    }
                }
                case 11 -> {
                    System.out.print("ID de la ubicación a consultar (ej. CD-BOG): ");
                    String id = sc.nextLine().trim();
                    UbicacionRed u = sistema.getGrafo().obtenerVertice(id);
                    if (u == null) {
                        System.out.println("Ubicación no encontrada.");
                    } else {
                        System.out.println("Ubicación: " + u);
                        System.out.println("Grado de entrada (rutas que llegan): " + sistema.getGrafo().gradoEntrada(id));
                        System.out.println("Grado de salida (rutas que salen): " + sistema.getGrafo().gradoSalida(id));
                        List<Edge> rutas = sistema.getGrafo().consultarConexiones(id);
                        System.out.println("Rutas salientes:");
                        if (rutas.isEmpty()) System.out.println("  (Sin rutas salientes)");
                        rutas.forEach(r -> System.out.println("  " + r));

                        System.out.print("¿Desea verificar conexión directa hacia otro ID? (ingrese ID o Enter para omitir): ");
                        String dest = sc.nextLine().trim();
                        if (!dest.isEmpty()) {
                            boolean existe = sistema.getGrafo().existeConexionDirecta(id, dest);
                            System.out.println("¿Existe ruta directa de " + id + " a " + dest + "?: " + (existe ? "SÍ" : "NO"));
                        }
                    }
                }
                case 12 -> {
                    System.out.print("ID ubicación de inicio para BFS (ej. PROV-01): ");
                    String inicio = sc.nextLine().trim();
                    List<UbicacionRed> bfs = sistema.getGrafo().recorridoBFS(inicio);
                    System.out.println("\n--- RECORRIDO BFS DESDE " + inicio.toUpperCase() + " ---");
                    bfs.forEach(u -> System.out.println(" -> " + u));
                }
                case 13 -> {
                    System.out.print("ID ubicación de inicio para DFS (ej. PROV-01): ");
                    String inicio = sc.nextLine().trim();
                    List<UbicacionRed> dfs = sistema.getGrafo().recorridoDFS(inicio);
                    System.out.println("\n--- RECORRIDO DFS DESDE " + inicio.toUpperCase() + " ---");
                    dfs.forEach(u -> System.out.println(" -> " + u));
                }
                case 14 -> {
                    System.out.print("ID origen: ");
                    String o = sc.nextLine().trim();
                    System.out.print("ID destino: ");
                    String d = sc.nextLine().trim();
                    List<UbicacionRed> camino = sistema.getGrafo().buscarCamino(o, d);
                    if (camino.isEmpty()) {
                        System.out.println("No existe camino entre " + o + " y " + d);
                    } else {
                        System.out.println("Camino con menos escalas (" + (camino.size() - 1) + " saltos):");
                        camino.forEach(u -> System.out.println(" -> " + u));
                    }
                }
                case 15 -> {
                    System.out.print("ID origen para ruta óptima (ej. CD-CTG): ");
                    String o = sc.nextLine().trim();
                    System.out.print("ID destino (ej. CD-BOG o DEST-PEI): ");
                    String d = sc.nextLine().trim();
                    System.out.println("\n" + sistema.getGrafo().rutaMasCortaDijkstra(o, d));
                }
                case 16 -> sistema.mostrarResumenSistema();
                case 0 -> System.out.println("Cerrando sistema logístico...");
                default -> System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n==================================================");
        System.out.println("   SISTEMA DE CADENA DE SUMINISTRO (ÁRBOL/GRAFO)  ");
        System.out.println("==================================================");
        System.out.println(" [ÁRBOL - JERARQUÍA LOGÍSTICA]");
        System.out.println("  1. Registrar elemento logístico (Región/Centro/Unidad)");
        System.out.println("  2. Visualizar estructura jerárquica completa");
        System.out.println("  3. Buscar elemento y consultar padre/hijos");
        System.out.println("  4. Modificar información de un elemento");
        System.out.println("  5. Eliminar elemento logístico");
        System.out.println("  6. Ejecutar recorridos del árbol (Profundidad y Niveles)");
        System.out.println("  7. Consultar nivel de un elemento y altura del árbol");
        System.out.println(" [GRAFO - RED DE TRANSPORTE]");
        System.out.println("  8. Registrar ubicación en la red (Proveedor/Centro/Destino)");
        System.out.println("  9. Crear ruta de transporte (conexión con distancia km)");
        System.out.println(" 10. Eliminar ruta o ubicación de la red");
        System.out.println(" 11. Consultar rutas salientes, conexión directa y grados");
        System.out.println(" 12. Ejecutar recorrido BFS (por cercanía de escalas)");
        System.out.println(" 13. Ejecutar recorrido DFS (por corredores profundos)");
        System.out.println(" 14. Buscar camino con menor cantidad de escalas");
        System.out.println(" 15. Calcular ruta de menor distancia (Dijkstra)");
        System.out.println(" [GENERAL]");
        System.out.println(" 16. Mostrar resumen del sistema integrado");
        System.out.println("  0. Salir");
        System.out.println("==================================================");
    }
}