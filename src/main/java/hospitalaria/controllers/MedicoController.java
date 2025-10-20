package hospitalaria.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import hospitalaria.entities.Medico;
import hospitalaria.entities.Especialidad;
import hospitalaria.services.MedicoServiceImpl;
import hospitalaria.services.EspecialidadServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoServiceImpl medicoService;
    
    @Autowired
    private EspecialidadServiceImpl especialidadService;

    @GetMapping
    public String listar(Model model) {
        List<Medico> medicos = medicoService.findAllWithEspecialidades();
        List<Especialidad> todasEspecialidades = especialidadService.findAll();
        
        // Crear un mapa para buscar especialidades por ID rápidamente
        Map<String, Especialidad> especialidadPorId = new HashMap<>();
        for (Especialidad esp : todasEspecialidades) {
            especialidadPorId.put(esp.getId(), esp);
        }
        
        model.addAttribute("medicos", medicos);
        model.addAttribute("especialidades", todasEspecialidades);
        model.addAttribute("especialidadPorId", especialidadPorId);
        return "medico/listar";
    }

    @GetMapping("/crear")
    public String crear(Model model) {
        model.addAttribute("medico", new Medico());
        model.addAttribute("especialidades", especialidadService.findAll());
        return "medico/crear";
    }

    @PostMapping
    public String guardar(@ModelAttribute Medico medico, @RequestParam(required = false) List<String> especialidadIds) {
        medicoService.guardarConEspecialidades(medico, especialidadIds);
        return "redirect:/medicos";
    }

    @GetMapping("/actualizar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Medico medico = medicoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        model.addAttribute("medico", medico);
        model.addAttribute("especialidades", especialidadService.findAll());
        model.addAttribute("especialidadesSeleccionadas", medico.getEspecialidadIds());
        return "medico/editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Medico medico, @RequestParam(required = false) List<String> especialidadIds) {
        medicoService.actualizarConEspecialidades(medico, especialidadIds);
        return "redirect:/medicos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        medicoService.delete(id);
        return "redirect:/medicos";
    }
}