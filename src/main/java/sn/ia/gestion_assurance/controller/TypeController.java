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
import sn.ia.gestion_assurance.entity.Type;
import sn.ia.gestion_assurance.repository.TypeRepository;

@Controller
@RequestMapping("/type")
public class TypeController {

    private TypeRepository typeRepository;

    public TypeController(TypeRepository typeRepository) {
        this.typeRepository = typeRepository;
    }

    // Liste avec recherche + pagination
    @GetMapping("/")
    public String index(
            Model model,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Type> typePage;

        if (keyword.isBlank()) {
            typePage = typeRepository.findAll(pageable);
        } else {
            typePage = typeRepository.search(keyword, pageable);
        }

        model.addAttribute("types", typePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", typePage.getTotalPages());
        model.addAttribute("totalItems", typePage.getTotalElements());
        model.addAttribute("keyword", keyword);
        model.addAttribute("size", size);
        return "type/index";
    }

    // Formulaire de création
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("typeForm", new Type());
        return "type/add";
    }

    // Formulaire d'édition
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Type type = typeRepository.findById(id).orElseThrow();
        model.addAttribute("type", type);
        return "type/update";
    }

    // Sauvegarde avec validation
    @PostMapping
    public String save(@Valid @ModelAttribute("typeForm") Type formType,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            return "type/add";
        }
        typeRepository.save(formType);
        return "redirect:/type/";
    }

    // Suppression
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam(defaultValue = "") String keyword,
                         @RequestParam(defaultValue = "0") int page) {
        typeRepository.deleteById(id);
        return "redirect:/type/?keyword=" + keyword + "&page=" + page;
    }

    // Mise à jour avec validation
    @PutMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute Type type,
                         BindingResult result) {
        if (result.hasErrors()) {
            return "type/update";
        }
        Type typeBd = typeRepository.findById(id).orElseThrow();
        typeBd.setLibelle(type.getLibelle());
        typeRepository.save(typeBd);
        return "redirect:/type/";
    }
}
