package nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_value_object;

import java.util.Objects;

public class ProposalTitle {
    private final String titleValue;

    public ProposalTitle(String titleValue) {
        if (titleValue == null || titleValue.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (titleValue.length() > 100) {
            throw new IllegalArgumentException("Title cannot exceed 100 characters");
        }
        this.titleValue = titleValue.trim();
    }

    public String getTitleValue() {
        return titleValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProposalTitle title = (ProposalTitle) o;
        return Objects.equals(titleValue, title.titleValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titleValue);
    }

    @Override
    public String toString() {
        return titleValue;
    }
}
