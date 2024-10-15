package nl.hu.inno.hulp.data.cache;

import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyStudentRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class CachedStudentRepository implements ReadOnlyStudentRepository {


}
