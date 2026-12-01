package com.trippaw.place;

import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PlaceRepository extends JpaRepository<Place, Long> {

    @Query(value = """
            SELECT * FROM place
            WHERE areacode = :areaCode
              AND (:sigunguCode IS NULL OR sigungucode = :sigunguCode)
              AND (:keyword IS NULL OR LOWER(name) LIKE CONCAT('%', LOWER(:keyword), '%'))
              AND (:contentTypeId IS NULL OR content_type_id = :contentTypeId)
            ORDER BY name ASC, id ASC
            """,
            countQuery = """
            SELECT COUNT(*) FROM place
            WHERE areacode = :areaCode
              AND (:sigunguCode IS NULL OR sigungucode = :sigunguCode)
              AND (:keyword IS NULL OR LOWER(name) LIKE CONCAT('%', LOWER(:keyword), '%'))
              AND (:contentTypeId IS NULL OR content_type_id = :contentTypeId)
            """,
            nativeQuery = true)
    Page<Place> search(
            @Param("areaCode") Integer areaCode,
            @Param("sigunguCode") Integer sigunguCode,
            @Param("keyword") String keyword,
            @Param("contentTypeId") Integer contentTypeId,
            Pageable pageable
    );

    List<Place> findByname(String keyword);

    List<Place> findByAreacode(Integer areacode);

    List<Place> findByContentTypeId(Integer contentTypeId);

    @Query(value = """
        SELECT *
        FROM place
        WHERE content_type_id = :contentTypeId
        ORDER BY RAND()
        LIMIT 1
    """, nativeQuery = true)
    Place findRandomByContentTypeId(@Param("contentTypeId") Integer contentTypeId);

    @Query(value = """
    SELECT *
    FROM place
    WHERE content_type_id = :contentTypeId
        AND id NOT IN (:visitedPlaceIds)
    ORDER BY ST_Distance_Sphere(
        POINT(mapx, mapy),
        POINT(:mapx, :mapy)
    )
    LIMIT 1
    """, nativeQuery = true)
    Place findNearPlaceByContentTypeId(
            @Param("mapx") double mapx,
            @Param("mapy") double mapy,
            @Param(value = "contentTypeId") Integer contentTypeId,
            @Param(value = "visitedPlaceIds") List<Long> visitedPlaceIds
    );

}
