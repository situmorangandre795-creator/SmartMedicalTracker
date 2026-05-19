package com.Andre.SmartMedicalTracker;

import java.io.Serializable;

public class MedicalRecordModel implements Serializable {
    private String patientName;
    private String heartRate;
    private String bloodPressure;

    public MedicalRecordModel(String patientName, String heartRate, String bloodPressure) {
        this.patientName = patientName;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
    }

    public String getPatientName() { return patientName; }
    public String getHeartRate() { return heartRate; }
    public String getBloodPressure() { return bloodPressure; }
}