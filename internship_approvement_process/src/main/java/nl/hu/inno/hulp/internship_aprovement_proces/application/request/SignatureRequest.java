package nl.hu.inno.hulp.internship_aprovement_proces.application.request;

public record SignatureRequest(
        String signerType,
        Long signerId
) {
}
