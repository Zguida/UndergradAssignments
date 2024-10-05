import playlistManager.*;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        MyDoubleLinkedList<Song> playlist = new MyDoubleLinkedList<>();
        System.out.println("Playlist Manager Menu:\n------------------------------");
        System.out.println("\nComands:\nAdd\nRemove\nCount\nPlay\nShuffle\nReverse\nQuit\n");

        while (running == true){
            switch (input.nextLine().toLowerCase()) {
                case "add":
                    Song newSong = new Song();
                    System.out.println("Enter Song Name:");
                    newSong.setSongName(input.nextLine());
                    System.out.println("Enter Artist:");
                    newSong.setArtist(input.nextLine());
                    playlist.add(newSong);
                    System.out.println("\nComands:\nAdd\nRemove\nCount\nPlay\nShuffle\nReverse\nQuit\n");
                    break;
                case "remove":
                    System.out.println("Song To Remove:");
                    int index = 1;
                    for (Song song: playlist){
                        System.out.println(String.format("%s: Song Name: %s Artist: %s\n",index ,song.getSongName(), song.getArtist()));
                        index++;
                    }
                    playlist.remove(playlist.get(input.nextInt()-1));
                    System.out.println("\nComands:\nAdd\nRemove\nCount\nPlay\nShuffle\nReverse\nQuit\n");
                    break;
                case "count":
                    int counter = 0;
                    for (Song song: playlist){
                        counter++;
                    }
                    System.out.println(String.format("\nSongs in Playlist: %s", counter));
                    System.out.println("\nComands:\nAdd\nRemove\nCount\nPlay\nShuffle\nReverse\nQuit\n");
                    break;
                case "play":
                    System.out.println("\n");
                    for (Song song: playlist){
                        System.out.println(song);
                    }
                    System.out.println("\nComands:\nAdd\nRemove\nCount\nPlay\nShuffle\nReverse\nQuit\n");
                    break;
                case "shuffle":
                    playlist.shuffle();
                    break;
                case "reverse":
                    playlist.reverse();
                    break;
                case "quit":
                    running = false;
                    input.close();
                    break;
                case "save":
                    PlaylistDatabase save = new PlaylistDatabase();
                    save.databaseWrite(playlist);
                case "read":
                    PlaylistDatabase read = new PlaylistDatabase();
                    playlist = read.databaseRead();
                    break;
                default:
                    break;
            }
        }
    }
}
