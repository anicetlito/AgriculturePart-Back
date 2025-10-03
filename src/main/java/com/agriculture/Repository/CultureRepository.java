package com.agriculture.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Culture;
public interface CultureRepository extends JpaRepository<Culture, Integer>{

}
