package br.edu.unoesc.model;

import java.util.Date;
import java.util.List;

import br.edu.unoesc.dto.FilmeDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "FILME")
public class Filme {

	private Integer id;
	private Boolean ativo;
	private Long exemplaresDisponiveis;
	private String titulo;
	private String resumo;
	private String pontuacao;
	private Date lancamento;
	private List<Exemplar> exemplares;

    public Filme() {}

	public Filme(final FilmeDTO filmeDTO) {
		this.id = filmeDTO.id();
		this.ativo = filmeDTO.ativo();
		this.exemplaresDisponiveis = filmeDTO.exemplaresDisponiveis();
		this.titulo = filmeDTO.titulo();
		this.resumo = filmeDTO.resumo();
		this.pontuacao = filmeDTO.pontuacao();
		this.lancamento = filmeDTO.lancamento();
	}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public Integer getId() {
		return id;
	}

    @Column(name = "ATIVO")
	public Boolean getAtivo() {
		return ativo;
	}

    @Column(name = "EXEMPLARES_DISPONIVEIS")
	public Long getExemplaresDisponiveis() {
		return exemplaresDisponiveis;
	}

    @Column(name = "TITULO")
	public String getTitulo() {
		return titulo;
	}

    @Column(name = "RESUMO", columnDefinition = "TEXT")
	public String getResumo() {
		return resumo;
	}

    @Column(name = "PONTUACAO")
	public String getPontuacao() {
		return pontuacao;
	}

    @Column(name = "LANCAMENTO")
	public Date getLancamento() {
		return lancamento;
	}

    @OneToMany(mappedBy = "filme")
	public List<Exemplar> getExemplares() {
		return exemplares;
	}

    public void setId(Integer id) {
        this.id = id;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public void setExemplaresDisponiveis(Long exemplaresDisponiveis) {
        this.exemplaresDisponiveis = exemplaresDisponiveis;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public void setPontuacao(String pontuacao) {
        this.pontuacao = pontuacao;
    }

    public void setLancamento(Date lancamento) {
        this.lancamento = lancamento;
    }

	public void setExemplares(List<Exemplar> exemplares) {
		this.exemplares = exemplares;
	}
}
