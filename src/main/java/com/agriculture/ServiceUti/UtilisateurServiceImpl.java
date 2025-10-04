package com.agriculture.ServiceUti;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.agriculture.TypeDeRole;
import com.agriculture.Dto.UtilisateurDto;
import com.agriculture.DtoName.UtilisateurDtoName;
import com.agriculture.Repository.UtilisateurRepository;
import com.agriculture.entity.Role;
import com.agriculture.entity.Utilisateur;

//import jakarta.transaction.Transactional;

@Service
public class UtilisateurServiceImpl implements UtilisateurService{
	
	@Autowired
	private UtilisateurRepository utilisateurRepository;
	
	 @Autowired
	 private BCryptPasswordEncoder passwordEncoder;

	@Override
//	@Transactional
	public UtilisateurDto createUser(UtilisateurDto utilisateurDto) {
		
		if(utilisateurDto == null || utilisateurDto.email().isEmpty()) {
			throw new RuntimeException("Email Obligatoir");
		}
		
		if(!utilisateurDto.email().contains("@") || !utilisateurDto.email().contains(".")) {
			throw new RuntimeException("Votre emeil invalidé");
		}
		
		Optional<Utilisateur> utilisateurOptional = utilisateurRepository.findByEmail(utilisateurDto.email());
		if(utilisateurOptional.isPresent()) {
			throw new RuntimeException("Votre email est déjà utilisé");
		}	
		
		Utilisateur utilisateur = new Utilisateur();
		   utilisateur.setEmail(utilisateurDto.email());
		   utilisateur.setLastName(utilisateurDto.lastName());
		   utilisateur.setFirstName(utilisateurDto.firstName());
		   utilisateur.setMdp(passwordEncoder.encode(utilisateurDto.mdp()));
		   utilisateur.setTel(utilisateurDto.tel());
		   utilisateur.setActif(false);
		   
		   Role roleUtilisateur = new Role();
		   roleUtilisateur.setLibelle(TypeDeRole.UTILISATEUR);
		   
		   Utilisateur saveUtilisateur = utilisateurRepository.save(utilisateur);
		   
		   return new UtilisateurDto(
				   saveUtilisateur.getFirstName(),
				   saveUtilisateur.getLastName(),
				   saveUtilisateur.getEmail(),
				   utilisateurDto.mdp(),
				   saveUtilisateur.getTel() 
		   );
	}

	@Override
	public List<UtilisateurDtoName> lire() {
		return utilisateurRepository.findAll().stream()
				.map(u -> new UtilisateurDtoName(
					   u.getId(),	
				  	   u.getFirstName(),
				  	   u.getLastName(),
				  	   u.getEmail(),
				  	   u.getMdp(),
				  	   u.getTel())).collect(Collectors.toList());
	}

	@Override
	public Optional<UtilisateurDtoName> lireId(int id) {
		return utilisateurRepository.findById(id)
				.map(u -> new UtilisateurDtoName(
						u.getId(),	
					  	u.getFirstName(),
					  	u.getLastName(),
					  	u.getEmail(),
					    u.getMdp(),
					  	u.getTel()));
	}

	@Override
	public UtilisateurDto modifier(int id, UtilisateurDto utilisateurDto) {
		Utilisateur utilisateur = utilisateurRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
		
		        utilisateur.setEmail(utilisateurDto.email());
		        utilisateur.setFirstName(utilisateurDto.firstName());
		        utilisateur.setLastName(utilisateurDto.lastName());
		        utilisateur.setMdp(utilisateurDto.mdp());
		        utilisateur.setTel(utilisateurDto.tel());
		        
		        Utilisateur savedUser = utilisateurRepository.save(utilisateur);
		        
		        return new UtilisateurDto(
		        		savedUser.getFirstName(),
		        		savedUser.getLastName(),
		        		savedUser.getEmail(),
		        		savedUser.getMdp(),
		        		savedUser.getTel()
		        );
		        
		
	}

	@Override
	public String supprimer(int id) {
		if(!utilisateurRepository.existsById(id)) {
			throw new RuntimeException("Utilisateur non Trtouvé");
		}
		
		utilisateurRepository.deleteById(id);
		return "Utilisateur est supprimé";
	}

}
