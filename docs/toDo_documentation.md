# ToDo Project - Documentación y solución (Opción A: In‑memory)

Este documento contiene la explicación del diseño, pasos para continuar, y el código completo de ejemplo (solución) para que puedas compararlo con tu implementación.

## Resumen
- Enfoque: almacenamiento en memoria (útil para practicar). 
- Estructura principal añadida: `TareaService` (servicio en memoria), `ToDoController` (endpoints CRUD).

## Archivos claves añadidos/actualizados

- `src/main/java/com/bersamc/toDo/service/TareaService.java` — servicio en memoria con métodos: `listar()`, `obtener(id)`, `crear(t)`, `actualizar(id,t)`, `eliminar(id)`.
- `src/main/java/com/bersamc/toDo/controller/ToDoController.java` — implementa endpoints REST: GET list, GET by id, POST, PUT, DELETE.

## Código (solución completa)

### Tarea.java (tu modelo, ya existente)

```
package com.bersamc.toDo.models;

public class Tarea {

    public Tarea(){ }

    public Tarea(long id, String nombre, boolean completada) {
        this.id = id;
        this.nombre = nombre;
        this.completada = completada;
    }

    private long id;
    private String nombre;
    private boolean completada;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

}
```

### TareaService.java (en memoria)

```
package com.bersamc.toDo.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.bersamc.toDo.models.Tarea;

@Service
public class TareaService {

    private final List<Tarea> tareas = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Tarea> listar() { return tareas; }

    public Optional<Tarea> obtener(long id) { return tareas.stream().filter(t -> t.getId() == id).findFirst(); }

    public Tarea crear(Tarea t) { long id = nextId.getAndIncrement(); t.setId(id); tareas.add(t); return t; }

    public Optional<Tarea> actualizar(long id, Tarea nuevo) {
        Optional<Tarea> opt = obtener(id);
        opt.ifPresent(orig -> { orig.setNombre(nuevo.getNombre()); orig.setCompletada(nuevo.isCompletada()); });
        return opt;
    }

    public boolean eliminar(long id) { return tareas.removeIf(t -> t.getId() == id); }

}
```

### ToDoController.java (REST)

```
package com.bersamc.toDo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bersamc.toDo.models.Tarea;
import com.bersamc.toDo.service.TareaService;

@RestController
@RequestMapping("/api")
public class ToDoController {

    private final TareaService tareaService;

    public ToDoController(TareaService tareaService) { this.tareaService = tareaService; }

    @GetMapping("/tareas")
    public List<Tarea> getListaTareas() { return tareaService.listar(); }

    @GetMapping("/tareas/{id}")
    public ResponseEntity<Tarea> getTarea(@PathVariable long id) {
        return tareaService.obtener(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/tareas")
    public ResponseEntity<Tarea> crearTarea(@RequestBody Tarea tarea) {
        Tarea creada = tareaService.crear(tarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/tareas/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable long id, @RequestBody Tarea tarea) {
        return tareaService.actualizar(id, tarea).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/tareas/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable long id) {
        boolean removed = tareaService.eliminar(id);
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

}
```

## Cómo generar un PDF bonito desde este Markdown

Opciones:

- Con `pandoc` (si lo tienes instalado):

```bash
pandoc docs/toDo_documentation.md -o docs/toDo_documentation.pdf --from=markdown --pdf-engine=xelatex \
  --variable geometry:margin=1in --metadata title="ToDo Documentation"
```

- Con Google Chrome/Chromium (abrir `docs/toDo_documentation.md` en VSCode, imprimir a PDF o usar `markdown` preview and print`).

Si quieres, puedo intentar convertir el Markdown a PDF aquí; si no está disponible `pandoc` te doy el PDF listo para descargar.

## Pruebas rápidas

- Ejecuta `./mvnw spring-boot:run` y usa los `curl` del documento anterior para crear/leer/actualizar/borrar.

## Notas finales
- Esta solución es intencionalmente simple para fines didácticos. Si más adelante quieres persistencia, te guío para migrar a JPA/H2.
