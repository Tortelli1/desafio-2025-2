package br.edu.unoesc.model;

import java.util.Date;

import br.edu.unoesc.dto.ExemplarDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "EXEMPLAR")
public class Exemplar {

	private Integer id;
	private Date dataCadastro;
	private Boolean ativo;
	private Filme filme;

    public Exemplar() {}

	public Exemplar(final ExemplarDTO exemplarDTO) {
		this.id = exemplarDTO.id();
		this.dataCadastro = exemplarDTO.dataCadastro();
		this.ativo = exemplarDTO.ativo();
	}
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public Integer getId() {
		return id;
	}

    @Column(name = "DATA_CADASTRO")
	public Date getDataCadastro() {
		return dataCadastro;
	}

    @Column(name = "ATIVO")
	public Boolean getAtivo() {
		return ativo;
	}

    @ManyToOne
    @JoinColumn(name = "FILME_ID", nullable = false)
	public Filme getFilme() {
		return filme;
	}

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

	public void setFilme(Filme filme) {
		this.filme = filme;
	}
}
