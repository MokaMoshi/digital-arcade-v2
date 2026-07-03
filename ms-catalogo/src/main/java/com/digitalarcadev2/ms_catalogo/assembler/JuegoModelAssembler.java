package com.digitalarcadev2.ms_catalogo.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_catalogo.DTO.JuegoDTO;
import com.digitalarcadev2.ms_catalogo.controller.JuegoController;

@Component
public class JuegoModelAssembler implements RepresentationModelAssembler<JuegoDTO, EntityModel<JuegoDTO>> {

    @Override
    public EntityModel<JuegoDTO> toModel(JuegoDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(JuegoController.class).porId(dto.getId_juego())).withSelfRel(),
                linkTo(methodOn(JuegoController.class).todas()).withRel("juegos"));
    }
}
