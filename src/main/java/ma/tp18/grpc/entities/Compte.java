package ma.tp18.grpc.entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Compte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private float solde;
    @Temporal(TemporalType.DATE)
    private Date dateCreation;
    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    public Compte() { }
    public Compte(Long id, float solde, Date dateCreation, TypeCompte type) {
        this.id = id; this.solde = solde; this.dateCreation = dateCreation; this.type = type;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public float getSolde() { return solde; }
    public void setSolde(float solde) { this.solde = solde; }
    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date d) { this.dateCreation = d; }
    public TypeCompte getType() { return type; }
    public void setType(TypeCompte type) { this.type = type; }
}
