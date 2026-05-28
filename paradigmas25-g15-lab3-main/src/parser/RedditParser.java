package parser;

import java.io.File;
import java.io.FileReader;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import feed.Feed;
import feed.Article;


/*
 * Esta clase implementa el parser de feed de tipo reddit (json)
 * pero no es necesario su implemntacion 
 * */

public class RedditParser extends GeneralParser <Feed> {
    //@Override
    public Feed parse(File subscriptionFile) {
        
        Feed feed = new Feed("reddit");
        try {
            // Leer el archivo JSON
            FileReader reader = new FileReader(subscriptionFile);
            JSONObject obj = new JSONObject(new JSONTokener(reader));

            // Navegar hasta data.children
            if (obj.has("data")) {
                JSONObject data = obj.getJSONObject("data");
                if (data.has("children")) {
                    JSONArray children = data.getJSONArray("children");
                    
                    // Extraer título y url de cada post
                    for (int i = 0; i < children.length(); i++) {
                        JSONObject postData = children
                                .getJSONObject(i)
                                .getJSONObject("data");
                        
                        String title = postData.getString("title");
                        String url = postData.getString("url");
                        String text = postData.getString("selftext");
                        long pubDate = postData.optLong("created_utc", 0L);            // timestamp en segundos
                        Date publicationDate = new Date(pubDate * 1000L);   
                       
                        feed.addArticle(new Article(title, text, publicationDate, url));
                    }
                }
            }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error al parsear el archivo JSON de Reddit: " + e.getMessage());
            e.printStackTrace();
        }

    
        return feed; 
    }
}
