package com.example.meetingscheduler.service;

import com.example.meetingscheduler.model.entity.Meeting;
import java.util.List;

public interface MeetingService {
    void saveMeeting(Meeting meeting);
    List<Meeting> getAllMeetings();
}
