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
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Perfume;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.BrandRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.PerfumeRepository;
import jakarta.validation.Valid;

@Controller
public class PerfumeController {

	@Autowired
	private PerfumeRepository perfumeRepository;

	@Autowired
	private BrandRepository brandRepository;

	@ModelAttribute("brandsList")
	public List<Brand> brandsList() {
		return brandRepository.findAll();
	}

	@GetMapping("/perfumes")
	public String listPerfumes(Model model) {
		List<Perfume> perfumes = perfumeRepository.findAll();
		model.addAttribute("perfumesList", perfumes);
		return "perfumes";
	}

	@GetMapping("/perfumes/form")
	public String perfumeForm(@ModelAttribute("perfume") Perfume perfume) {
		return "perfume_form";
	}

	@PostMapping("/perfumes/save")
	public String savePerfume(@Valid @ModelAttribute("perfume") Perfume perfume,
			BindingResult validationResults) {

		if (validationResults.hasErrors()) {
			return "perfume_form";
		}

		perfumeRepository.save(perfume);
		return "redirect:/perfumes";
	}

	@GetMapping("/perfumes/update/{id}")
	public String updatePerfume(@PathVariable("id") Integer id, Model model) {
		Optional<Perfume> optPerfume = perfumeRepository.findById(id);

		if (optPerfume.isEmpty()) {
			throw new IllegalArgumentException("Perfume inválido.");
		}

		Perfume perfume = optPerfume.get();
		model.addAttribute("perfume", perfume);
		return "perfume_form";
	}

	@GetMapping("/perfumes/delete/{id}")
	public String deletePerfume(@PathVariable("id") Integer id) {
		Optional<Perfume> optPerfume = perfumeRepository.findById(id);

		if (optPerfume.isEmpty()) {
			throw new IllegalArgumentException("Perfume inválido.");
		}

		perfumeRepository.delete(optPerfume.get());
		return "redirect:/perfumes";
	}
}
