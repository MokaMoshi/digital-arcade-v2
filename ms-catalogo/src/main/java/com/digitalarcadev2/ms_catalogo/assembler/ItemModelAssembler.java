package com.digitalarcadev2.ms_catalogo.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_catalogo.DTO.ItemDTO;
import com.digitalarcadev2.ms_catalogo.controller.ItemController;

@Component
public class ItemModelAssembler implements RepresentationModelAssembler<ItemDTO, EntityModel<ItemDTO>> {

    @Override
    public EntityModel<ItemDTO> toModel(ItemDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(ItemController.class).porId(dto.getId_item())).withSelfRel(),
                linkTo(methodOn(ItemController.class).todas()).withRel("items"));
    }
}
