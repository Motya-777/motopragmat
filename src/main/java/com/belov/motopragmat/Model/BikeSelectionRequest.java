package com.belov.motopragmat.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "bike_selection_requests")
public class BikeSelectionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String desiredBike;

    private int budget;

    private String bikeType;

    @Column(columnDefinition = "TEXT")
    private String preferences;

    // Геттеры и сеттеры

    public String getDesiredBike() {
        return desiredBike;
    }

    public void setDesiredBike(String desiredBike) {
        this.desiredBike = desiredBike;
    }

    public int getBudget() {
        return budget;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }

    public String getBikeType() {
        return bikeType;
    }

    public void setBikeType(String bikeType) {
        this.bikeType = bikeType;
    }

    public String getPreferences() {
        return preferences;
    }

    public void setPreferences(String preferences) {
        this.preferences = preferences;
    }
}

