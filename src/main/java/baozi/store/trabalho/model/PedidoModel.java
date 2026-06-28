package baozi.store.trabalho.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
public class PedidoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteModel clienteModel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private ProdutoModel produtoModel;

    @Column(nullable = false)
    private Integer quantidade = 1;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public PedidoModel() {}

    public PedidoModel(ClienteModel clienteModel, ProdutoModel produtoModel, Integer quantidade) {
        this.clienteModel = clienteModel;
        this.produtoModel = produtoModel;
        this.quantidade = quantidade;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ClienteModel getCliente() { return clienteModel; }
    public void setCliente(ClienteModel clienteModel) { this.clienteModel = clienteModel; }

    public ProdutoModel getProduto() { return produtoModel; }
    public void setProduto(ProdutoModel produtoModel) { this.produtoModel = produtoModel; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}