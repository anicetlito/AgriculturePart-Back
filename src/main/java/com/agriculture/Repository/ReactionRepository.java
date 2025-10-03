package com.agriculture.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agriculture.entity.Reaction;

public interface ReactionRepository extends JpaRepository<Reaction, Integer>{

}
