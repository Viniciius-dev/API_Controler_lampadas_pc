package org.example.api_controler_lampadas_pc.ENTITIS;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.api_controler_lampadas_pc.ENUNS.Status;
import org.example.api_controler_lampadas_pc.ENUNS.Tipo;

@Entity
@Table(name = "tb_Dispositivos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Dispositivos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Enumerated(EnumType.STRING)
    private Tipo tipo;
    @Enumerated(EnumType.STRING)
    private Status status;
}
