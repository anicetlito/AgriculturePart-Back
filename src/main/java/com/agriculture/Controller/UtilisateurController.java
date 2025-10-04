package com.agriculture.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.agriculture.Dto.UtilisateurDto;
import com.agriculture.DtoName.UtilisateurDtoName;
import com.agriculture.ServiceUti.UtilisateurService;

@RestController
@RequestMapping("/users")
public class UtilisateurController {
	
	@Autowired
	private UtilisateurService utilisateurService;
	
	//INSCRIPTION
	@PostMapping("/register")
	public ResponseEntity<?> createUser(@RequestBody UtilisateurDto utilisateurDto){
		try {
			UtilisateurDto savedUser = utilisateurService.createUser(utilisateurDto);
			return new ResponseEntity<>("Utilisateur "+savedUser.firstName() +" "+savedUser.lastName()+" bien crée",HttpStatus.CREATED);
		}catch(RuntimeException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/activation")
    public ResponseEntity<?> activation(@RequestBody Map<String, String> activation) {
        try {
            utilisateurService.activation(activation);
            return ResponseEntity.ok("Compte activé avec succès !");
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Erreur interne du serveur", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
	
	//CONSULTATION TOUS
	@GetMapping("/read")
	public List<UtilisateurDtoName> read(){
		return utilisateurService.lire();
	}
	
	//CONSULTATION PAR ID
	@GetMapping("/readId/{id}")
	public ResponseEntity<UtilisateurDtoName> getById(@PathVariable int id){
		Optional<UtilisateurDtoName> nameServiceUser = utilisateurService.lireId(id);
		return nameServiceUser.map(ResponseEntity::ok).
				orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	//MISE A JOUR PAR ID
	@PutMapping("/update/{id}")
	public ResponseEntity<UtilisateurDto> update(@PathVariable int id, @RequestBody UtilisateurDto utilisateurDto){
		try {
			UtilisateurDto updateUser = utilisateurService.modifier(id, utilisateurDto);
			return ResponseEntity.ok(updateUser);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}
	
	//SUPPRESSION PAR ID
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable int id){
		try {
			String resultat = utilisateurService.supprimer(id);
			return ResponseEntity.ok(resultat);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

}
