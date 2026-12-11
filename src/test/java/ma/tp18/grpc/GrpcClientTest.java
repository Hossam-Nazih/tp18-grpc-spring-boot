package ma.tp18.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import ma.tp18.grpc.stubs.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "grpc.server.port=9091")
class GrpcClientTest {
    @Test
    void appelsGrpc() {
        ManagedChannel ch = ManagedChannelBuilder.forAddress("localhost", 9091).usePlaintext().build();
        CompteServiceGrpc.CompteServiceBlockingStub stub = CompteServiceGrpc.newBlockingStub(ch);

        System.out.println("=== allComptes ===");
        System.out.println(stub.allComptes(GetAllComptesRequest.newBuilder().build()));
        System.out.println("=== compteById(2) ===");
        System.out.println(stub.compteById(GetCompteByIdRequest.newBuilder().setId("2").build()));
        System.out.println("=== totalSolde ===");
        System.out.println(stub.totalSolde(GetTotalSoldeRequest.newBuilder().build()));
        System.out.println("=== saveCompte ===");
        System.out.println(stub.saveCompte(SaveCompteRequest.newBuilder().setCompte(
                CompteRequest.newBuilder().setSolde(999).setDateCreation("2026-12-11").setType(TypeCompte.EPARGNE)).build()));
        ch.shutdownNow();
    }
}
