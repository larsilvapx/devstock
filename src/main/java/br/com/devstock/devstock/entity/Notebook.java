package br.com.devstock.devstock.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "notebook")
public class Notebook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patrimonio", length = 50)
    private String patrimonio;

    @Column(name = "serial_number", nullable = false, unique = true, length = 100)
    private String serialNumber;

    @Column(name = "marca", nullable = false, length = 50)
    private String marca;

    @Column(name = "modelo", nullable = false, length = 50)
    private String modelo;

    @Column(name = "processador", nullable = false, length = 50)
    private String processador;

    @Column(name = "memoria_ram", nullable = false, length = 50)
    private String memoriaRam;

    @Column(name = "armazenamento", nullable = false, length = 50)
    private String armazenamento;

    @Column(name = "sistema_operacional", nullable = false, length = 50)
    private String sistemaOperacional;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "data_ultima_comunicacao")
    private LocalDate dataUltimaComunicacao;

    @Column(name = "data_aquisicao")
    private LocalDate dataAquisicao;

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public Notebook() {

    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }


    public String getArmazenamento() {
        return armazenamento;
    }

    public void setArmazenamento(String armazenamento) {
        this.armazenamento = armazenamento;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDataUltimaComunicacao() {
        return dataUltimaComunicacao;
    }

    public void setDataUltimaComunicacao(LocalDate dataUltimaComunicacao) {
        this.dataUltimaComunicacao = dataUltimaComunicacao;
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(String memoriaRam) {
        this.memoriaRam = memoriaRam;
    }
}
