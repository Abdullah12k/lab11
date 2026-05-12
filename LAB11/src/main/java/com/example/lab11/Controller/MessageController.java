package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Message;
import com.example.lab11.Service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @GetMapping("/get")
    public ResponseEntity<?> getMessages() {
        return ResponseEntity.status(200).body(messageService.getMessages());
    }

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@RequestBody @Valid Message message, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        messageService.sendMessage(message);
        return ResponseEntity.status(200).body(new ApiResponse("message sent successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMessage(@PathVariable Integer id) {
        messageService.deleteMessage(id);
        return ResponseEntity.status(200).body(new ApiResponse("message deleted successfully"));
    }

    @GetMapping("/sender/{senderId}")
    public ResponseEntity<?> getMessagesBySender(@PathVariable Integer senderId) {
        return ResponseEntity.status(200).body(messageService.getMessagesBySender(senderId));
    }

    @GetMapping("/receiver/{receiverId}")
    public ResponseEntity<?> getMessagesByReceiver(@PathVariable Integer receiverId) {
        return ResponseEntity.status(200).body(messageService.getMessagesByReceiver(receiverId));
    }

    @GetMapping("/after/{date}")
    public ResponseEntity<?> getMessagesAfterDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime date) {
        return ResponseEntity.status(200).body(messageService.getMessagesAfterDate(date));
    }

    @GetMapping("/before/{date}")
    public ResponseEntity<?> getMessagesBeforeDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime date) {
        return ResponseEntity.status(200).body(messageService.getMessagesBeforeDate(date));
    }

    @GetMapping("/between/{start}/{end}")
    public ResponseEntity<?> getMessagesBetweenDates(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime start,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime end) {
        return ResponseEntity.status(200).body(messageService.getMessagesBetweenDates(start, end));
    }

    @GetMapping("/messages-between/{userId1}/{userId2}")
    public ResponseEntity<?> getConversation(@PathVariable Integer userId1, @PathVariable Integer userId2) {
        return ResponseEntity.status(200).body(messageService.getMessagesBetweenTwoUsers(userId1, userId2));
    }
}
