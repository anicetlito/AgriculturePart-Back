package com.agriculture.ServiceUti;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.agriculture.Dto.UtilisateurDto;
import com.agriculture.DtoName.UtilisateurDtoName;

public interface UtilisateurService {
	UtilisateurDto createUser(UtilisateurDto utilisateurDto);
	void activation(Map<String,String> activation);
	List<UtilisateurDtoName> lire();
	Optional<UtilisateurDtoName> lireId(int id);
	UtilisateurDto modifier(int id, UtilisateurDto utilisateurDto);
	String supprimer(int id);

}
