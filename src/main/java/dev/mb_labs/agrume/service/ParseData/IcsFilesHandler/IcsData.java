package dev.mb_labs.agrume.service.ParseData.IcsFilesHandler;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class IcsData {

    private OffsetDateTime start; //DTSTART
    private OffsetDateTime end; //DTEND
    private String codeUE; //SUMMARY
    private String location; //Location
    private DescriptionData description; //Description

    public IcsData() {
    }

    public IcsData(OffsetDateTime start, OffsetDateTime end, String codeUE, String location, DescriptionData description) {
        this.start = start;
        this.end = end;
        this.codeUE = codeUE;
        this.location = location;
        this.description = description;
    }

    public OffsetDateTime getStart() {
        return start;
    }

    public void setStart(OffsetDateTime start) {
        this.start = start;
    }
    public void setStart(String start) {
        this.start = parseIcsToLocalDate(start);
    }

    public OffsetDateTime getEnd() {
        return end;
    }

    public void setEnd(OffsetDateTime end) {
        this.end = end;
    }
    public void setEnd(String end) {
        this.end = parseIcsToLocalDate(end);
    }

    public String getCodeUE() {
        return codeUE;
    }

    public void setCodeUE(String codeUE) {
        this.codeUE = codeUE;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public DescriptionData getDescription() {
        return description;
    }

    public void setDescription(DescriptionData description) {
        this.description = description;
    }

    private static OffsetDateTime parseIcsToLocalDate(String icsDateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmssX");
        return OffsetDateTime.parse(icsDateTime, formatter);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IcsData icsData = (IcsData) o;
        return Objects.equals(start, icsData.start)
                && Objects.equals(end, icsData.end)
                && Objects.equals(codeUE, icsData.codeUE)
                && Objects.equals(location, icsData.location)
                && Objects.equals(description, icsData.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end, codeUE, location, description);
    }

    @Override
    public String toString() {
        return "IcsData{" +
                "start=" + start +
                ", end=" + end +
                ", codeUE='" + codeUE + '\'' +
                ", Location='" + location + '\'' +
                ", Description='" + description + '\'' +
                '}';
    }
}
