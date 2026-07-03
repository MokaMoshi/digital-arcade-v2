package com.digitalarcadev2.ms_catalogo.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_catalogo.DTO.CategoriasDTO;
import com.digitalarcadev2.ms_catalogo.controller.CategoriasController;

@Component
public class CategoriasModelAssembler implements RepresentationModelAssembler<CategoriasDTO, EntityModel<CategoriasDTO>> {

    @Override
    public EntityModel<CategoriasDTO> toModel(CategoriasDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(CategoriasController.class).porId(dto.getId_categorias())).withSelfRel(),
                linkTo(methodOn(CategoriasController.class).todas()).withRel("categorias_items"));
    }
}
