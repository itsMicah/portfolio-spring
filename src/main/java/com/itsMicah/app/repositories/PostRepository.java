package com.itsMicah.app.repositories;

        import com.itsMicah.app.domain.Post;
        import org.springframework.data.domain.Page;
        import org.springframework.data.domain.Pageable;
        import org.springframework.data.repository.PagingAndSortingRepository;

        import java.util.Optional;

public interface PostRepository extends PagingAndSortingRepository<Post, Long> {
    Optional<Post> findById(Long id);
    Page<Post> findAll(Pageable pageable);

    void deleteById(Long id);
}