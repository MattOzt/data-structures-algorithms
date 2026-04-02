package dsa.cw2425;

import java.util.*;

/**
 * WikiFetcher Unique Words Finder
 *
 * Fetches 5 random Wikipedia pages using the WikiFetcher library,
 * extracts all words from each page into a TreeSet (sorted, no duplicates),
 * then identifies words that are UNIQUE to each page (not appearing in any other).
 * Results are stored in a TreeMap keyed by URL and printed using WikiFetcher.deepPrint().
 */
public class DATATASK2 {

    public static void main(String[] args) throws java.io.IOException {

        System.out.println("Wikifetcher starting now...");

        TreeMap map = new TreeMap();
        String[] urls = new String[5];
        TreeSet[] sets = new TreeSet[5];

        // Fetch 5 Wikipedia pages and store unique words per page in a TreeSet
        int i = 0;
        while (i < 5) {
            WikiFetcher fetcher = new WikiFetcher();
            urls[i] = fetcher.getUrl();
            String[] words = fetcher.getWords();

            TreeSet set = new TreeSet();
            int j = 0;
            while (j < words.length) {
                set.add(words[j]);
                j++;
            }
            sets[i] = set;
            i++;
        }

        // For each page, find words that don't appear in any other page
        i = 0;
        while (i < 5) {
            TreeSet unique = new TreeSet();
            Iterator it = sets[i].iterator();

            while (it.hasNext()) {
                String word = (String) it.next();
                boolean duplicate = false;

                int k = 0;
                while (k < 5) {
                    if (i != k && sets[k].contains(word)) {
                        duplicate = true;
                    }
                    k++;
                }

                if (!duplicate) {
                    unique.add(word);
                }
            }

            map.put(urls[i], unique);
            i++;
        }

        // Print results: each URL mapped to its unique words
        WikiFetcher.deepPrint(map);
        System.out.println("Wikifetcher stopping now...");
    }
}
