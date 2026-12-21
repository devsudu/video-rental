package com.videorental.services.implementations;

import java.util.List;
import java.util.Optional;

import com.videorental.dtos.GetVideoDto;
import com.videorental.models.Video;
import com.videorental.models.enums.AvailabilityStatus;
import com.videorental.repositories.VideoRepository;
import com.videorental.services.VideoService;
import com.videorental.exceptions.VideoNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Override
    public Video createVideo(GetVideoDto getVideoDto) {
        Video videoToSave = Video.builder()
            .setTitle(getVideoDto.getTitle())
            .setDirector(getVideoDto.getDirector())
            .setGenre(getVideoDto.getGenre())
            .setAvailabilityStatus(AvailabilityStatus.AVAILABLE)
            .setUrl(getVideoDto.getUrl())
            .build();

        return videoRepository.save(videoToSave);
    }

    @Override
    public Video getVideoById(Long videoId) throws VideoNotFoundException{
        return videoRepository.findById(videoId).orElseThrow(() -> new VideoNotFoundException("Video with id "+videoId+" does not exists"));
    }

    @Override
    public Video updateTitleById(Long videoId, String title) throws VideoNotFoundException{
        Video fetchedVideo = getVideoById(videoId);
        Video videoToSave = Video.builder()
            .setSavedFields(fetchedVideo)
            .setTitle(title)
            .build();
        return videoRepository.save(videoToSave);
    }

    @Override
    public Video updateDirectorById(Long videoId, String director) throws VideoNotFoundException{
        Video fetchedVideo = getVideoById(videoId);
        Video videoToSave = Video.builder()
            .setSavedFields(fetchedVideo)
            .setDirector(director)
            .build();
        return videoRepository.save(videoToSave);
    }
}
