package com.agriculture.ServiceValid;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.agriculture.Repository.ValidationRepository;
import com.agriculture.entity.Utilisateur;
import com.agriculture.entity.Validation;

import jakarta.transaction.Transactional;

@Service
public class ValidationService {
	@Autowired
	private ValidationRepository validationRepository;
	
	@Autowired
	private NotificationService notificationService;
	
	@Transactional
	public void enregistrer(Utilisateur utilisateur) {
		validationRepository.findByCode(utilisateur.getEmail())
		                    .ifPresent(existing -> validationRepository.delete(existing));
		
		Validation validation = new Validation();
		validation.setUtilisateur(utilisateur);
		
		Instant creation = Instant.now();
		validation.setCreation(creation);
		
		Instant expiration = creation.plus(10,ChronoUnit.MINUTES);
		validation.setExpiration(expiration);
		
		Random random = new Random();
		int randomInteger = random.nextInt(999999);
		String code = String.format("%06d", randomInteger);
		
		validation.setCode(code);
		this.validationRepository.save(validation);
		this.notificationService.Envoyer(validation);
	}
	
	//POUR GERER LE FAUSSE CODE 
	public Validation lireEndFonction(String code) {
		return this.validationRepository.findByCode(code)
				.orElseThrow(()->new RuntimeException("Votre code invalide"));
	}

}
