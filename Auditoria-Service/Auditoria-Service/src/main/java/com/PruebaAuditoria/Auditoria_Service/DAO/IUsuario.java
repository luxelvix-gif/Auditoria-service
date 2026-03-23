package com.PruebaAuditoria.Auditoria_Service.DAO;

import com.PruebaAuditoria.Auditoria_Service.JPA.Result;
import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;

public interface IUsuario {

    Result GetAll();

    Result AddUsuario(UsuarioJPA usuarioJPA);

    Result Update(UsuarioJPA usuarioJPA);

    Result SoftDeleteUsuario(int idUsuario);
    
    Result GetAuditoria();
}