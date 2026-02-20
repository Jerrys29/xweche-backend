package com.xweche.service;

import com.xweche.dto.ConversationDto;
import com.xweche.dto.MessageDto;
import com.xweche.entity.*;
import com.xweche.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageService {

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Transactional
    public ConversationDto getOrCreateConversation(Long tenantId, Long propertyId) {
        // Vérifier que le tenant existe
        User tenant = userRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Vérifier que la propriété existe
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));

        User owner = property.getOwner();

        // Chercher une conversation existante ou en créer une nouvelle
        Conversation conversation = conversationRepository
                .findByTenantIdAndPropertyId(tenantId, propertyId)
                .orElseGet(() -> {
                    Conversation newConv = new Conversation();
                    newConv.setTenant(tenant);
                    newConv.setOwner(owner);
                    newConv.setProperty(property);
                    newConv.setLastMessageAt(LocalDateTime.now());
                    return conversationRepository.save(newConv);
                });

        return convertToDto(conversation, tenantId);
    }

    public List<ConversationDto> getMyConversations(Long userId, UserRole role) {
        List<Conversation> conversations;
        if (role == UserRole.OWNER) {
            conversations = conversationRepository.findByOwnerId(userId);
        } else {
            conversations = conversationRepository.findByTenantId(userId);
        }
        return conversations.stream()
                .map(c -> convertToDto(c, userId))
                .collect(Collectors.toList());
    }

    public List<MessageDto> getMessages(Long conversationId, Long userId) {
        // Vérifier que l'utilisateur fait partie de la conversation
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation non trouvée"));

        if (!conversation.getTenant().getId().equals(userId) && !conversation.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Accès refusé");
        }

        List<Message> messages = messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId);
        return messages.stream().map(this::convertMessageToDto).collect(Collectors.toList());
    }

    @Transactional
    public MessageDto sendMessage(Long conversationId, Long senderId, String text) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation non trouvée"));

        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Vérifier que le sender fait partie de la conversation
        boolean isTenant = conversation.getTenant().getId().equals(senderId);
        boolean isOwner = conversation.getOwner().getId().equals(senderId);
        if (!isTenant && !isOwner) {
            throw new RuntimeException("Accès refusé");
        }

        // Créer le message
        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(sender);
        message.setText(text);
        message = messageRepository.save(message);

        // Mettre à jour la conversation
        conversation.setLastMessage(text);
        conversation.setLastMessageAt(LocalDateTime.now());
        if (isTenant) {
            conversation.setOwnerUnreadCount(conversation.getOwnerUnreadCount() + 1);
        } else {
            conversation.setTenantUnreadCount(conversation.getTenantUnreadCount() + 1);
        }
        conversationRepository.save(conversation);

        return convertMessageToDto(message);
    }

    @Transactional
    public void markAsRead(Long conversationId, Long userId) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation non trouvée"));

        if (conversation.getTenant().getId().equals(userId)) {
            conversation.setTenantUnreadCount(0);
        } else if (conversation.getOwner().getId().equals(userId)) {
            conversation.setOwnerUnreadCount(0);
        }
        conversationRepository.save(conversation);
    }

    private ConversationDto convertToDto(Conversation c, Long currentUserId) {
        ConversationDto dto = new ConversationDto();
        dto.setId(c.getId());
        dto.setTenantId(c.getTenant().getId());
        dto.setTenantName(c.getTenant().getName());
        dto.setTenantAvatarUrl(c.getTenant().getAvatarUrl());
        dto.setOwnerId(c.getOwner().getId());
        dto.setOwnerName(c.getOwner().getName());
        dto.setOwnerAvatarUrl(c.getOwner().getAvatarUrl());
        dto.setPropertyId(c.getProperty().getId());
        dto.setPropertyTitle(c.getProperty().getTitle());
        dto.setLastMessage(c.getLastMessage());
        dto.setLastMessageAt(c.getLastMessageAt());
        dto.setCreatedAt(c.getCreatedAt());

        // Calculer les messages non lus pour l'utilisateur courant
        if (currentUserId.equals(c.getTenant().getId())) {
            dto.setUnreadCount(c.getTenantUnreadCount());
        } else {
            dto.setUnreadCount(c.getOwnerUnreadCount());
        }

        return dto;
    }

    private MessageDto convertMessageToDto(Message m) {
        MessageDto dto = new MessageDto();
        dto.setId(m.getId());
        dto.setConversationId(m.getConversation().getId());
        dto.setSenderId(m.getSender().getId());
        dto.setSenderName(m.getSender().getName());
        dto.setText(m.getText());
        dto.setRead(m.isRead());
        dto.setCreatedAt(m.getCreatedAt());
        return dto;
    }
}
