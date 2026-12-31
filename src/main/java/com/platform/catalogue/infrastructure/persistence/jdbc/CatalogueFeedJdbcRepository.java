package com.platform.catalogue.infrastructure.persistence.jdbc;

import com.platform.catalogue.application.dto.TrendingTitleDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class CatalogueFeedJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public CatalogueFeedJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TrendingTitleDto> findPublishedTrending(int limit) {
        String sql = """
                SELECT id, title, release_year, media_type
                FROM media_titles
                WHERE publish_status = 'PUBLISHED'
                ORDER BY created_at DESC
                LIMIT ?
                """;
        return jdbcTemplate.query(sql, (rs, rowNum) -> new TrendingTitleDto(
                rs.getString("id"),
                rs.getString("title"),
                rs.getInt("release_year"),
                rs.getString("media_type")
        ), limit);
    }
}