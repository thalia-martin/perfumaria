package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Brand;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.BrandRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.PerfumeRepository;
import jakarta.validation.Valid;

@Controller
public class BrandController {

	@Autowired
	private BrandRepository brandRepository;

	@Autowired
	private PerfumeRepository perfumeRepository;

	@GetMapping("/brands")
	public String listBrands(Model model) {
		List<Brand> brands = brandRepository.findAll();
		model.addAttribute("brandsList", brands);
		return "marcas";
	}

	@GetMapping("/brands/form")
	public String brandForm(@ModelAttribute("brand") Brand brand) {
		return "marca_form";
	}

	@PostMapping("/brands/save")
	public String saveBrand(@Valid @ModelAttribute("brand") Brand brand,
			BindingResult validationResults) {

		if (validationResults.hasErrors()) {
			return "marca_form";
		}

		brandRepository.save(brand);
		return "redirect:/brands";
	}

	@GetMapping("/brands/update/{id}")
	public String updateBrand(@PathVariable("id") Integer id, Model model) {
		Optional<Brand> optBrand = brandRepository.findById(id);

		if (optBrand.isEmpty()) {
			throw new IllegalArgumentException("Marca inválida.");
		}

		Brand brand = optBrand.get();
		model.addAttribute("brand", brand);
		return "marca_form";
	}

	@GetMapping("/brands/delete/{id}")
	public String deleteBrand(@PathVariable("id") Integer id) {
		Optional<Brand> optBrand = brandRepository.findById(id);

		if (optBrand.isEmpty()) {
			throw new IllegalArgumentException("Marca inválida.");
		}

		if (perfumeRepository.existsByBrand(optBrand.get())) {
			throw new IllegalArgumentException("Marca possui perfumes cadastrados.");
		}

		brandRepository.delete(optBrand.get());
		return "redirect:/brands";
	}
}
