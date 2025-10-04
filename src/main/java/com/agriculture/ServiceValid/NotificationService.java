package com.agriculture.ServiceValid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.agriculture.entity.Validation;

@Service
public class NotificationService {
	private final Logger logger = LoggerFactory.getLogger(NotificationService.class);
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	public void Envoyer(Validation validation) {
		
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setFrom("agricultureinfo2025@gmail.mg");
			message.setTo(validation.getUtilisateur().getEmail());
			message.setSubject("Votre code d'activation");
			
			String texte = String.format(
					"Bonjour %s,\n\nVotre code d'activation est : %s\n\nCe code expirera dans 10 minutes.\n\nA bientôt.",
				   //Bonjour %s,\n\nVotre code d'activation est : %s\n\nCe code expirera dans 10 minutes.\n\nA bientôt.
					validation.getUtilisateur().getFirstName().concat(" ").concat(validation.getUtilisateur().getLastName()),
					validation.getCode()
			);
			
			message.setText(texte);
			
			logger.info("Tentative d'envoi d'email à {}",validation.getUtilisateur().getEmail());
			logger.info("Code de validation :{}",validation.getCode());
			
			javaMailSender.send(message);
			logger.info("Email envoyé avec succé à :{}",validation.getUtilisateur().getEmail());
			
		}catch(Exception e) {
			logger.error("Erreur lors de l'envoi de l'email:{}",e.getMessage());
			throw new RuntimeException("Erreur d'envoid d'email: "+e.getMessage()); 
		}
	}

}
