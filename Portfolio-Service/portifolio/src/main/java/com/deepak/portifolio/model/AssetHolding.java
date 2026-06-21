package com.deepak.portifolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "asset_holdings")
public class AssetHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symbol;
    
    private int quantity; 

    @ManyToOne
    @JoinColumn(name = "portfolio_id", referencedColumnName = "id", nullable = false)
    private UserPortfolio portfolio; 
}