package com.uni.autoweb.dataentities;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Message implements Comparable<Message> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private LocalDateTime createdAt;
    private String content;

    public Message(Long userId, String content) {
        this.userId = userId;
        this.createdAt = LocalDateTime.now();
        this.content = content;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", userId=" + userId +
                ", createdAt=" + createdAt +
                ", content='" + content + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Message message = (Message) o;
        return id != null && id.equals(message.id);
    }

    @Override
    public int compareTo(Message other) {
        int userComparison = Objects.compare(this.userId, other.userId, Comparator.nullsFirst(Comparator.naturalOrder()));
        if (userComparison != 0)
            return userComparison;
        return Objects.compare(this.createdAt, other.createdAt, Comparator.nullsFirst(Comparator.naturalOrder()));
    }
}
