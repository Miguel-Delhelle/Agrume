package dev.mb_labs.agrume.domain.model.academic;

import dev.mb_labs.agrume.domain.model.resource.Space;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;

@Entity
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionType type;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToMany
    @JoinTable(
            name = "session_space",
            joinColumns = @JoinColumn(name = "session_id"),
            inverseJoinColumns = @JoinColumn(name = "space_id")
    )
    private Set<Space> spaces;

    public Session() {}

    public Session(SessionType type, LocalDateTime startTime, LocalDateTime endTime, Course course, Set<Space> spaces) {
        this.type = type;
        this.startTime = startTime;
        this.endTime = endTime;
        this.course = course;
        this.spaces = spaces;
    }

    //getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public SessionType getType() {
        return type;
    }

    public void setType(SessionType type) {
        this.type = type;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Set<Space> getSpaces() {
        return spaces;
    }

    public void setSpaces(Set<Space> spaces) {
        this.spaces = spaces;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Session session = (Session) o;
        return id == session.id && type == session.type && Objects.equals(startTime, session.startTime) && Objects.equals(endTime, session.endTime) && Objects.equals(course, session.course) && Objects.equals(spaces, session.spaces);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, startTime, endTime, course, spaces);
    }

    @Override
    public String toString() {
        return "Session{" +
                "id=" + id +
                ", type=" + type +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", course=" + course +
                ", spaces=" + spaces +
                '}';
    }
}