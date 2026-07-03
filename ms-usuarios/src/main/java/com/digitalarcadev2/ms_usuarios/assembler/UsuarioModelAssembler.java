package com.digitalarcadev2.ms_usuarios.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.controller.UsuarioController;

@Component
public class UsuarioModelAssembler implements RepresentationModelAssembler<UsuarioDTO, EntityModel<UsuarioDTO>> {

    @Override
    public EntityModel<UsuarioDTO> toModel(UsuarioDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(UsuarioController.class).porId(dto.getId_usuario())).withSelfRel(),
                linkTo(methodOn(UsuarioController.class).todas()).withRel("usuarios"));
    }
}
