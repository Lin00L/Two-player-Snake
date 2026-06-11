import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Music {
    // 用于存储正在播放的剪辑
    private List<Clip> playingClips = new ArrayList<>();

    /**
     * 循环播放背景音乐
     * @param filePath 音频文件路径
     */
    public void playMusicLoop(String filePath) {
        playMusic(filePath, Clip.LOOP_CONTINUOUSLY);
    }

    /**
     * 播放一次背景音乐
     * @param filePath 音频文件路径
     */
    public void playMusicOnce(String filePath) {
        playMusic(filePath, 0);
    }

    /**
     * 停止所有音乐的播放
     */
    public void stopAllMusic() {
        for (Clip clip : playingClips) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.close();
        }
        playingClips.clear();
    }

    private void playMusic(String filePath, int loopCount) {
        // 创建一个新线程播放音乐
        Thread musicThread = new Thread(new Runnable() {
            public void run() {
                try {
                    // 获取音频文件
                    File musicFile = new File(filePath);
                    // 获取音频输入流
                    AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
                    // 获取音频剪辑
                    Clip clip = AudioSystem.getClip();
                    // 打开音频输入流
                    clip.open(audioStream);
                    // 设置是否循环播放
                    clip.loop(loopCount);
                    // 开始播放
                    clip.start();
                    // 添加到正在播放的剪辑列表中
                    playingClips.add(clip);

                    // 保持线程存活以保持音乐播放
                    if (loopCount == Clip.LOOP_CONTINUOUSLY) {
                        Thread.sleep(Long.MAX_VALUE);
                    } else {
                        Thread.sleep(clip.getMicrosecondLength() / 1000);
                    }

                } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        musicThread.start();
    }
}
