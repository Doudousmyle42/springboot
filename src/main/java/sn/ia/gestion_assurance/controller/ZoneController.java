package sn.ia.gestion_assurance.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import sn.ia.gestion_assurance.entity.Zone;
import sn.ia.gestion_assurance.repository.ZoneRepository;

import java.util.List;

@Controller
@RequestMapping("/zone")
public class ZoneController {

    private final ZoneRepository zoneRepository;

    public ZoneController(ZoneRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    // Liste de toutes les zones
    @GetMapping
    public String getAllZones(Model model) {
        List<Zone> zones = zoneRepository.findAll();
        model.addAttribute("zones", zones);
        model.addAttribute("totalItems", zones.size());
        return "zone/index";
    }
}
