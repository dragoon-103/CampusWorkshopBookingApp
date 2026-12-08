package HpJtSj.CampusWorkshopBooking.workshop;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {

    
    List<Workshop> findByStartTimeAfterOrderByStartTimeAsc(LocalDateTime now);

    
    List<Workshop> findAllByOrderByStartTimeAsc();

    
    @Query("SELECT w FROM Workshop w WHERE w.startTime > :now " +
           "AND (:category IS NULL OR :category = '' OR LOWER(w.category) = LOWER(:category)) " +
           "AND (:presenter IS NULL OR :presenter = '' OR LOWER(w.presenter) = LOWER(:presenter)) " +
           "AND (:title IS NULL OR :title = '' OR LOWER(w.title) LIKE LOWER(CONCAT('%', :title, '%'))) " +
           "ORDER BY w.startTime ASC")
    List<Workshop> findFilteredUpcomingWorkshops(
            @Param("now") LocalDateTime now,
            @Param("category") String category,
            @Param("presenter") String presenter,
            @Param("title") String title
    );

   
    @Query("SELECT DISTINCT w.category FROM Workshop w ORDER BY w.category ASC")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT w.presenter FROM Workshop w ORDER BY w.presenter ASC")
    List<String> findDistinctPresenters();

    
    List<Workshop> findByTitleContainingIgnoreCaseOrderByIdAsc(String title);
    List<Workshop> findByCategoryContainingIgnoreCaseOrderByIdAsc(String category);
    List<Workshop> findByPresenterContainingIgnoreCaseOrderByIdAsc(String presenter);
    boolean existsByTitleIgnoreCaseAndPresenterIgnoreCase(String title, String presenter);
    boolean existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(String title, String presenter, Long id);
}
