package org.example.api_controler_lampadas_pc.APPLICATION;

import org.example.api_controler_lampadas_pc.ENTITIS.Comando;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comandos")
public class Controller {

    @PostMapping("/enviar")
    public ResponseEntity<String> enviarComando(@RequestBody Comando comando) {
        if(comando.getComando() == null) {
            return ResponseEntity.badRequest().body(" ERRO: Comando do dispositivo n informando");
        }
        return ResponseEntity.ok("Comando enviado com sucesso");
    }

    @GetMapping("/pendentes/{idDispositivo}")
    public ResponseEntity<Comando> pendentes(@PathVariable Long idDispositivo) {
        if(idDispositivo == null) {
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok().build();
    }
}
