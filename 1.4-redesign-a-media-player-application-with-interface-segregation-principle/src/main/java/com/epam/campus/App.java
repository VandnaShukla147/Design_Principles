package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        AudioPlayer audioPlayer =  new AudioMediaPlayer();
        VideoPlayer videoPlayer = new VideoMediaPlayer();

        audioPlayer.playAudio();
        videoPlayer.playVideo();
    }
}
