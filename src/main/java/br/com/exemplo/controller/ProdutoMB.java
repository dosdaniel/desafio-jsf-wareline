package br.com.exemplo.controller;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.com.exemplo.entities.Produto;
import br.com.exemplo.repository.ProdutoRepository;
import br.com.exemplo.util.NegocioException;

@Named
@ViewScoped
public class ProdutoMB implements Serializable{

	private static final long serialVersionUID = 1L;

	@Inject
	ProdutoRepository produtoRepository;
	
	private Produto produto;
	private List<Produto> produtos;
	
	private Long idSelecionado;
	
	private Long filtroId;
	private String filtroNome;
	private Boolean filtroAtivo;
	
	@PostConstruct
	public void iniciar() {
		this.setProdutos(produtoRepository.listarTodos());
		this.produto = new Produto();
	}
	
	public void carregarPorId() {
		if (idSelecionado != null) {
			this.produto = produtoRepository.listarPorId(idSelecionado);
			
			if (this.produto == null) {
				adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Produto não encontrado.");
				this.produto = new Produto();
			}
		}
	}
	
	public String salvar() {
		try{
            produtoRepository.salvar(this.produto);
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Produto salvo com sucesso!");
            return "produto_lst?faces-redirect=true";
        } catch(NegocioException e){
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage());
            return null;
        } catch (RuntimeException e){
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Ocorreu um erro ao salvar o produto. Tente novamente mais tarde.");
            return null;
        }
	}
	
	public void excluir (Produto p) {
        try {
            produtoRepository.remover(p);
            this.produtos = produtoRepository.listarTodos();
            adicionarMensagem(FacesMessage.SEVERITY_WARN, "Info", "Produto excluído.");
        } catch (NegocioException e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage());
        }
    }
	
	public void pesquisar() {
		this.produtos = produtoRepository.filtro(filtroId, filtroNome, filtroAtivo);
	}
	
	private void adicionarMensagem(FacesMessage.Severity severity, String resumo, String detalhe) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, resumo, detalhe));
    }

	public List<Produto> getProdutos() {
		return produtos;
	}

	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Long getIdSelecionado() {
		return idSelecionado;
	}

	public void setIdSelecionado(Long idSelecionado) {
		this.idSelecionado = idSelecionado;
	}

	public Long getFiltroId() {
		return filtroId;
	}

	public void setFiltroId(Long filtroId) {
		this.filtroId = filtroId;
	}

	public String getFiltroNome() {
		return filtroNome;
	}

	public void setFiltroNome(String filtroNome) {
		this.filtroNome = filtroNome;
	}

	public Boolean getFiltroAtivo() {
		return filtroAtivo;
	}

	public void setFiltroAtivo(Boolean filtroAtivo) {
		this.filtroAtivo = filtroAtivo;
	}
}
