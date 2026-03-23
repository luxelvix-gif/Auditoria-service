package com.PruebaAuditoria.Auditoria_Service.DAO;

import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioRepository extends JpaRepository<UsuarioJPA, Integer>{
    
    UsuarioJPA findByCorreo(String correo);
}