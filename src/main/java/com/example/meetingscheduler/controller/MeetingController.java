package com.example.meetingscheduler.controller;

import com.example.meetingscheduler.model.dto.MeetingDto;
import com.example.meetingscheduler.model.entity.Meeting;
import com.example.meetingscheduler.service.MeetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/meeting")
public class MeetingController {

    @Autowired
    private MeetingService meetingService;

    @GetMapping("/create")
    public String createMeetingPage() {
        return "create-meeting";
    }

    @PostMapping("/save")
    public String saveMeeting(@ModelAttribute MeetingDto meetingDto) {
        Meeting meeting = new Meeting();
        meeting.setTopic(meetingDto.getTopic());
        meeting.setDate(meetingDto.getDate());
        meeting.setTime(meetingDto.getTime());
        meeting.setLink(meetingDto.getLink());

        meetingService.saveMeeting(meeting);
        return "redirect:/meeting/all";
    }

    @GetMapping("/all")
    public String viewAllMeetings(Model model) {
        List<Meeting> meetings = meetingService.getAllMeetings();
        model.addAttribute("meetings", meetings);
        return "all-meetings";
    }
}

