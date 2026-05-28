package parser;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import feed.Article;
import feed.Feed;


/* Esta clase implementa el parser de feed de tipo rss (xml)
 * https://www.tutorialspoint.com/java_xml/java_dom_parse_document.htm 
 * */

public class RssParser extends GeneralParser <Feed> {
    @Override
    public Feed parse(File subscriptionFile) {
                
        Feed feed = new Feed("rss");

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            // Puede lanzar ParserConfigurationException si la configuración no es válida
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Puede lanzar SAXException o IOException.
            Document doc = builder.parse(subscriptionFile);

            // Normalizar el documento
            doc.getDocumentElement().normalize();

            // Obtener todos los nodos <item>
            NodeList items = doc.getElementsByTagName("item");

            // Iterar y extraer información dentro de <item>
            for (int i = 0; i < items.getLength(); i++) {
                Element feedElem = (Element) items.item(i);
                String title = feedElem
                            .getElementsByTagName("title")
                            .item(0)
                            .getTextContent()
                            .trim();
                String description = feedElem
                            .getElementsByTagName("description")
                            .item(0)
                            .getTextContent()
                            .trim();
                String pubDate = feedElem
                            .getElementsByTagName("pubDate")
                            .item(0)
                            .getTextContent()
                            .trim();
                String link = feedElem
                            .getElementsByTagName("link")
                            .item(0)
                            .getTextContent()
                            .trim();

                // Convertir pubDate a Date
                Date publicationDate = null;
                try {
                    SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", java.util.Locale.ENGLISH);
                    publicationDate = dateFormat.parse(pubDate);
                } catch (Exception e) {
                    System.err.println("Error parsing date: " + pubDate);
                    e.printStackTrace();
                }

                Article article = new Article(title, description, publicationDate, link);
                
                feed.addArticle(article);
            }
                
        } catch (Exception e) {
            System.err.println("Error parsing the RSS feed: " + e.getMessage());
            e.printStackTrace();
        }
            
        return feed;
    }
}