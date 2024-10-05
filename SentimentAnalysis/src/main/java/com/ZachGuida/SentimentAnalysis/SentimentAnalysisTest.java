package com.ZachGuida.SentimentAnalysis;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class SentimentAnalysisTest {
    public static void main( String[] args ){
        Scanner userInput = new Scanner(System.in);
        String[] words = null;
        String userString = "";
        String previousWord = "";
        int runningCount = 0;
        MyHashMap<String, Integer> sentimentHash = new MyHashMap<>();

        try {
            File fileName = new File("C:\\Users\\TheM4\\OneDrive\\Documents\\GitHub\\School\\CSC1061\\sentimentanalysis\\src\\main\\java\\com\\zachguida\\sentiment.txt");
            Scanner read = new Scanner(fileName);
            while(read.hasNextLine()){
                String[] toHash = read.nextLine().split(",");
                int intHash = Integer.parseInt(toHash[1]);
                sentimentHash.put(toHash[0], intHash);
            }
            read.close();
        } catch (FileNotFoundException e) {
            System.out.println("File is not found.");
            System.exit(-1);
        }        

        System.out.println("Please enter your sentence for sentiment analysis. Feel free to enter as many times as you would like. Type 'end' on its own line when you are finished.");
        do {
            userString = userString.concat(userInput.nextLine().toLowerCase() + " ");
            words = userString.replaceAll("[^a-zA-Z ]", "").toLowerCase().split("\\s+");
        } while (!words[words.length-1].equals("end"));
            for (String word : words) {
                if (sentimentHash.containsKey(previousWord + " " + word)){
                    runningCount += sentimentHash.get(previousWord + " " + word);
                }else if(sentimentHash.containsKey(word)){
                    runningCount += sentimentHash.get(word);
                }
                previousWord = word;
            }

            System.out.println("Total Words: " + (words.length-1));
            System.out.println("Sentiment Count: " + runningCount);
            System.out.println(String.format("Average Sentiment: %.2f", (runningCount/(double) (words.length-1))));
        
        userInput.close();
    }
}
