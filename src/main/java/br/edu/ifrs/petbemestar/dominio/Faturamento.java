package br.edu.ifrs.petbemestar.dominio;

import java.math.BigDecimal;

public class Faturamento{

    private Integer ano;
    private Integer mes;
    private Long quantidade;
    private BigDecimal total;

    public Faturamento() {
    }

    public Faturamento(Integer ano, Integer mes, Long quantidade, BigDecimal total) {
        this.ano = ano;
        this.mes = mes;
        this.quantidade = quantidade;
        this.total = total ;
    }

    public Integer getAno() { 
    	return ano; 
    }
    
    public void setAno(Integer ano) { 
    	this.ano = ano; 
    }

    public Integer getMes() {
    	return mes; 
    }
    
    public void setMes(Integer mes) {
    	this.mes = mes; 
    }

    public Long getQuantidade() {
    	return quantidade; 
    }
    public void setQuantidade(Long quantidade) { 
    	this.quantidade = quantidade; 
    }

    public BigDecimal getTotal() {
    		return total; 
    		}
    
    public void setTotal(BigDecimal total) { 
    	this.total = total; 
    	}
}
