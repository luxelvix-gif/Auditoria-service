package com.PruebaAuditoria.Auditoria_Service.JPA;
    
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tipoevento")
public class TipoEventoJPA {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtipoevento")
    private int IdTipoEvento;
    
    @Column(name = "evento")
    private String Evento;

    public int getIdTipoEvento() {
        return IdTipoEvento;
    }

    public void setIdTipoEvento(int IdTipoEvento) {
        this.IdTipoEvento = IdTipoEvento;
    }

    public String getEvento() {
        return Evento;
    }

    public void setEvento(String Evento) {
        this.Evento = Evento;
    }
    
    
}