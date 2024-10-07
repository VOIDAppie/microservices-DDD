package nl.hu.inno.hulp.application.DTO.responses;

public class InternshipCompanyResponse {
    private Long id;
    private String name;

    public InternshipCompanyResponse(Long id, String name) {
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
