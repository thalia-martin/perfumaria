package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "usuarios")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "Nome do usuário não pode ser vazio.")
	private String name;

	@NotBlank(message = "Gênero do usuário não pode ser vazio.")
	@Pattern(regexp = "(M|F)$", message = "Gênero aceita apenas 'M' ou 'F'.")
	private String gender;

	@NotBlank(message = "Email do usuário não pode ser vazio.")
	@Email(message = "Email inválido.")
	private String email;

	private String password;

	private String role = "USER";

	@Valid
	@OneToOne(optional = false)
	private Addres address;

	public User() {
		setId(0);
	}

	public User(Integer id) {
		setId(id);
	}

	public Addres getAddress() {
		return address;
	}

	public void setAddress(Addres address) {
		this.address = address;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}