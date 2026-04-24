package alvarez.tito.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import alvarez.tito.model.Contacto; // Importante
import alvarez.tito.repository.ContactoRepository;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository repository;

    @Transactional(readOnly = true)
    public List<Contacto> listarTodos() {
        return repository.findAll();
    }

    @Transactional
    public Contacto guardar(Contacto contacto) {
        // saveAndFlush obliga a Spring a escribir en SQL Server inmediatamente
        return repository.saveAndFlush(contacto); 
    }

    @Transactional(readOnly = true)
    public Contacto buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
        repository.flush(); // Asegura que el borrado se aplique antes de responder
    }
}