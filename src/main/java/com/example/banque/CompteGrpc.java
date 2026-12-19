package com.example.banque;
import com.example.grpc.*;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.NoSuchElementException;
@GrpcService public class CompteGrpc extends CompteServiceGrpc.CompteServiceImplBase {
 private final CompteService service;
 public CompteGrpc(CompteService service){this.service=service;}
 private CompteResponse response(Compte c){
  return CompteResponse.newBuilder().setId(c.id).setSolde(c.solde.doubleValue()).setType(c.type).setDateCreation(c.dateCreation.toString()).build();
 }
 public void getCompte(CompteId r,StreamObserver<CompteResponse> o){
  try{o.onNext(response(service.get(r.getId())));o.onCompleted();}
  catch(NoSuchElementException e){o.onError(Status.NOT_FOUND.asRuntimeException());}
 }
 public void createCompte(CreateCompteRequest r,StreamObserver<CompteResponse> o){
  o.onNext(response(service.create(r.getSolde(),r.getType())));o.onCompleted();
 }
 public void updateCompte(UpdateCompteRequest r,StreamObserver<CompteResponse> o){
  try{o.onNext(response(service.update(r.getId(),r.getSolde())));o.onCompleted();}
  catch(NoSuchElementException e){o.onError(Status.NOT_FOUND.asRuntimeException());}
 }
}

