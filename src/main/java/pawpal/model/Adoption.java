package pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Adoption {
    @BsonId
    private ObjectId id;
    private ObjectId animalId;
    private ObjectId adopterId;
    private ObjectId requestId;
    private LocalDate adoptionDate;
    private String notes;

    //Prazni konstruktor
    public Adoption() {}

    //Konstruktor
    public Adoption(ObjectId animalId, ObjectId adopterId, ObjectId requestId, LocalDate adoptionDate, String notes) {
        this.animalId = animalId;
        this.adopterId = adopterId;
        this.requestId = requestId;
        this.adoptionDate = adoptionDate;
        this.notes = notes;
    }

    //Getteri i Setteri
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }
    public ObjectId getAnimalId() { return animalId; }
    public void setAnimalId(ObjectId animalId) { this.animalId = animalId; }
    public ObjectId getAdopterId() { return adopterId; }
    public void setAdopterId(ObjectId adopterId) { this.adopterId = adopterId; }
    public ObjectId getRequestId() { return requestId; }
    public void setRequestId(ObjectId requestId) { this.requestId = requestId; }
    public LocalDate getAdoptionDate() { return adoptionDate; }
    public void setAdoptionDate(LocalDate adoptionDate) { this.adoptionDate = adoptionDate; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return "Udomljenje - " + adoptionDate;
    }
}
