package com.digitalarcadev2.ms_transaccion.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.controller.MetodoPagoController;

@Component
public class MetodoPagoModelAssembler implements RepresentationModelAssembler<MetodoPagoDTO, EntityModel<MetodoPagoDTO>> {

    @Override
    public EntityModel<MetodoPagoDTO> toModel(MetodoPagoDTO dto) {
        return EntityModel.of(dto,
                linkTo(methodOn(MetodoPagoController.class).porId(dto.getId_metodo_pago())).withSelfRel(),
                linkTo(methodOn(MetodoPagoController.class).todas()).withRel("metodos_pago"));
    }
}
