package HpJtSj.CampusWorkshopBooking.booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    //Custom query info to get the info we want exactally
    @Query("SELECT b FROM Booking b JOIN FETCH b.workshop w WHERE b.student.id = :studentId ORDER BY w.startTime ASC")
    List<Booking> findByStudentIdOrderByWorkshopStartTimeAsc(@Param("studentId") Long studentId);

   
    @Query("SELECT b FROM Booking b JOIN FETCH b.student s WHERE b.workshop.id = :workshopId ORDER BY b.bookedAt ASC")
    List<Booking> findByWorkshopIdOrderByBookedAtAsc(@Param("workshopId") Long workshopId);

  
    int countByWorkshopId(Long workshopId);

   
    boolean existsByStudentIdAndWorkshopId(Long studentId, Long workshopId);

    
    Optional<Booking> findByIdAndStudentId(Long id, Long studentId);
}
