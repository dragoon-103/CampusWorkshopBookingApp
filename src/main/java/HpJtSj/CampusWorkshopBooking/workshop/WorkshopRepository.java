package HpJtSj.CampusWorkshopBooking.workshop;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
    //interface includes these inherited methods for CRUD operations
    //save(Workshop): returns saved entity with its ID, INSERT or UPDATE SQL equivilance
    //findById(id): Returns Optional<Workshop>, empty if no row. SQL Equivilant SELECT ... WHERE id = ?
    //findAll(),findAll(sort): Returns List<Workshop>, SQL Equivilant, SELECT ... (with ORDER BY)
    //findAll(Pageable): Returns Page<Workshop>, one page plus the total count, SQL Equiv, SELECT ... LIMIT ? OFFSET? and SELECT count(*)
    //existsById(id): Returns boolean, long, SQL Equiv, SELECT count(*) or similar
    //deleteById(id),delete(Workshop): Returns nothing, SQL Equiv SELECT, then DELETE
    //saveAll(...),findAllById(...): Returns Lists, SQL Equiv are batches of the above

    //SEARCH by Title
    List<Workshop> findByTitleContainingIgnoreCaseOrderByIdAsc(String title);
    //SEARCH by Category
    List<Workshop> findByCategoryContainingIgnoreCaseOrderByCategoryDesc(String category);
    //SEARCH by Presenter
    List<Workshop> findByPresenterContainingIgnoreCaseOrderByIdAsc(String category);


    //checks for if this already exists
    boolean existsByTitleIgnoreCaseAndPresenterIgnoreCase(String title, String presenter);
    //same as above but ignoring the ID, for updating
    boolean existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(String title, String presenter, Long Id);
}
