package Kodnest;


class VideoNotAvailableException extends Exception {
    public VideoNotAvailableException(String message) {
        super(message);
    }
}


class YouTubeVideoPlayer {

   
    public void playVideo(String videoId) throws VideoNotAvailableException {
        if (!isVideoAvailable(videoId)) {
            throw new VideoNotAvailableException("This video is not available in your country");
        }
        System.out.println("Playing video: " + videoId);
    }

    private boolean isVideoAvailable(String videoId) {
        return false; 
    }
}

public class CheckedExceptionDemo {
    public static void main(String[] args) {
        YouTubeVideoPlayer player = new YouTubeVideoPlayer();

        try {
            player.playVideo("ABC123");
        } catch (VideoNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Program continues...");
    }
}
