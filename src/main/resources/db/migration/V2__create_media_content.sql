CREATE TABLE media_assets (
                              id VARCHAR(36) PRIMARY KEY,
                              original_file_name VARCHAR(255) NOT NULL,
                              storage_path VARCHAR(500) NOT NULL,
                              codec VARCHAR(50) NOT NULL,
                              duration_seconds INT NOT NULL,
                              status VARCHAR(20) NOT NULL,
                              manifest_url VARCHAR(500),
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE encoding_profiles (
                                   id VARCHAR(36) PRIMARY KEY,
                                   media_asset_id VARCHAR(36) NOT NULL,
                                   resolution VARCHAR(20) NOT NULL,
                                   bitrate_kbps INT NOT NULL,
                                   video_codec VARCHAR(50) NOT NULL,
                                   file_path VARCHAR(500) NOT NULL,
                                   CONSTRAINT fk_profile_asset FOREIGN KEY (media_asset_id)
                                       REFERENCES media_assets (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;