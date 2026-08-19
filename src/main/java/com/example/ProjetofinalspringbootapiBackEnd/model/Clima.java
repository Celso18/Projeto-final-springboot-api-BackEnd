package com.example.ProjetofinalspringbootapiBackEnd.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "climas")
public class Clima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A cidade é obrigatória")
    private String cidade;

    @NotBlank(message = "O país é obrigatório")
    private String pais;

    @NotNull(message = "A latitude é obrigatória")
    private Double latitude;

    @NotNull(message = "A longitude é obrigatória")
    private Double longitude;

    @NotNull(message = "A temperatura é obrigatória")
    private Double temperature; // Corrigido para bater com a imagem anterior

    @NotNull(message = "A velocidade do vento é obrigatória")
    private Double velocidadeVento;

    @NotNull(message = "A precipitação é obrigatória")
    private Double precipitacao;

    private LocalDateTime dataConsulta;

    @PrePersist
    public void antesDeSalvar() {
        if (dataConsulta == null) {
            dataConsulta = LocalDateTime.now();
        }
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCidade() { return cidade; }
    public void setCidade(String city) { this.cidade = city; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public Double getTemperatura() { return temperature; }
    public void setTemperatura(Double temperature) { this.temperature = temperature; }
    public Double getVelocidadeVento() { return velocidadeVento; }
    public void setVelocidadeVento(Double velocidadeVento) { this.velocidadeVento = velocidadeVento; }
    public Double getPrecipitacao() { return precipitacao; }
    public void setPrecipitacao(Double precipitacao) { this.precipitacao = precipitacao; }
    public LocalDateTime getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(LocalDateTime dataConsulta) { this.dataConsulta = dataConsulta; }
}
