package nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_value_object;

import java.util.Objects;

public class ProposalDescription {
    private final String descriptionValue;

    public ProposalDescription(String descriptionValue) {
        if (descriptionValue == null || descriptionValue.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        if (descriptionValue.length() > 500) {
            throw new IllegalArgumentException("Description cannot exceed 500 characters");
        }
        this.descriptionValue = descriptionValue.trim();
    }

    public String getDescriptionValue() {
        return descriptionValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProposalDescription that = (ProposalDescription) o;
        return Objects.equals(descriptionValue, that.descriptionValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(descriptionValue);
    }

    @Override
    public String toString() {
        return descriptionValue;
    }
}
