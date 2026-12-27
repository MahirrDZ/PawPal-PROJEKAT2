package pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.time.LocalTime;

public class Shift {
    @BsonId
    private ObjectId id;
    private ObjectId userId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    private String description;

    //Prazni konstruktor
    public Shift() {}

    //Konstruktor
    public Shift(ObjectId userId, LocalDate date, LocalTime startTime, LocalTime endTime, String description) {
        this.userId = userId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
    }

    //Getteri i Setteri
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }
    public ObjectId getUserId() { return userId; }
    public void setUserId(ObjectId userId) { this.userId = userId;}
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime;}
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

}
