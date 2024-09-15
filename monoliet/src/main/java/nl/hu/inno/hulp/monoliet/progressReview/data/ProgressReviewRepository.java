package nl.hu.inno.hulp.monoliet.progressReview.data;

import nl.hu.inno.hulp.monoliet.progressReview.domain.ProgressReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgressReviewRepository extends JpaRepository<ProgressReview, Long> {
    List<ProgressReview> getProgressReviewsByInternship(Long internship);
}
