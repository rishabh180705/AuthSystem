package com.AuthSystem.secureStream.repository;

import com.AuthSystem.secureStream.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUserName(String Username);
}
