package audio;

//sampled library bawaan dari java  supaya musik/audio dapat digunakan
//library io.file digunakan agar kode dapat membaca file musik (wajib .wav) 
import javax.sound.sampled.*;
import java.io.File;

public class MusicGame {
    private Clip clip; //untuk memutar lagu

    //Methode play loop (memutar musik yang ada di dalam path (assets) secara terus menerus)
    public void playLoop(String path) {
        try {
            //AudioInputStream (format yang bisa diproses java)
            //dia mengambil file nya dari path dan mengubahnya ke format AudioStream supaya bisa diputar 
            AudioInputStream ais =
            AudioSystem.getAudioInputStream(new File(path));
            clip = AudioSystem.getClip();
            clip.open(ais);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        if (clip != null) { //jika audio memang ada maka musik akan diberhentikan
            clip.stop();
            clip.close(); //untuk membersihkanresource dimemori
        }
    }
}
