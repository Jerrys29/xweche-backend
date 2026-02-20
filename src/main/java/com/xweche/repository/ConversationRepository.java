package com.xweche.repository;

import com.xweche.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    Optional<Conversation> findByTenantIdAndPropertyId(Long tenantId, Long propertyId);

    @Query("SELECT c FROM Conversation c WHERE c.tenant.id = :userId OR c.owner.id = :userId ORDER BY c.lastMessageAt DESC")
    List<Conversation> findByUserId(@Param("userId") Long userId);

    @Query("SELECT c FROM Conversation c WHERE c.owner.id = :ownerId ORDER BY c.lastMessageAt DESC")
    List<Conversation> findByOwnerId(@Param("ownerId") Long ownerId);

    @Query("SELECT c FROM Conversation c WHERE c.tenant.id = :tenantId ORDER BY c.lastMessageAt DESC")
    List<Conversation> findByTenantId(@Param("tenantId") Long tenantId);

    @Query("SELECT SUM(c.ownerUnreadCount) FROM Conversation c WHERE c.owner.id = :ownerId")
    Integer countTotalOwnerUnread(@Param("ownerId") Long ownerId);
}
