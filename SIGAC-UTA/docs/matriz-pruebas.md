# Matriz de Pruebas — SIGAC-UTA

**Autor:** Kleber Moyota  
**Fecha:** 26/11/2026

| ID | Módulo | Tipo | Caso de Prueba | Entrada | Resultado Esperado | Resultado Obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| P01 | M3 (ABB) | Normal | Recorrido inorden inicial | Matrículas: `50, 30, 70, 20, 40, 60, 80` | `20, 30, 40, 50, 60, 70, 80` | `20, 30, 40, 50, 60, 70, 80` | Aprobada |
| P02 | M1 / M3 | Normal | Comparación búsqueda Vector vs ABB | Buscar matrícula `80` | ABB realiza menos comparaciones que Vector | Vector: 7 comp. / ABB: 3 comp. | Aprobada |
| P03 | M3 (ABB) | Normal | Eliminar nodo con dos hijos (sucesor inorden) | Eliminar matrícula `30` | `20, 40, 50, 60, 70, 80` (propiedad ABB intacta) | `20, 40, 50, 60, 70, 80` | Aprobada |
| P04 | M2 (Cola) | Normal | Procesar 3 solicitudes FIFO | Encolar `S1, S2, S3` y desencolar 3 veces | Atiende en orden estricto `S1`, `S2`, `S3` | `S1`, `S2`, `S3` | Aprobada |
| P05 | M2 (Pila) | Normal | Recuperar 2 operaciones LIFO | Deshacer últimas 2 operaciones | Revierte eliminación de `30` e inserción de `80` | Operaciones revertidas correctamente | Aprobada |
| P06 | M4 (Grafo) | Normal | BFS desde `PC1` y nodos no alcanzables | Grafo de 6 equipos (`PC4` aislado) | BFS: `PC1 -> SW1 -> PC3 -> SRV1 -> PC2`; No alcanzable: `PC4` | Coincide exacto | Aprobada |
| P07 | M5 (Social) | Normal | Recomendaciones de 2.º grado para `Ana` | Red: Ana-Beto, Ana-Carla, Beto-Diego, Carla-Diego, Carla-Elena | `Diego (2 en común), Elena (1 en común)` | `Diego (2 en común), Elena (1 en común)` | Aprobada |
| P08 | M4 (Grafo) | Normal | Eliminar arista y recalcular conectividad | Eliminar `SW1 -> SRV1` y ejecutar BFS desde `PC1` | BFS: `PC1 -> SW1 -> PC3`; No alcanzables: `SRV1, PC2, PC4` | Coincide exacto | Aprobada |
| P09 | M1 / M3 | Errónea | Inserción de matrícula duplicada | Registrar matrícula `50` repetida | Retorna `false` sin duplicar | `false` | Aprobada |
| P10 | M1 / M3 | Errónea | Eliminar matrícula inexistente | Eliminar matrícula `999` | Retorna `false` sin fallo | `false` | Aprobada |
| P11 | M2 (Cola) | Extrema | Desencolar sobre cola vacía | Llamar `desencolar()` sin elementos | Retorna `null` sin excepción | `null` | Aprobada |
| P12 | M4 (Grafo) | Errónea | BFS desde equipo inexistente | `bfs("PC99")` | Mensaje `"Equipo no encontrado."` | `"Equipo no encontrado."` | Aprobada |
| P13 | M5 (Social) | Errónea | Recomendar para usuario inexistente | `recomendarContactos("Zoe")` | Mensaje `"Usuario no encontrado."` | `"Usuario no encontrado."` | Aprobada |