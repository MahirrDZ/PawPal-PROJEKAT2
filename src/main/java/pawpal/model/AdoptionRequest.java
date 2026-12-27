package pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class AdoptionRequest {
    @BsonId
    private ObjectId id;
    private ObjectId animalId;
    private ObjectId adopterId;
    private LocalDate requestDate;
    private RequestStatus status;
    private String reason;
    private String notes;

    //Prazni konstruktor
    public AdoptionRequest() {}

    //Konstruktor
    public AdoptionRequest(ObjectId animalId, ObjectId adopterId, LocalDate requestDate,
                           RequestStatus status, String reason, String notes) {
        this.animalId = animalId;
        this.adopterId = adopterId;
        this.requestDate = requestDate;
        this.status = status;
        this.reason = reason;
        this.notes = notes;
    }

    //Getteri i Setteri
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }
    public ObjectId getAnimalId() { return animalId; }
    public void setAnimalId(ObjectId animalId) { this.animalId = animalId;}
    public ObjectId getAdopterId() { return adopterId; }
    public void setAdopterId(ObjectId adopterId) { this.adopterId = adopterId; }
    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return requestDate + " (" + status + ")";
    }
}