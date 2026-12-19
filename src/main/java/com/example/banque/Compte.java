package com.example.banque;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity public class Compte {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public BigDecimal solde;
 public String type;
 public LocalDate dateCreation=LocalDate.now();
}

