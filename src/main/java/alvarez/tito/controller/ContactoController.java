package alvarez.tito.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import alvarez.tito.model.Contacto;
import alvarez.tito.service.ContactoService;

@RestController
@RequestMapping("/api/contactos")
// Permite que Angular (puerto 4200) se comunique con Spring Boot (8080)
@CrossOrigin(origins = "http://localhost:4200") 
public class ContactoController {

    @Autowired
    private ContactoService service;

    // LISTAR: Retorna la lista completa
    @GetMapping
    public ResponseEntity<List<Contacto>> listar() {
        List<Contacto> lista = service.listarTodos();
        return ResponseEntity.ok(lista);
    }

    // CREAR: Retorna el objeto creado con su ID generado
    @PostMapping
    public ResponseEntity<Contacto> crear(@RequestBody Contacto contacto) {
        Contacto nuevo = service.guardar(contacto);
        return ResponseEntity.ok(nuevo);
    }

    // OBTENER POR ID: Útil para validaciones
    @GetMapping("/{id}")
    public ResponseEntity<Contacto> obtener(@PathVariable Long id) {
        Contacto contacto = service.buscarPorId(id);
        return (contacto != null) ? ResponseEntity.ok(contacto) : ResponseEntity.notFound().build();
    }

    // ACTUALIZAR: El método PUT que faltaba para la edición
    @PutMapping("/{id}")
    public ResponseEntity<Contacto> actualizar(@PathVariable Long id, @RequestBody Contacto detalles) {
        Contacto contactoExistente = service.buscarPorId(id);
        
        if (contactoExistente != null) {
            // Actualizamos los campos con los datos que vienen de Angular
            contactoExistente.setNombre(detalles.getNombre());
            contactoExistente.setEmail(detalles.getEmail());
            contactoExistente.setAsunto(detalles.getAsunto());
            contactoExistente.setMensaje(detalles.getMensaje());
            
            Contacto actualizado = service.guardar(contactoExistente);
            return ResponseEntity.ok(actualizado);
        }
        
        return ResponseEntity.notFound().build();
    }

    // ELIMINAR: Retorna un 200 OK explícito para que Angular refresque la tabla
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}