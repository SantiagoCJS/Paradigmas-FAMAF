package namedEntity.topic;

public class TopicGuesser {

    public static Topic guessTopic(String word) {
        word = word.toLowerCase();

        // SPORTS
        if (word.contains("messi") || word.contains("soccer") || word.contains("football")) {
            return new Topic("Sports", "football");
        } else if (word.contains("nba") || word.contains("basketball")) {
            return new Topic("Sports", "basketball");
        } else if (word.contains("tennis") || word.contains("federer") || word.contains("nadal")) {
            return new Topic("Sports", "tennis");
        } else if (word.contains("formula") || word.contains("f1") || word.contains("verstappen")) {
            return new Topic("Sports", "formula 1");
        }

        // CULTURE
        else if (word.contains("movie") || word.contains("cinema") || word.contains("film") || word.contains("netflix")) {
            return new Topic("Culture", "cinema");
        } else if (word.contains("music") || word.contains("band") || word.contains("concert") || word.contains("album")) {
            return new Topic("Culture", "music");
        }

        // POLITICS (desde EEUU)
        else if (word.contains("biden") || word.contains("trump") || word.contains("election") || word.contains("president")) {
            return new Topic("Politics", "national");
        } else if (word.contains("milei") || word.contains("leon xiv") || word.contains("international")) {
            return new Topic("Politics", "international"); 
        }

        // OTHERS
        return new Topic("OtherTopic", null);
    }
}

