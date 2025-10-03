package com.agriculture.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agriculture.entity.Utilisateur;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer>{

}
