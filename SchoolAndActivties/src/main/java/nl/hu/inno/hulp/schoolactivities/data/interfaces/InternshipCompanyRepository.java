package nl.hu.inno.hulp.schoolactivities.data.interfaces;

import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;

import java.util.List;

public interface InternshipCompanyRepository {

    List<InternshipCompany> getCompaniesForVacancies(List<String> vacancyIds);

    List<InternshipCompany> getAllInternshipCompanies();

}
