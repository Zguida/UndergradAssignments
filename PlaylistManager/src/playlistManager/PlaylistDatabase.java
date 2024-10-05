package playlistManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PlaylistDatabase {
    File newPlaylist;
    FileWriter save;
    Scanner read;
    
    public PlaylistDatabase(){
        this.newPlaylist = new File("playlist.txt");
    }
    public void databaseWrite(MyDoubleLinkedList<Song> playlist){
 
        try{
            save = new FileWriter(newPlaylist, false);
            for (Song song: playlist){
                save.append(song.textFileString()+"\n");
            }
            save.flush();
        }catch (IOException e){
            System.out.println("IO Exception, Playlist Database Ln:28");
            System.exit(-1);
        }
    }
    public MyDoubleLinkedList<Song> databaseRead(){
        MyDoubleLinkedList<Song> tempPlaylist = new MyDoubleLinkedList<>();
        try{
            read = new Scanner(newPlaylist);    
        }catch (FileNotFoundException e){
            System.out.println("IOException, PlaylistDatabase Ln:32");
            System.exit(-1);
        }
        while (read.hasNextLine()){
            String[] lineArray = read.nextLine().split(",");
            Song newSong = new Song(lineArray[0], lineArray[1]);
            tempPlaylist.add(newSong);
        }
        return tempPlaylist;
    }
}
