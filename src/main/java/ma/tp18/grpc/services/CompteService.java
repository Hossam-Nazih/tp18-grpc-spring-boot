package ma.tp18.grpc.services;

import ma.tp18.grpc.entities.Compte;
import ma.tp18.grpc.entities.TypeCompte;
import ma.tp18.grpc.repositories.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CompteService {
    private final CompteRepository repo;

    public CompteService(CompteRepository repo) { this.repo = repo; }

    public List<Compte> findAll() { return repo.findAll(); }
    public Compte findById(Long id) { return repo.findById(id).orElse(null); }
    public Compte save(float solde, TypeCompte type) { return repo.save(new Compte(null, solde, new Date(), type)); }
}
