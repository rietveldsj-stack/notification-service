package com.dev.notification_service.notification;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    @Query("SELECT n FROM Notification n JOIN FETCH n.topic WHERE n.user.id = :userId ORDER BY n.createdAt DESC")
    List<Notification> findAllForUserWithTopic(@Param("userId") Long userId);
    List<Notification> findByUserIdAndReadFalse(Long userId);

}
