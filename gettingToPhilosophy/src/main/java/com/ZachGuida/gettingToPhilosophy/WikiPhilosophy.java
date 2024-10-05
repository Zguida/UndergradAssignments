package com.ZachGuida.gettingToPhilosophy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.*;
import org.jsoup.nodes.*;
import org.jsoup.select.Elements;

public class WikiPhilosophy {

    final static List<String> visited = new ArrayList<String>();
    final static WikiFetcher wf = new WikiFetcher();

    /**
     * Tests a conjecture about Wikipedia and Philosophy.
     *
     * https://en.wikipedia.org/wiki/Wikipedia:Getting_to_Philosophy
     *
     * 1. Clicking on the first non-parenthesized, non-italicized link
     * 2. Ignoring external links, links to the current page, or red links
     * 3. Stopping when reaching "Philosophy", a page with no links or a page
     *    that does not exist, or when a loop occurs
     *
     * @param args
     * @throws IOException
     */
    public static void main(String[] args) throws IOException {
        String destination = "https://en.wikipedia.org/wiki/Philosophy";
        String source = "https://en.wikipedia.org/wiki/";

        testConjecture(destination, source, 40, 0);
    }

    /**
     * Starts from given URL and follows first link until it finds the destination or exceeds the limit.
     *
     * @param destination
     * @param source
     * @throws IOException
     */
    public static void testConjecture(String destination, String source, int limit, int count) throws IOException {
        int counter = count;
        int recurseLimit = limit;
        Document doc = null;
        Connection conn = Jsoup.connect(source);
        int openCounter = 0;

        try 
        {
            doc = conn.get();
        }
        catch (Exception e)
        {
            System.out.println("Could not open page. Exiting...");
            e.printStackTrace();
            System.exit(-1);
        }

        // select the content text and pull out the paragraphs.
        Element content = doc.getElementById("mw-content-text");
        Elements paragraphs = content.select("p");
        System.out.println(source);

        for (Element para : paragraphs) {
            Iterable<Node> iter = new WikiNodeIterable(para);
        
            for (Node node : iter) {
                String holder = "https://en.wikipedia.org" + node.attr("href");
                if (recurseLimit == 0){
                    System.out.println("Recurse limit reached. Fail.");
                    System.exit(-1);
                }else if (destination.equals(holder) && holder.length() == destination.length()){
                    System.out.println(destination);
                    System.out.println("Success in " + (count+1) + " links.");
                    System.exit(1);
                }
                if (node instanceof TextNode) {
                    String text = ((TextNode) node).text();
                    if (text.contains("(") && !text.contains(")")){
                        openCounter++;
                        continue;
                    }else if (text.contains(")") && !text.contains("(")){
                        openCounter--;
                    }
                }else if (node instanceof Element && openCounter == 0 && !node.attr("href").isEmpty() && !node.attr("href").startsWith("#")){          
                    testConjecture(destination, "https://en.wikipedia.org" + node.attr("href") , recurseLimit-1, counter+1);
                }
            }
        }
    }
}
