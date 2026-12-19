package com.example.banque;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service public class CompteService {
 private final CompteRepository repo;
 public CompteService(CompteRepository repo){this.repo=repo;}
 public Compte get(long id){return repo.findById(id).orElseThrow(()->new java.util.NoSuchElementException());}
 @Transactional public Compte create(double solde,String type){
  Compte c=new Compte();c.solde=BigDecimal.valueOf(solde);c.type=type;return repo.save(c);
 }
 @Transactional public Compte update(long id,double solde){
  Compte c=get(id);c.solde=BigDecimal.valueOf(solde);return repo.save(c);
 }
}

