package com.itsMicah.app.repositories;

        import com.itsMicah.app.domain.Post;
        import org.springframework.data.domain.Page;
        import org.springframework.data.domain.Pageable;
        import org.springframework.data.repository.PagingAndSortingRepository;

public interface PostRepository extends PagingAndSortingRepository<Post, Long> {
    Post findById(long id);
    Page<Post> findAll(Pageable pageable);

    void deleteById(long id);
}