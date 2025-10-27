package com.example.meetingscheduler.model.dto;

public class MeetingDto {
    private String topic;
    private String date;
    private String time;
    private String link;

    // Getters and Setters
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}

