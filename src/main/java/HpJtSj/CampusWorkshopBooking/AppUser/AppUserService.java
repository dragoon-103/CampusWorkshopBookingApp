package HpJtSj.CampusWorkshopBooking.AppUser;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AppUserService {
    private final AppUserRepository appUserRepository;
    public AppUserService(AppUserRepository appUserRepository) { this.appUserRepository = appUserRepository; }

    //GET /workshops
    public List<AppUserResponse> findAll() {
        return appUserRepository.findAll().stream()
                .map(AppUserResponse::from)
                .toList();
    }
    //GET /workshops/{id}
    public AppUserResponse findById(long id) {
        return appUserRepository.findById(id)
                .map(AppUserResponse::from)
                .orElse(null);
    }
    //GET /workshops?category=career
    public List<AppUserResponse> findByCategory(String category) {
        return appUserRepository.findByEmailContainingIgnoreCaseOrderByIdAsc(category).stream()
                .map(AppUserResponse::from)
                .toList();
    }
    //the Additional requiremetns for 3 member group
    //GET /workshops/search?title=python
    public List<AppUserResponse> findByTitle(String title) {
        return appUserRepository.findByFullNameContainingIgnoreCaseOrderByIdAsc(title).stream()
                .map(AppUserResponse::from)
                .toList();
    }
    //GET /workshops/by-presenter?presenter=James%20Wils
    public List<AppUserResponse> findByPresenter(String presenter) {
        return appUserRepository.findByRoleContainingIgnoreCaseOrderByIdAsc(presenter).stream()
                .map(AppUserResponse::from)
                .toList();
    }
    //POST Create new workshop at /workshops
    @Transactional
    public AppUserResponse add(AppUserRequest request) {
        //if (WorkshopRepository.existsByTitleIgnoreCaseAndPresenterIgnoreCase(request.title(), request.presenter()))
        //{
        //    throw new DuplicateWorkshopException(request.title(),  request.presenter());
        //}
        Workshop workshop = new Workshop(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity());
        return AppUserResponse.from(appUserRepository.save(workshop));
    }
    //PUT Update workshop by ID at /workshops/{id}
    @Transactional
    public AppUserResponse update(long id, AppUserRequest request){
        Workshop workshop = appUserRepository.findById(id).orElse(null); //orElseThrow(() -> new WorkshopNotFoundException(id));
        //if (workshopRepository.existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(request.title(), request.presenter(), id)){
        //    throw new DuplicateWorkshopException(request.title(),   request.presenter());
        //}
        if (workshop == null){
            return null;
        }
        workshop.changeDetails(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity());
        return AppUserResponse.from(workshop);
    };
    //DELETE /workshops/{id}
    @Transactional
    public boolean delete(long id){
        Workshop workshop = appUserRepository.findById(id).orElse(null); //orElseThrow(() -> new WorkshopNotFoundException(id));
        //if (!workshopRepository.existsById(id)){
        //    throw new WorkshopNotFoundException(id);
        //}
        if (workshop == null){
            return false;
        }
        appUserRepository.deleteById(id);
        return true;
    }
}