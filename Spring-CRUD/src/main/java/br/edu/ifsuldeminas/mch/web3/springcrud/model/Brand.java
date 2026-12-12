package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "brands")
public class Brand {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "Nome da marca não pode ser vazio.")
	private String name;

	@NotBlank(message = "Origem da marca não pode ser vazia.")
	private String origin;

	@NotNull(message = "Ano de fundação não pode ser vazio.")
	@Min(value = 1700, message = "Ano inválido.")
	@Max(value = 2026, message = "Ano inválido.")
	private Integer foundationYear;

	@NotBlank(message = "Fundador da marca não pode ser vazio.")
	private String founder;

	@NotBlank(message = "Email da marca não pode ser vazio.")
	@Email(message = "Email inválido.")
	private String email;

	public Brand() {
		setId(0);
	}

	public Brand(Integer id) {
		setId(id);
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

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public Integer getFoundationYear() {
		return foundationYear;
	}

	public void setFoundationYear(Integer foundationYear) {
		this.foundationYear = foundationYear;
	}

	public String getFounder() {
		return founder;
	}

	public void setFounder(String founder) {
		this.founder = founder;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
