package sn.ia.gestion_assurance.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import sn.ia.gestion_assurance.entity.Assurance;
import sn.ia.gestion_assurance.repository.AssuranceRepository;
import sn.ia.gestion_assurance.repository.TypeRepository;

@Controller
@RequestMapping("/assurance")
public class AssuranceController {

    private final AssuranceRepository assuranceRepository;
    private final TypeRepository typeRepository;

    AssuranceController(AssuranceRepository assuranceRepository,
                        TypeRepository typeRepository) {
        this.assuranceRepository = assuranceRepository;
        this.typeRepository = typeRepository;
    }

    // Liste avec recherche + pagination
    @GetMapping
    public String getAllAssurance(
            Model model,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Assurance> assurancePage;

        if (keyword.isBlank()) {
            assurancePage = assuranceRepository.findAll(pageable);
        } else {
            assurancePage = assuranceRepository.search(keyword, pageable);
        }

        model.addAttribute("assurances", assurancePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", assurancePage.getTotalPages());
        model.addAttribute("totalItems", assurancePage.getTotalElements());
        model.addAttribute("keyword", keyword);
        model.addAttribute("size", size);
        return "assurance/index";
    }

    // Formulaire de création — on envoie aussi la liste des types
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("assurance", new Assurance());
        model.addAttribute("types", typeRepository.findAll()); // pour le <select>
        return "assurance/add";
    }

    // Sauvegarde avec validation
    @PostMapping
    public String save(@Valid @ModelAttribute Assurance assurance,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("types", typeRepository.findAll()); // re-charger les types si erreur
            return "assurance/add";
        }
        assuranceRepository.save(assurance);
        return "redirect:/assurance";
    }

    // Suppression
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam(defaultValue = "") String keyword,
                         @RequestParam(defaultValue = "0") int page) {
        assuranceRepository.deleteById(id);
        return "redirect:/assurance?keyword=" + keyword + "&page=" + page;
    }
}
