package ma.tp18.grpc.services;

import io.grpc.stub.StreamObserver;
import ma.tp18.grpc.entities.Compte;
import ma.tp18.grpc.stubs.*;
import net.devh.boot.grpc.server.service.GrpcService;

import java.text.SimpleDateFormat;
import java.util.List;

@GrpcService
public class CompteGrpcService extends CompteServiceGrpc.CompteServiceImplBase {
    private final CompteService service;

    public CompteGrpcService(CompteService service) { this.service = service; }

    private static ma.tp18.grpc.stubs.Compte toGrpc(Compte c) {
        return ma.tp18.grpc.stubs.Compte.newBuilder()
                .setId(String.valueOf(c.getId()))
                .setSolde(c.getSolde())
                .setDateCreation(new SimpleDateFormat("yyyy-MM-dd").format(c.getDateCreation()))
                .setType(ma.tp18.grpc.stubs.TypeCompte.valueOf(c.getType().name()))
                .build();
    }

    @Override
    public void allComptes(GetAllComptesRequest request, StreamObserver<GetAllComptesResponse> out) {
        GetAllComptesResponse.Builder b = GetAllComptesResponse.newBuilder();
        service.findAll().forEach(c -> b.addComptes(toGrpc(c)));
        out.onNext(b.build());
        out.onCompleted();
    }

    @Override
    public void compteById(GetCompteByIdRequest request, StreamObserver<GetCompteByIdResponse> out) {
        Compte c = service.findById(Long.valueOf(request.getId()));
        if (c == null) {
            out.onError(io.grpc.Status.NOT_FOUND.withDescription("Compte " + request.getId() + " introuvable").asRuntimeException());
            return;
        }
        out.onNext(GetCompteByIdResponse.newBuilder().setCompte(toGrpc(c)).build());
        out.onCompleted();
    }

    @Override
    public void totalSolde(GetTotalSoldeRequest request, StreamObserver<GetTotalSoldeResponse> out) {
        List<Compte> all = service.findAll();
        float sum = 0;
        for (Compte c : all) sum += c.getSolde();
        out.onNext(GetTotalSoldeResponse.newBuilder().setCount(all.size()).setSum(sum)
                .setAverage(all.isEmpty() ? 0 : sum / all.size()).build());
        out.onCompleted();
    }

    @Override
    public void saveCompte(SaveCompteRequest request, StreamObserver<SaveCompteResponse> out) {
        CompteRequest r = request.getCompte();
        Compte c = service.save(r.getSolde(), ma.tp18.grpc.entities.TypeCompte.valueOf(r.getType().name()));
        out.onNext(SaveCompteResponse.newBuilder().setCompte(toGrpc(c)).build());
        out.onCompleted();
    }
}
