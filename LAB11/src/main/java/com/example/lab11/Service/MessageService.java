package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Message;
import com.example.lab11.Repository.MessageRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public List<Message> getMessages() {
        return messageRepository.findAll();
    }

    public void sendMessage(Message message) {
        if (userRepository.findUserById(message.getSenderId()) == null) {
            throw new ApiException("sender not found");
        }
        if (userRepository.findUserById(message.getReceiverId()) == null){
            throw new ApiException("receiver not found");
        }
        if (message.getSenderId().equals(message.getReceiverId())) {
            throw new ApiException("you cant send a message to yourself");
        }
        messageRepository.save(message);
    }

    public void deleteMessage(Integer id) {
        Message message = messageRepository.findMessageById(id);
        if (message == null)
            throw new ApiException("message not found");
        messageRepository.delete(message);
    }

    public List<Message> getMessagesBySender(Integer senderId) {
        List<Message> messages = messageRepository.findMessagesBySenderId(senderId);
        if (messages.isEmpty())
            throw new ApiException("no messages found for this sender");
        return messages;
    }

    public List<Message> getMessagesByReceiver(Integer receiverId) {
        List<Message> messages = messageRepository.findMessagesByReceiverId(receiverId);
        if (messages.isEmpty())
            throw new ApiException("no messages found for this receiver");
        return messages;
    }

    public List<Message> getMessagesAfterDate(LocalDateTime date) {
        List<Message> messages = messageRepository.findMessagesAfterDate(date);
        if (messages.isEmpty())
            throw new ApiException("no messages found after this date");
        return messages;
    }

    public List<Message> getMessagesBeforeDate(LocalDateTime date) {
        List<Message> messages = messageRepository.findMessagesBeforeDate(date);
        if (messages.isEmpty())
            throw new ApiException("no messages found before this date");
        return messages;
    }

    public List<Message> getMessagesBetweenDates(LocalDateTime date1, LocalDateTime date2) {
        List<Message> messages = messageRepository.findMessagesBetweenDates(date1, date2);
        if (messages.isEmpty())
            throw new ApiException("no messages found in this date range");
        return messages;
    }

    public List<Message> getMessagesBetweenTwoUsers(Integer userId1, Integer userId2) {
        if (userRepository.findUserById(userId1) == null)
            throw new ApiException("first user not found");
        if (userRepository.findUserById(userId2) == null)
            throw new ApiException("second user not found");
        List<Message> messages = messageRepository.findMessagesBySenderIdAndReceiverId(userId1, userId2);
        if (messages.isEmpty())
            throw new ApiException("no messages found between these two users");
        return messages;
    }
}
