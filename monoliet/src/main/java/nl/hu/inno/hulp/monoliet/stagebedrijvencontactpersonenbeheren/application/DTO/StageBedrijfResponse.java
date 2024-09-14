package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO;

public class StageBedrijfResponse {
    private Long id;
    private String name;

    public StageBedrijfResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
