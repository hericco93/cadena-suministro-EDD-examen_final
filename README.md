# cadena-suministro-EDD-examen_final

# Sistema Integrado de Cadena de Suministro (Árbol General + Grafo Dirigido Ponderado)

**Universidad de Cartagena** – Programa de Ingeniería de Software  
**Asignatura:** Estructuras de Datos – Unidad IV (Examen Final)  
**Tutor:** John Carlos Arrieta Arrieta  
**Estudiante:** Hector Luis Rodriguez Rico 
**Caso Asignado:** #21 – Cadena de Suministro

---

## Descripción del Proyecto
Aplicación de consola desarrollada en Java que integra dos estructuras de datos implementadas desde cero dentro de un mismo sistema logístico:

1. **Árbol General (`tree`):** Modela la jerarquía administrativa y operativa de la empresa en 4 niveles (`Red Nacional → Regiones → Centros de Distribución → Unidades Logísticas`), con **17 nodos precargados**.
2. **Grafo Dirigido Ponderado (`graph`):** Modela la red de transporte entre proveedores, centros de distribución y destinos finales mediante listas de adyacencia con distancias en kilómetros, con **12 vértices y 19 rutas precargadas**.
3. **Integración (`service`):** Los Centros de Distribución (`CD-*`) registrados en el árbol se integran automáticamente como vértices activos dentro del grafo compartiendo el mismo identificador.

---

## Estructura del Proyecto
```text
src/
├── model/
│   ├── ElementoLogistico.java   # Entidad para nodos del árbol
│   └── UbicacionRed.java        # Entidad para vértices del grafo
├── tree/
│   ├── TreeNode.java            # Nodo genérico n-ario con referencia padre-hijos
│   └── ArbolLogistico.java      # Inserción, búsqueda, modificación, eliminación, nivel, altura y recorridos
├── graph/
│   ├── Edge.java                # Arista dirigida con distancia en km
│   └── GrafoLogistico.java      # Lista de adyacencia, grados, BFS, DFS, camino mínimo y Dijkstra
├── service/
│   └── SistemaLogistico.java    # Integración árbol-grafo y carga de datos de prueba
└── Main.java                    # Menú interactivo de consola