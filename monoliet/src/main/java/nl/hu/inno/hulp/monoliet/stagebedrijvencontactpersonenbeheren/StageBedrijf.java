package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren;

import java.util.List;

public class StageBedrijf {
    private String name;
    private Adress adress;
    private ContactPersoon contactPersoon;
    private List<Stage> stage;

    public StageBedrijf(String name, Adress adress, ContactPersoon contactPersoon, List<Stage> stage) {
        this.name = name;
        this.adress = adress;
        this.contactPersoon = contactPersoon;
        this.stage = stage;
    }
}
