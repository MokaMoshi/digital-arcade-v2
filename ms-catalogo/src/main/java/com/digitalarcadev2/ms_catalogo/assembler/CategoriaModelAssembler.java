package com.digitalarcadev2.ms_catalogo.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_catalogo.DTO.CategoriaDTO;
import com.digitalarcadev2.ms_catalogo.controller.CategoriaController;

@Component
public class CategoriaModelAssembler implements RepresentationModelAssembler<CategoriaDTO, EntityModel<CategoriaDTO>> {

    @Override
    public EntityModel<CategoriaDTO> toModel(CategoriaDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(CategoriaController.class).porId(dto.getId_categoria())).withSelfRel(),
                linkTo(methodOn(CategoriaController.class).todas()).withRel("categorias"));
    }
}
