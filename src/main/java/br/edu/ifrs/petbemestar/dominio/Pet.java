package br.edu.ifrs.petbemestar.dominio;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
public class Pet{
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    @NotBlank(message = "Informe o nome do pet.")
	private String nome;
	
	@NotNull(message = "Informe o tipo.")
	@Enumerated(EnumType.STRING)
	private TipoPet tipoPet;
	
	@NotNull(message = "Informe o tamanho.")
	@Enumerated(EnumType.STRING)
	private Tamanho tamanho;
	
	@NotNull(message = "Informe o cliente.")
	@ManyToOne
	private Cliente cliente;
	
	@OneToMany(mappedBy = "pet")
	private List<Agendamento> agendamentos;
	
	
	public Pet(){
	}
	
	public Pet(String nome , Cliente cliente , TipoPet tipoPet ,Tamanho tamanho) {
		this.nome= nome;
		this.cliente = cliente;
		this.tipoPet = tipoPet;
		this.tamanho = tamanho;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	
	public Cliente getCliente() {
	    return cliente;
	}

	public void setCliente(Cliente cliente) {
	    this.cliente = cliente;
	}
	
	public Long getId() {
	    return id;
	}

	public void setId(Long id) {
	    this.id = id;
	}
	
	public TipoPet getTipoPet() {
	    return tipoPet;
	}

	public void setTipoPet(TipoPet tipoPet) {
	    this.tipoPet = tipoPet;
	}
	
	public Tamanho getTamanho() {
	    return tamanho;
	}

	public void setTamanho(Tamanho tamanho) {
	    this.tamanho = tamanho;
	}
	
}
