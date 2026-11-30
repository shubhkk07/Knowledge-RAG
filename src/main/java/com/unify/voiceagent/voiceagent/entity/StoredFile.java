package com.unify.voiceagent.voiceagent.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name="uploaded_file")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class StoredFile extends BaseEntity{

    @Column(name="file_name")
    private String fileName;

    @Column(name="storage_path")
    private String storagePath;

    @ManyToOne
    @JoinColumn(name="user_id")
    private Users user;

}
