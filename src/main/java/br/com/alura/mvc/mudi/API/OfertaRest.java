package br.com.alura.mvc.mudi.API;

import br.com.alura.mvc.mudi.dto.NovaOfetaDTO;
import br.com.alura.mvc.mudi.model.Oferta;
import br.com.alura.mvc.mudi.model.Pedido;
import br.com.alura.mvc.mudi.repository.PedidoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/ofertas")
public class OfertaRest {

    @Autowired
    private PedidoRepository pedidoRepository;

    @PostMapping
    @Transactional
    public Oferta criaOferta(@RequestBody @Valid NovaOfetaDTO req){
        Optional<Pedido> pedidoBuscado = pedidoRepository.findById(req.pedidoId());
        if(!pedidoBuscado.isPresent()){
            return null;
        }

        var pedido = pedidoBuscado.get();

        var novaOferta = req.toOferta();
        novaOferta.setPedido(pedido);

        pedido.getOfertas().add(novaOferta);

        pedidoRepository.save(pedido);

        return novaOferta;
    }

}
