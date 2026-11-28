package br.edu.unoesc.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.edu.unoesc.dto.LocacaoDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "LOCACAO")
public class Locacao {

	private Integer id;
	private String nome;
	private String cpf;
	private String email;
	private String telefone;
	private Date dataLocacao;
	private Date dataDevolucao;
	private Date dataDevolvido;
	private String qrCode;
	private List<Exemplar> exemplares;

    public Locacao() {}

	public Locacao(final LocacaoDTO locacaoDTO) {
		this.nome = locacaoDTO.nome();
		this.cpf = locacaoDTO.cpf();
		this.email = locacaoDTO.email();
		this.telefone = locacaoDTO.telefone();
		this.dataLocacao = locacaoDTO.dataLocacao();
		this.dataDevolucao = locacaoDTO.dataDevolucao();
		this.dataDevolvido = locacaoDTO.dataDevolvido();
		this.exemplares = new ArrayList<>();
	}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public Integer getId() {
		return id;
	}

    @Column(name = "NOME", nullable = false)
	public String getNome() {
		return nome;
	}

    @Column(name = "CPF", nullable = false)
	public String getCpf() {
		return cpf;
	}

    @Column(name = "EMAIL", nullable = false)
	public String getEmail() {
		return email;
	}

    @Column(name = "TELEFONE", nullable = false)
	public String getTelefone() {
		return telefone;
	}

    @Column(name= "DATA_ALOCACAO")
	public Date getDataLocacao() {
		return dataLocacao;
	}

    @Column(name = "DATA_DEVOLUCAO", nullable = false)
	public Date getDataDevolucao() {
		return dataDevolucao;
	}

    @Column(name = "DATA_DEVOLVIDO")
	public Date getDataDevolvido() {
		return dataDevolvido;
	}

    @ManyToMany
    @JoinTable(
            name = "LOCACAO_EXEMPLAR",
            joinColumns = @JoinColumn(name = "LOCACAO_ID"),
            inverseJoinColumns = @JoinColumn(name = "EXEMPLAR_ID")
    )
	public List<Exemplar> getExemplares() {
		return exemplares;
	}

    @Lob
    @Column(name = "QR_CODE", columnDefinition = "LONGTEXT")
	public String getQrCode() {
		return qrCode;
	}

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setDataLocacao(Date dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public void setDataDevolvido(Date dataDevolvido) {
        this.dataDevolvido = dataDevolvido;
    }

    public void setExemplares(List<Exemplar> exemplares) {
        this.exemplares = exemplares;
    }

	public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }
}
