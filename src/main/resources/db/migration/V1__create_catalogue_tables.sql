CREATE TABLE media_titles (
                              id VARCHAR(36) PRIMARY KEY,
                              title VARCHAR(200) NOT NULL UNIQUE,
                              synopsis TEXT NOT NULL,
                              release_year INT NOT NULL,
                              media_type VARCHAR(20) NOT NULL,
                              publish_status VARCHAR(20) NOT NULL,
                              media_asset_id VARCHAR(64) NOT NULL,
                              cast_members TEXT,
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
CREATE TABLE genres (
                        id VARCHAR(36) PRIMARY KEY,
                        name VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE media_title_genres (
                                    media_title_id VARCHAR(36) NOT NULL,
                                    genre_id VARCHAR(36) NOT NULL,
                                    PRIMARY KEY (media_title_id, genre_id),
                                    CONSTRAINT fk_mtg_media FOREIGN KEY (media_title_id)
                                        REFERENCES media_titles (id) ON DELETE CASCADE,
                                    CONSTRAINT fk_mtg_genre FOREIGN KEY (genre_id)
                                        REFERENCES genres (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
CREATE TABLE episodes (
                          id VARCHAR(36) PRIMARY KEY,
                          media_title_id VARCHAR(36) NOT NULL,
                          season_number INT NOT NULL,
                          episode_number INT NOT NULL,
                          episode_title VARCHAR(200) NOT NULL,
                          media_asset_id VARCHAR(64) NOT NULL,
                          CONSTRAINT fk_episode_title FOREIGN KEY (media_title_id)
                              REFERENCES media_titles (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
