package com.digitalarcadev2.ms_catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.digitalarcadev2.ms_catalogo.model.Item;

@Repository
public interface ItemRepository extends JpaRepository <Item, Integer>{
}
