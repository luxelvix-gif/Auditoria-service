package com.PruebaAuditoria.Auditoria_Service.RestController;

import com.PruebaAuditoria.Auditoria_Service.JPA.Result;
import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;
import com.PruebaAuditoria.Auditoria_Service.Service.UsuarioService;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioRestController {

    @Autowired
    private UsuarioService usuarioService;

    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping()
    public ResponseEntity<Result> getAllUsuarios() {
        Result result = new Result();
        try {
            result = usuarioService.GetAll();

            if (result.objects == null || result.objects.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
            }
            return ResponseEntity.ok(result);
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }

    @PostMapping("/add")
    public ResponseEntity Add(@RequestBody UsuarioJPA usuarioJPA) {
        Result result = new Result();
        try {
            result = usuarioService.addusers(usuarioJPA);
            result.Status = 200;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.Status = 400;
        }
        return ResponseEntity.status(result.Status).body(result);
    }

    @PutMapping("/update")
    public ResponseEntity<Result> updateUsuario(@RequestBody UsuarioJPA usuarioJPA) {
        Result result = new Result();
        try {
            result = usuarioService.update(usuarioJPA);
            if (result.correct) {
                result.Status = 200;
            } else {
                result.Status = 400;
            }
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.Status = 500;
        }
        return ResponseEntity.status(result.Status).body(result);
    }

    @PutMapping("/delete/{idUsuario}")
    public ResponseEntity softDelete(@PathVariable int idUsuario) {
        Result result = new Result();
        try {
            result = usuarioService.softDelete(idUsuario);
            result.Status = result.correct ? 200 : 400;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.Status = 500;
        }
        return ResponseEntity.status(result.Status).body(result);
    }

    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportarCSV() {
        try {
            List<UsuarioJPA> usuarios = usuarioService.obtenerUsuarios();
            String csv = usuarioService.exportarUsuariosCSV(usuarios);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=usuarios.csv")
                    .contentType(MediaType.parseMediaType("text/csv"))
                    .body(csv.getBytes(StandardCharsets.UTF_8));

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportarPDF() {
        try {
            List<UsuarioJPA> usuarios = usuarioService.obtenerUsuarios();
            byte[] pdf = usuarioService.exportarUsuariosPDF(usuarios);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=usuarios.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/auditoria")
    public ResponseEntity<Result> GetAuditoria() {
        Result result = new Result();
        try {
            result = usuarioService.auditoria();
            if (result.objects == null || result.objects.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
            }
            return ResponseEntity.ok(result);
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }
}
