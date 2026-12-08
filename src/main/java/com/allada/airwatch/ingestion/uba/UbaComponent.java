package com.allada.airwatch.ingestion.uba;

public enum UbaComponent {
    PM10(1),
    O3(3),
    NO2(5),
    PM2_5(9);

    private final int ubaId;

    UbaComponent(int ubaId) {
        this.ubaId = ubaId;
    }

    public int ubaId(){
        return ubaId;
    }

    public String unit(){
        return "µg/m³";
    }

}
