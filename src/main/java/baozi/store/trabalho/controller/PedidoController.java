package baozi.store.trabalho.controller;

import baozi.store.trabalho.controller.dto.PedidoDTO;
import baozi.store.trabalho.model.ClienteModel;
import baozi.store.trabalho.model.PedidoModel;
import baozi.store.trabalho.model.ProdutoModel;
import baozi.store.trabalho.repository.ClienteRepository;
import baozi.store.trabalho.repository.PedidoRepository;
import baozi.store.trabalho.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedido")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // POST - Criar Pedido
    @PostMapping
    public ResponseEntity<PedidoDTO> criar(@RequestBody PedidoModel pedido) {

        // Buscar entidades completas
        if (pedido.getCliente() != null && pedido.getCliente().getId() != null) {
            ClienteModel cliente = clienteRepository.findById(pedido.getCliente().getId())
                    .orElseThrow(() -> new RuntimeException("Cliente não encontrado com ID: " + pedido.getCliente().getId()));
            pedido.setCliente(cliente);
        }

        if (pedido.getProduto() != null && pedido.getProduto().getId() != null) {
            ProdutoModel produto = produtoRepository.findById(pedido.getProduto().getId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado com ID: " + pedido.getProduto().getId()));
            pedido.setProduto(produto);
        }

        pedido.setCreatedAt(LocalDateTime.now().atZone(ZoneId.of("America/Fortaleza")).toLocalDateTime());
        PedidoModel saved = pedidoRepository.save(pedido);

        PedidoDTO dto = new PedidoDTO(
                saved.getId(),
                saved.getCliente().getId(),
                saved.getCliente().getNome(),
                saved.getProduto().getId(),
                saved.getProduto().getNome(),
                saved.getQuantidade(),
                saved.getCreatedAt()
        );

        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    // GET - Listar todos
    @GetMapping
    public ResponseEntity<List<PedidoDTO>> listarTodos() {
        List<PedidoDTO> dtos = pedidoRepository.findAll().stream()
                .map(p -> new PedidoDTO(
                        p.getId(),
                        p.getCliente().getId(),
                        p.getCliente().getNome(),
                        p.getProduto().getId(),
                        p.getProduto().getNome(),
                        p.getQuantidade(),
                        p.getCreatedAt()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // GET /{id} - Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> buscarPorId(@PathVariable Long id) {
        return pedidoRepository.findById(id)
                .map(p -> new PedidoDTO(
                        p.getId(),
                        p.getCliente().getId(),
                        p.getCliente().getNome(),
                        p.getProduto().getId(),
                        p.getProduto().getNome(),
                        p.getQuantidade(),
                        p.getCreatedAt()
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /{id} - Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}