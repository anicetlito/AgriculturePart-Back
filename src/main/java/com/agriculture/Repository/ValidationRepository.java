package com.agriculture.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agriculture.entity.Validation;

public interface ValidationRepository extends JpaRepository<Validation,Integer>{
	Optional<Validation> findByCode(String code);
}
