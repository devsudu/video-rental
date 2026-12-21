package com.videorental.services;

import java.util.List;

import com.videorental.dtos.GetVideoDto;
import com.videorental.models.Video;
import com.videorental.exceptions.VideoNotFoundException;

public interface VideoService {
    Video createVideo(GetVideoDto getVideoDto);

    Video getVideoById(Long videoId) throws VideoNotFoundException;

    Video updateTitleById(Long videoId, String title) throws VideoNotFoundException;

    Video updateDirectorById(Long videoId, String director) throws VideoNotFoundException;
}