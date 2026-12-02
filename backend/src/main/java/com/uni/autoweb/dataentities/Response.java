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
public class Response implements Comparable<Response> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long messageId;
    private String model;
    private LocalDateTime createdAt;
    private String content;

    public Response(Long userId, Long messageId, LLM model, String content) {
        this.userId = userId;
        this.messageId = messageId;
        this.model = model.getValue();
        this.createdAt = LocalDateTime.now();
        this.content = content;
    }

    @Override
    public String toString() {
        return "Response{" +
                "id=" + id +
                ", userId=" + userId +
                ", messageId=" + messageId +
                ", model=" + model +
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
        Response response = (Response) o;
        return id != null ? id.equals(response.id) : response.id == null;
    }

    @Override
    public int compareTo(Response other) {
        int userComparison = Objects.compare(this.userId, other.userId, Comparator.nullsFirst(Comparator.naturalOrder()));
        if (userComparison != 0)
            return userComparison;
        return Objects.compare(this.createdAt, other.createdAt, Comparator.nullsFirst(Comparator.naturalOrder()));
    }
}
