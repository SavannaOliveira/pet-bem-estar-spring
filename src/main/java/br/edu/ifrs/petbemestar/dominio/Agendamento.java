package br.edu.ifrs.petbemestar.dominio;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;

@Entity
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Informe a data.")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dataHora;    
    
    @NotNull(message = "Informe o serviço.")
	@Enumerated(EnumType.STRING)
    private Servico servico;
    
    @NotNull(message = "Informe o pet.")
    @ManyToOne
    private Pet pet;
    
    @NotNull(message = "Informe um valor.")
    private BigDecimal valor;
    
    
    private SituacaoAgendamento situacao = SituacaoAgendamento.MARCADO;

    public Agendamento() {
    }

    public Agendamento(LocalDateTime dataHora, Servico servico,Pet pet ,SituacaoAgendamento situacao ,  BigDecimal valor) {
        setDataHora(dataHora);
        this.servico = servico;
        this.pet = pet;
        this.situacao = situacao;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {

        this.dataHora = dataHora;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {

        this.servico = servico;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }
    
    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public SituacaoAgendamento getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoAgendamento situacao) {
     
        this.situacao = situacao;
    }

	public void setCliente(Cliente cliente) {
	
		
	}


};
