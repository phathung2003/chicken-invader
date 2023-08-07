package Assest;

import java.net.URL;
import javax.sound.sampled.*;


public class PlaySound {
    
    private Clip clip;
    
    public void play(String location){
             try{
            
             URL musicFile = getClass().getResource(location);
             
            if(musicFile != null){

                AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicFile);
                
                clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
                
            }

            else{
                System.out.println("The file is missing");
            }
        }
        catch (Exception e){
            System.out.println(e);
        }
         
    }
}
