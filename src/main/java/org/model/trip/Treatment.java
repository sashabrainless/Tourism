package org.model.trip;

import org.model.food.Food;
import org.model.transport.Transport;

import java.util.List;

public class Treatment extends Trip {
    String diagnosis, hospital;

    public Treatment(String name, String description, String startDate, String endDate, int days, float totalPricePerPerson, Transport transport, List<Food> food, String diagnosis, String hospital) {
        super(name, description, startDate, endDate, days, totalPricePerPerson, transport, food);
        this.diagnosis = diagnosis;
        this.hospital = hospital;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setHospital(String hospital) {
        this.hospital = hospital;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getHospital() {
        return hospital;
    }
}
