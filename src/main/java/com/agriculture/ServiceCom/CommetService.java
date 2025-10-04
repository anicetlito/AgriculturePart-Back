package com.agriculture.ServiceCom;

import java.util.List;
import java.util.Optional;
import com.agriculture.Dto.CommentDto;
import com.agriculture.DtoName.CommentDtoName;

public interface CommetService {
	
	CommentDto createCom(CommentDto commentDto);
	List<CommentDtoName> lire();
	Optional<CommentDtoName> lireId(int id);
	CommentDto modifier(int id, CommentDto commentDto);
	String supprimer(int id);

}
