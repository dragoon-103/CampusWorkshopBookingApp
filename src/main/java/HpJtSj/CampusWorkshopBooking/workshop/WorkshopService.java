package HpJtSj.CampusWorkshopBooking.workshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
    private final WorkshopRepository workshopRepository;
    public WorkshopService(WorkshopRepository workshopRepository) { this.workshopRepository = workshopRepository; }

    //GET /workshops
    public List<WorkshopResponse> findAll() {
        return workshopRepository.findAll().stream()
                .map(WorkshopResponse::from)
                .toList();
    }
    //GET /workshops/{id}
    public WorkshopResponse findById(long id) {
        return workshopRepository.findById(id)
                .map(WorkshopResponse::from)
                .orElse(null);
    }
    //GET /workshops?category=career
    public List<WorkshopResponse> findByCategory(String category) {
        return workshopRepository.findByCategoryContainingIgnoreCaseOrderByIdAsc(category).stream()
                .map(WorkshopResponse::from)
                .toList();
    }
    //the Additional requiremetns for 3 member group
    //GET /workshops/search?title=python
    public List<WorkshopResponse> findByTitle(String title) {
        return workshopRepository.findByTitleContainingIgnoreCaseOrderByIdAsc(title).stream()
                .map(WorkshopResponse::from)
                .toList();
    }
    //GET /workshops/by-presenter?presenter=James%20Wils
    public List<WorkshopResponse> findByPresenter(String presenter) {
        return workshopRepository.findByPresenterContainingIgnoreCaseOrderByIdAsc(presenter).stream()
                .map(WorkshopResponse::from)
                .toList();
    }
    //POST Create new workshop at /workshops
    @Transactional
    public WorkshopResponse add(WorkshopRequest request) {
        //if (WorkshopRepository.existsByTitleIgnoreCaseAndPresenterIgnoreCase(request.title(), request.presenter()))
        //{
        //    throw new DuplicateWorkshopException(request.title(),  request.presenter());
        //}
        Workshop workshop = new Workshop(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity());
        return WorkshopResponse.from(workshopRepository.save(workshop));
    }
    //PUT Update workshop by ID at /workshops/{id}
    @Transactional
    public WorkshopResponse update(long id, WorkshopRequest request){
        Workshop workshop = workshopRepository.findById(id).orElse(null); //orElseThrow(() -> new WorkshopNotFoundException(id));
        //if (workshopRepository.existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(request.title(), request.presenter(), id)){
        //    throw new DuplicateWorkshopException(request.title(),   request.presenter());
        //}
        if (workshop == null){
            return null;
        }
        workshop.changeDetails(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity());
        return WorkshopResponse.from(workshop);
    };
    //DELETE /workshops/{id}
    @Transactional
    public boolean delete(long id){
        Workshop workshop = workshopRepository.findById(id).orElse(null); //orElseThrow(() -> new WorkshopNotFoundException(id));
        //if (!workshopRepository.existsById(id)){
        //    throw new WorkshopNotFoundException(id);
        //}
        if (workshop == null){
            return false;
        }
        workshopRepository.deleteById(id);
        return true;
    }
}