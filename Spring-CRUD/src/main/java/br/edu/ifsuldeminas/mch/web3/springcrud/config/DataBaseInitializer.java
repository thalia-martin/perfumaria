package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Addres;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Brand;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Perfume;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.BrandRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.PerfumeRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;

@Component
@Transactional //execução por completo ou nada
public class DataBaseInitializer implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository; //ingessão de dependencia
	@Autowired
	private AddressRepository addressRepository;
	@Autowired
	private BrandRepository brandRepository;
	@Autowired
	private PerfumeRepository perfumeRepository;

	@Override
	public void run(String... args) throws Exception {
		// Inserir dados no banco de dados

		//criando os bancos de dados
		User percy = new User();
		percy.setName("Percy Jackson");
		percy.setEmail("percy@example.com");
		percy.setGender("M");

		User annabeth = new User();
		annabeth.setName("Annabeth Chase");
		annabeth.setEmail("annabeth@example.com");
		annabeth.setGender("F");

		Addres addAnnabeth = new Addres();
		addAnnabeth.setPlace("Chalé de Atena");
		addAnnabeth.setNumber(6);
		addAnnabeth.setCity("Long Island");
		addAnnabeth.setZipCode("37134000");

		Addres addPercy = new Addres();
		addPercy.setPlace("Chalé de Poseidon");
		addPercy.setNumber(3);
		addPercy.setCity("Long Island");
		addPercy.setZipCode("37142000");

		addressRepository.save(addAnnabeth);
		addressRepository.save(addPercy);
		addressRepository.flush();

		percy.setAddress(addPercy);
		annabeth.setAddress(addAnnabeth);
		userRepository.save(percy);
		userRepository.save(annabeth);
		userRepository.flush();

		for (User user : userRepository.findAll()) {
			System.out.println(user.getName() + " " + user.getEmail() + " " + user.getAddress());
		}

		// marcas primeiro, pois o perfume depende delas
		Brand afrodite = new Brand();
		afrodite.setName("Essências de Afrodite");
		afrodite.setOrigin("Grécia");
		afrodite.setFoundationYear(1990);
		afrodite.setFounder("Silena Beauregard");
		afrodite.setEmail("contato@afrodite.example.com");
		afrodite = brandRepository.save(afrodite);

		Brand hermes = new Brand();
		hermes.setName("Hermes Express");
		hermes.setOrigin("Estados Unidos");
		hermes.setFoundationYear(2005);
		hermes.setFounder("Connor Stoll");
		hermes.setEmail("contato@hermes.example.com");
		hermes = brandRepository.save(hermes);

		Perfume maresia = new Perfume();
		maresia.setName("Maresia de Poseidon");
		maresia.setSize(100);
		maresia.setPrice(149.90);
		maresia.setGender("M");
		maresia.setBrand(afrodite);
		perfumeRepository.save(maresia);

		Perfume sabedoria = new Perfume();
		sabedoria.setName("Sabedoria de Atena");
		sabedoria.setSize(50);
		sabedoria.setPrice(129.90);
		sabedoria.setGender("F");
		sabedoria.setBrand(hermes);
		perfumeRepository.save(sabedoria);
		perfumeRepository.flush();

		for (Perfume perfume : perfumeRepository.findAll()) {
			System.out.println(perfume.getName() + " - " + perfume.getBrand().getName());
		}
	}
}
