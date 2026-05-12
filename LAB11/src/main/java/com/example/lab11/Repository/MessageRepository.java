package com.example.lab11.Repository;

import com.example.lab11.Model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Integer> {
    Message findMessageById(Integer id);

    @Query("select m from Message m where m.senderId = ?1")
    List<Message> findMessagesBySenderId(Integer senderId);

    @Query("select m from Message m where m.receiverId = ?1")
    List<Message> findMessagesByReceiverId(Integer receiverId);

    @Query("select m from Message m where m.sentAt > ?1")
    List<Message> findMessagesAfterDate(LocalDateTime date);

    @Query("select m from Message m where m.sentAt < ?1")
    List<Message> findMessagesBeforeDate(LocalDateTime date);

    @Query("select m from Message m where m.sentAt between ?1 and ?2")
    List<Message> findMessagesBetweenDates(LocalDateTime date1, LocalDateTime date2);

    @Query("select m from Message m where (m.senderId = ?1 and m.receiverId = ?2) or (m.senderId = ?2 and m.receiverId = ?1) order by m.sentAt asc")
    List<Message> findMessagesBySenderIdAndReceiverId(Integer userId1, Integer userId2);
}
