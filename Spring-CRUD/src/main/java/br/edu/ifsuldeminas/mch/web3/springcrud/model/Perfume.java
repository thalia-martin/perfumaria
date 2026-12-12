package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "perfumes")
public class Perfume {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "Nome do perfume não pode ser vazio.")
	@Size(max = 100, message = "Nome deve ter no máximo 100 caracteres.")
	private String name;

	@NotNull(message = "Volume não pode ser vazio.")
	@Positive(message = "Volume deve ser maior que zero.")
	private Integer size; // volume em ml

	@NotNull(message = "Preço não pode ser vazio.")
	@Positive(message = "Preço deve ser maior que zero.")
	private Double price;

	@NotBlank(message = "Gênero do perfume não pode ser vazio.")
	@Pattern(regexp = "(M|F|U)$", message = "Gênero aceita apenas 'M', 'F' ou 'U'.")
	private String gender;

	@NotNull(message = "Marca do perfume não pode ser vazia.")
	@ManyToOne(optional = false)
	@JoinColumn(name = "brand_id")
	private Brand brand;

	public Perfume() {
		setId(0);
	}

	public Perfume(Integer id) {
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

	public Integer getSize() {
		return size;
	}

	public void setSize(Integer size) {
		this.size = size;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Brand getBrand() {
		return brand;
	}

	public void setBrand(Brand brand) {
		this.brand = brand;
	}
}
