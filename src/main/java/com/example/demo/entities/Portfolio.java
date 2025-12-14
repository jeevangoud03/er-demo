package com.example.demo.entities;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId;

    @OneToOne
    @JoinColumn(name = "client_id", unique = true)
    private Client client;

    private java.time.LocalDate createdDate;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL)
    private List<Security> securities;

    public Portfolio() {}

    public Portfolio(Long portfolioId, Client client, LocalDate createdDate, List<Security> securities) {
        this.portfolioId = portfolioId;
        this.client = client;
        this.createdDate = createdDate;
        this.securities = securities;
    }

    public Long getPortfolioId() { return portfolioId; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public List<Security> getSecurities() { return securities; }
    public void setSecurities(List<Security> securities) { this.securities = securities; }
}

