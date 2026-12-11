package ma.tp18.grpc.repositories;

import ma.tp18.grpc.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> { }
