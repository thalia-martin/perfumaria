package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Brand;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Perfume;

public interface PerfumeRepository extends JpaRepository<Perfume, Integer> {
	boolean existsByBrand(Brand brand);
}
