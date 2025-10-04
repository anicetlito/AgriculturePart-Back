package com.agriculture.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agriculture.entity.Utilisateur;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer>{
	Optional<Utilisateur> findByEmail(String email);

}
