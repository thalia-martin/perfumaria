package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.validation.Valid;

@Controller
public class UserController {

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private AddressRepository addresRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@GetMapping("/users")
	public String listUsers(Model model) {
		List<User> users = userRepo.findAll();

		model.addAttribute("usuariosList", users);
		return "usuarios";
	}

	@GetMapping("/users/form")
	public String userForm(@ModelAttribute("usuario") User user) {
		return "user_form";
	}

	@PostMapping("/users/save")
	public String userSave(@Valid @ModelAttribute("usuario") User user, BindingResult bindingResult) {

		if (bindingResult.hasErrors()) {
			return "user_form";
		}

		boolean isNew = user.getId() == null || user.getId() == 0;
		boolean senhaVazia = user.getPassword() == null || user.getPassword().isBlank();

		if (isNew) {
			// Usuário novo: senha obrigatória
			if (senhaVazia) {
				bindingResult.rejectValue("password", "password.empty", "Senha não pode ser vazia.");
				return "user_form";
			}
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			user.setRole("USER");
		} else {
						User existente = userRepo.findById(user.getId())
					.orElseThrow(() -> new IllegalArgumentException("Id de usuário invalido"));

			user.setRole(existente.getRole());

			if (senhaVazia) {
				user.setPassword(existente.getPassword());
			} else {
				user.setPassword(passwordEncoder.encode(user.getPassword()));
			}
		}

		addresRepo.save(user.getAddress());
		userRepo.save(user);

		return "redirect:/users";
	}

	@GetMapping("/users/update/{id}")
	public String userUpdate(@PathVariable("id") Integer id, Model model) {

		Optional<User> userOpt = userRepo.findById(id);

		User user = null;
		if (userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usuário invalido");
		}

		model.addAttribute("usuario", user);

		return "user_form";
	}

	@GetMapping("/users/delete/{id}")
	public String userDelete(@PathVariable("id") Integer id) {

		Optional<User> userOpt = userRepo.findById(id); // Optional é uma forma de mitigar null pointers

		User user = null;
		if (userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usuário invalido");
		}

		userRepo.delete(user);

		return "redirect:/users";
	}
}