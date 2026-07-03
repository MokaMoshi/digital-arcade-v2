package com.digitalarcadev2.ms_catalogo.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_catalogo.DTO.ItemsDTO;
import com.digitalarcadev2.ms_catalogo.controller.ItemsController;

@Component
public class ItemsModelAssembler implements RepresentationModelAssembler<ItemsDTO, EntityModel<ItemsDTO>> {

    @Override
    public EntityModel<ItemsDTO> toModel(ItemsDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(ItemsController.class).porId(dto.getId_items())).withSelfRel(),
                linkTo(methodOn(ItemsController.class).todas()).withRel("items_juegos"));
    }
}
