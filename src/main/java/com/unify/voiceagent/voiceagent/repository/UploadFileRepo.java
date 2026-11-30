package com.unify.voiceagent.voiceagent.repository;

import com.unify.voiceagent.voiceagent.entity.StoredFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UploadFileRepo extends JpaRepository<StoredFile, Long> {


}
