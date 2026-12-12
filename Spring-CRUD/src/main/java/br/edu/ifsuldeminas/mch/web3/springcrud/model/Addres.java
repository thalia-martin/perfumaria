package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


@Entity
@Table(name = "enderecos")
public class Addres {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@NotBlank(message = "Logradouro não pode ser vazio")
	private String place;
	
	@NotNull(message = "Número não pode ser vazio")
	@Digits(fraction = 0, integer = 10, message = "Número Inválido")
	private Integer number;
	
	@NotBlank(message = "Cidade não pode ser vazio")
	private String city;
	
	@NotBlank(message = "CEP não pode ser vazio")
	@Pattern(regexp = "\\d{5}-?\\d{3}", message = "CEP Inválido (use 00000-000 ou 00000000)")
	private String zipCode;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPlace() {
		return place;
	}

	public void setPlace(String place) {
		this.place = place;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	@Override
	public String toString() {
		return "Addres [id=" + id + ", place=" + place + ", number=" + number + ", city=" + city + ", zipCode="
				+ zipCode + "]";
	}
	
	
	
}
