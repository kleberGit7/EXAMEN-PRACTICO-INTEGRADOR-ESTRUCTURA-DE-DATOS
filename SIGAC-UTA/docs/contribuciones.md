# Registro de Contribuciones — SIGAC-UTA

**Modalidad:** Individual  
**Autor:** Kleber Moyota

## Detalle de Implementación
* **Modelos (`src/modelo/`):** Diseño e implementación de `Estudiante`, `Solicitud` y `OperacionHistorial` con validaciones de integridad.
* **M1 (`VectorEstudiantes`, `ListaEnlazadaEstudiantes`):** CRUD manual de estudiantes, redimensionamiento dinámico, rechazo de duplicados y contador de comparaciones.
* **M2 (`ColaSolicitudes`, `PilaHistorial`):** Implementación manual con nodos enlazados para atención FIFO y deshacer LIFO.
* **M3 (`ArbolGeneralAcademico`, `ArbolBinarioBusqueda`):** Jerarquía académica general y ABB con recorridos preorden, inorden, posorden y eliminación por sucesor inorden.
* **M4 (`GrafoLaboratorio`):** Grafo dirigido y ponderado con listas de adyacencia, recorridos BFS/DFS, eliminación de aristas y detección de nodos no alcanzables.
* **M5 (`GrafoSocial`):** Grafo no dirigido y algoritmo de recomendación de contactos de segundo grado ordenados por amigos en común.
* **M6 (`SigacService`, `PruebasSigac`, `Main`, `docs/`):** Integración de menú, caso integrador obligatorio, pruebas extremas/erróneas y documentación técnica.