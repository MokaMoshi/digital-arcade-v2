package com.digitalarcadev2.ms_transaccion.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.controller.TransaccionController;

@Component
public class TransaccionModelAssembler implements RepresentationModelAssembler<TransaccionDTO, EntityModel<TransaccionDTO>> {

    @Override
    public EntityModel<TransaccionDTO> toModel(TransaccionDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(TransaccionController.class).porId(dto.getId_transaccion())).withSelfRel(),
                linkTo(methodOn(TransaccionController.class).todas()).withRel("transacciones"));
    }
}
