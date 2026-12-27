package pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Animal {
    @BsonId
    private ObjectId id;
    private String name;
    private AnimalType animalType;
    private Integer age;
    private String breed;
    private String gender;
    private Double weight;
    private String size;
    private LocalDate arrivalDate;
    private AdoptionStatus adoptionStatus;
    private String notes;

    //Unikati

    private Boolean trained; // Unikat za psa
    private Boolean litterTrained; // Unikat za macku
    private String earType; //Unikat za zeca
    private Integer aquariumLitres; // Unikat za ribu
    private Double wingspan; // Unikat za pticu
    private String speciesName; //Unikat za ostale

    //Prazan konstruktor
    public Animal() {}

    //Konstruktor
    public Animal(String name, AnimalType animalType, Integer age, String breed, String gender,
                  Double weight, String size, LocalDate arrivalDate, AdoptionStatus adoptionStatus,
                  String notes, Boolean trained, Boolean litterTrained, String earType,
                  Integer aquariumLitres, Double wingspan, String speciesName) {

        this.name = name;
        this.animalType = animalType;
        this.age = age;
        this.breed = breed;
        this.gender = gender;
        this.weight = weight;
        this.size = size;
        this.arrivalDate = arrivalDate;
        this.adoptionStatus = adoptionStatus;
        this.notes = notes;

        this.trained = trained;
        this.litterTrained = litterTrained;
        this.earType = earType;
        this.aquariumLitres = aquariumLitres;
        this.wingspan = wingspan;
        this.speciesName = speciesName;

    }

    //Getteri i Setteri

    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public AnimalType getAnimalType() { return animalType; }
    public void setAnimalType(AnimalType animalType) { this.animalType = animalType; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public LocalDate getArrivalDate() { return arrivalDate; }
    public void setArrivalDate(LocalDate arrivalDate) { this.arrivalDate = arrivalDate; }
    public AdoptionStatus getAdoptionStatus() { return adoptionStatus; }
    public void setAdoptionStatus(AdoptionStatus adoptionStatus) { this.adoptionStatus = adoptionStatus; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    //Getteri i Setteri za unikatne atributi
    public Double getWingspan() { return wingspan; }
    public void setWingspan(Double wingspan) { this.wingspan = wingspan; }
    public Boolean getTrained() { return trained; }
    public void setTrained(Boolean trained) { this.trained = trained; }
    public Boolean getLitterTrained() { return litterTrained; }
    public void setLitterTrained(Boolean litterTrained) { this.litterTrained = litterTrained; }
    public String getEarType() { return earType; }
    public void setEarType(String earType) { this.earType = earType; }
    public Integer getAquariumLitres() { return aquariumLitres; }
    public void setAquariumLitres(Integer aquariumLitres) { this.aquariumLitres = aquariumLitres; }
    public String getSpeciesName() { return speciesName; }
    public void setSpeciesName(String speciesName) { this.speciesName = speciesName; }

    @Override
    public String toString() {
        return name + " (" + animalType + ")";
    }
}
