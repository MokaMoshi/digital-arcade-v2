package com.digitalarcadev2.ms_usuarios.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.controller.RolController;

@Component
public class RolModelAssembler implements RepresentationModelAssembler<RolDTO, EntityModel<RolDTO>> {

    @Override
    public EntityModel<RolDTO> toModel(RolDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(RolController.class).porId(dto.getId_rol())).withSelfRel(),
                linkTo(methodOn(RolController.class).todas()).withRel("roles"));
    }
}
