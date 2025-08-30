package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {

    /** recStatusCode’a göre duyuruları getir */
    List<Announcement> findByRecStatusCode(byte recStatusCode);

    /** Belirli bir manager ve recStatusCode’a göre duyuruları getir */
    List<Announcement> findByManagerIdAndRecStatusCode(Long managerId, byte recStatusCode);
}
