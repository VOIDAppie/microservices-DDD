package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternshipCompany;

import java.util.List;

public interface ReadOnlyCompanyRepository {

    List<FakeInternshipCompany> getAllCompanies();

}
