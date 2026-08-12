package org.example.api_controler_lampadas_pc.ENTITIS;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.api_controler_lampadas_pc.ENUNS.Comandos;

import java.util.Date;

@Entity
@Table(name = "tb_Comando")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Comando {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Comandos comando;
    private Date dataHora;
    @ManyToOne
    @JoinColumn(name = "dispositivo_id")
    private Dispositivos  dispositivos;

}
