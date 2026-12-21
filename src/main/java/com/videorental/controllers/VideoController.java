package com.videorental.controllers;

import com.videorental.dtos.VideoDto;
import com.videorental.dtos.UserDto;
import com.videorental.dtos.GetVideoDto;
import com.videorental.exceptions.RequiredParamException;
import com.videorental.exceptions.VideoNotFoundException;
import com.videorental.exceptions.UserNotFoundException;
import com.videorental.models.Video;
import com.videorental.models.User;
import com.videorental.services.VideoService;
import com.videorental.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/video")
public class VideoController {
    @Autowired
    private VideoService videoService;
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<VideoDto> createVideo(@RequestBody GetVideoDto getVideoDto) throws RequiredParamException{
        getVideoDto.validateVideo();
        Video newVideo = videoService.createVideo(getVideoDto);
        VideoDto videoDtoRes = VideoDto.from(newVideo);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<VideoDto> getVideoById(@RequestParam("id") Long videoId) throws VideoNotFoundException{
        Video video = videoService.getVideoById(videoId);
        VideoDto videoDtoRes = VideoDto.from(video);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/title")
    public ResponseEntity<VideoDto> updateTitleById(@PathVariable("id") Long videoId, @RequestParam("title") String title) throws RequiredParamException, UserNotFoundException, VideoNotFoundException{
        Video updatedVideo = videoService.updateTitleById(videoId, title);
        VideoDto videoDtoRes = VideoDto.from(updatedVideo);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/director")
    public ResponseEntity<VideoDto> updateDirectorById(@PathVariable("id") Long videoId, @RequestParam("director") String director) throws RequiredParamException, UserNotFoundException, VideoNotFoundException{
        Video updatedVideo = videoService.updateDirectorById(videoId, director);
        VideoDto videoDtoRes = VideoDto.from(updatedVideo);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }
}