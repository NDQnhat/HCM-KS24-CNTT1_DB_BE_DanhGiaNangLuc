package vn.rikkei.cinemabox.showtime;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.rikkei.cinemabox.movie.ShowtimeResponse;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {

    @Query("""
            SELECT new vn.rikkei.cinemabox.movie.ShowtimeResponse(
                s.id, r.name, s.startTime, s.price, s.availableSeats)
            FROM Showtime s
            JOIN s.room r
            WHERE s.movie.id = :movieId
            ORDER BY s.startTime ASC
            """)
    List<ShowtimeResponse> findResponsesByMovieId(@Param("movieId") Long movieId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Showtime s WHERE s.id = :id")
    Optional<Showtime> findByIdForUpdate(@Param("id") Long id);
}
