package com.PruebaAuditoria.Auditoria_Service.Service;

import com.PruebaAuditoria.Auditoria_Service.DAO.IUsuarioRepository;
import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsJPAService implements UserDetailsService {

    @Autowired
    private IUsuarioRepository iUsuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo)
            throws UsernameNotFoundException {

        try {
            UsuarioJPA usuario = iUsuarioRepository.findByCorreo(correo);

            if (usuario == null) {
                throw new UsernameNotFoundException("Usuario no existe");
            }

            boolean enabled = usuario.getIsActive() == 1;
            String rolSpring = usuario.getRoljpa().getNombre().toUpperCase();

            return org.springframework.security.core.userdetails.User
                    .withUsername(usuario.getCorreo())
                    .password(usuario.getPassword())
                    .roles(rolSpring)
                    .accountExpired(false)
                    .accountLocked(false)
                    .credentialsExpired(false)
                    .disabled(!enabled)
                    .build();

        } catch (Exception ex) {
            ex.printStackTrace();
            throw new UsernameNotFoundException(
                    ex.getLocalizedMessage(), ex);
        }
    }

}