package com.PruebaAuditoria.Auditoria_Service.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;

@Entity
@Table(name = "eventoauditoria")
public class EventoAuditoriaJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idauditoria")
    private Integer IdAuditoria;

    @ManyToOne
    @JoinColumn(name = "idtipoevento")
    private TipoEventoJPA TipoEventoJPA;

    @ManyToOne
    @JoinColumn(name = "idusuario")
    private UsuarioJPA usuarioJPA;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "registro")
    private Date Registro;

    @Column(name = "descripcion")
    private String Descripcion;

    @PrePersist
    public void prePersist() {
        this.Registro = new Date();
    }

    public Integer getIdAuditoria() {
        return IdAuditoria;
    }

    public void setIdAuditoria(Integer IdAuditoria) {
        this.IdAuditoria = IdAuditoria;
    }

    public Date getRegistro() {
        return Registro;
    }

    public void setRegistro(Date Registro) {
        this.Registro = Registro;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public TipoEventoJPA getTipoEventoJPA() {
        return TipoEventoJPA;
    }

    public void setTipoEventoJPA(TipoEventoJPA TipoEventoJPA) {
        this.TipoEventoJPA = TipoEventoJPA;
    }

    public UsuarioJPA getUsuarioJPA() {
        return usuarioJPA;
    }

    public void setUsuarioJPA(UsuarioJPA usuarioJPA) {
        this.usuarioJPA = usuarioJPA;
    }

}