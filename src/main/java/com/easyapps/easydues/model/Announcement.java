package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.persistence.*;
import org.hibernate.annotations.Where;
import com.easyapps.easydues.model.enums.AnnouncementStatus;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_announcement")
@Where(clause = "rec_status <> 3")
public class Announcement extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "content", nullable = false, length = 2000)
    private String content;

    @Column(name = "announcement_date", nullable = false)
    private Instant announcementDate;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "status", nullable = false)
    private AnnouncementStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;
}
