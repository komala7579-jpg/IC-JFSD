interface MediaPlayer{
    void play();
    void pause();
    void stop();
}
class AudioPlayer implements MediaPlayer{
    public void play(){
        System.out.println("Audio is playing");
    }
    public void pause(){
        System.out.println("Audio is paused");
    }
    public void stop(){
        System.out.println("Audio is stopped");
    }
}
class VideoPlayer implements MediaPlayer{
    public void play(){
        System.out.println("Video is playing");
    }
    public void pause(){
        System.out.println("Video is paused");
    }
    public void stop(){
        System.out.println("Video is stopped");
    }
}
class OnlineStreamingPlayer implements MediaPlayer{
    public void play(){
        System.out.println("Online streaming started");
    }
    public void pause(){
        System.out.println("Online streaming paused");
    }
    public void stop(){
        System.out.println("Online streaming stopped");
    }
}
public class Audio{
    public static void main(String[] args){
        MediaPlayer m;
        m=new AudioPlayer();
        m.play();
        m.pause();
        m.stop();
        m=new VideoPlayer();
        m.play();
        m.pause();
        m.stop();
        m=new OnlineStreamingPlayer();
        m.play();
        m.pause();
        m.stop();
    }
}