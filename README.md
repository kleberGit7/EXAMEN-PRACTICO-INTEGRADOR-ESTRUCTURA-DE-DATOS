# SIGAC-UTA — Sistema Inteligente de Gestión Académica y Conectividad

**Institución:** Universidad Técnica de Ambato (UTA) — Facultad de Ingeniería en Sistemas, Electrónica e Industrial (FISEI)  
**Carrera / Nivel:** Ingeniería en Software — Tercer Nivel  
**Asignatura:** Estructura de Datos  
**Modalidad:** Individual  
**Autor:** Kleber Moyota  
**Lenguaje:** Java (implementación manual sin colecciones avanzadas ni librerías externas de grafos)

---

## 1. Descripción del Sistema
Prototipo modular integrado desarrollado en Java puro que aplica estructuras de datos implementadas manualmente para gestionar estudiantes, jerarquías académicas, solicitudes de laboratorio, historial reversible de operaciones, conectividad de equipos y recomendaciones de contactos académicos:

* **M1 (Vector y Lista Enlazada):** CRUD de estudiantes, rechazo de duplicados y comparación de búsqueda secuencial vs. ABB.
* **M2 (Cola FIFO y Pila LIFO):** Atención de solicitudes de laboratorio en orden de llegada y deshacer de operaciones reversibles.
* **M3 (Árbol General y ABB):** Jerarquía `Universidad → Facultad → Carrera → Estudiantes` e índice ordenado por matrícula con recorridos preorden, inorden y posorden.
* **M4 (Grafo Dinámico):** Red de laboratorios con aristas dirigidas y ponderadas, recorridos BFS y DFS, eliminación de conexiones y detección de equipos no alcanzables.
* **M5 (Grafo Social):** Registro de amistades y recomendación de contactos de segundo grado ordenados por amigos en común (excluyendo al usuario y amigos directos).
* **M6 (Integración y Pruebas):** Menú interactivo en consola y suite automatizada de pruebas normales, extremas y erróneas.

---

## 2. Estructura del Proyecto

```text
EXAMEN-PRACTICO-INTEGRADOR-ESTRUCTURA-DE-DATOS/
├── SIGAC-UTA/
│   ├── docs/
│   │   ├── contribuciones.md
│   │   └── matriz-pruebas.md
│   ├── out/
│   └── src/
│       ├── app/
│       │   └── Main.java
│       ├── estructuras/
│       │   ├── ArbolBinarioBusqueda.java
│       │   ├── ArbolGeneralAcademico.java
│       │   ├── ColaSolicitudes.java
│       │   ├── GrafoLaboratorio.java
│       │   ├── GrafoSocial.java
│       │   ├── ListaEnlazadaEstudiantes.java
│       │   ├── PilaHistorial.java
│       │   └── VectorEstudiantes.java
│       ├── modelo/
│       │   ├── Estudiante.java
│       │   ├── OperacionHistorial.java
│       │   └── Solicitud.java
│       ├── pruebas/
│       │   └── PruebasSigac.java
│       └── servicios/
│           └── SigacService.java
└── README.md