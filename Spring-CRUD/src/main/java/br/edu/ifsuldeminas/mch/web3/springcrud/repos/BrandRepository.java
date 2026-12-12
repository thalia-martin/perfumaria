package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Brand;

public interface BrandRepository extends JpaRepository<Brand, Integer> {
}
