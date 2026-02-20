package com.xweche.controller;

import com.xweche.dto.ConversationDto;
import com.xweche.dto.CreateConversationRequest;
import com.xweche.dto.MessageDto;
import com.xweche.dto.SendMessageRequest;
import com.xweche.entity.User;
import com.xweche.repository.UserRepository;
import com.xweche.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "http://localhost:3000")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @Autowired
    private UserRepository userRepository;

    private User getAuthenticatedUser(Authentication authentication) {
        String phone = authentication.getName();
        return userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    // Créer ou retrouver une conversation (tenant → property)
    @PostMapping("/conversations")
    public ResponseEntity<?> getOrCreateConversation(
            @RequestBody CreateConversationRequest request,
            Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            ConversationDto conversation = messageService.getOrCreateConversation(
                    user.getId(), request.getPropertyId());

            // Si un message initial est fourni, l'envoyer
            if (request.getInitialMessage() != null && !request.getInitialMessage().isBlank()) {
                messageService.sendMessage(conversation.getId(), user.getId(), request.getInitialMessage());
                // Recharger la conversation avec le dernier message
                conversation = messageService.getOrCreateConversation(user.getId(), request.getPropertyId());
            }

            return ResponseEntity.status(HttpStatus.CREATED).body(conversation);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Lister toutes mes conversations
    @GetMapping("/conversations")
    public ResponseEntity<?> getMyConversations(Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            List<ConversationDto> conversations = messageService.getMyConversations(user.getId(), user.getRole());
            return ResponseEntity.ok(conversations);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Récupérer les messages d'une conversation
    @GetMapping("/conversations/{id}/messages")
    public ResponseEntity<?> getMessages(@PathVariable Long id, Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            List<MessageDto> messages = messageService.getMessages(id, user.getId());
            return ResponseEntity.ok(messages);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Accès refusé")) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accès refusé");
            }
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Envoyer un message dans une conversation
    @PostMapping("/conversations/{id}/messages")
    public ResponseEntity<?> sendMessage(
            @PathVariable Long id,
            @RequestBody SendMessageRequest request,
            Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            MessageDto message = messageService.sendMessage(id, user.getId(), request.getText());
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Accès refusé")) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accès refusé");
            }
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Marquer une conversation comme lue
    @PutMapping("/conversations/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id, Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            messageService.markAsRead(id, user.getId());
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
