package com.digitalarcadev2.ms_catalogo.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_catalogo.DTO.ImagenDTO;
import com.digitalarcadev2.ms_catalogo.controller.ImagenController;

@Component
public class ImagenModelAssembler implements RepresentationModelAssembler<ImagenDTO, EntityModel<ImagenDTO>> {

    @Override
    public EntityModel<ImagenDTO> toModel(ImagenDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(ImagenController.class).porId(dto.getId_imagen())).withSelfRel(),
                linkTo(methodOn(ImagenController.class).todas()).withRel("imagenes"));
    }
}
