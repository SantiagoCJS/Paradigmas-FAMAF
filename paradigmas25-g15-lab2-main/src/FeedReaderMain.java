import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import feed.Article;
import feed.Feed;
import httpRequest.httpRequester;
import namedEntity.NamedEntity;
import namedEntity.heuristic.Heuristic;
import namedEntity.heuristic.QuickHeuristic;
import namedEntity.NamedEntityStats;
import namedEntity.heuristic.RandomHeuristic;
import parser.RedditParser;
import parser.RssParser;
import parser.SubscriptionParser;
import subscription.SingleSubscription;
import namedEntity.topic.TopicGuesser;

public class FeedReaderMain {

    private static void printHelp(){
        System.out.println("Por favor, llama a este programa de la manera correcta: FeedReader [-ne]");
    }

    public static void main(String[] args) {
        System.out.println("************* FeedReader versión 1.0 *************");
        if (args.length == 0) {
            try {
                File jsonFile = new File("config/subscriptions.json").getCanonicalFile();
                SubscriptionParser subscriptionParser = new SubscriptionParser();
                subscription.Subscription subscription = subscriptionParser.parse(jsonFile);

                for (SingleSubscription singleSub : subscription.getSubscriptionsList()) {
                    processSubscription(singleSub, false, null); // No se necesita heurística aca.
                }
            } catch (Exception e) {
                System.err.println("Error procesando feed: " + e.getMessage());
                e.printStackTrace();
            }
        } else if (args.length == 1 && args[0].equals("-ne")) {
            try {
                File jsonFile = new File("config/subscriptions.json").getCanonicalFile();
                SubscriptionParser subscriptionParser = new SubscriptionParser();
                subscription.Subscription subscription = subscriptionParser.parse(jsonFile);

                Heuristic chosenHeuristic = null;
                System.out.println("Presiona '1' para RandomHeuristic, '2' para QuickHeuristic:");

                try (Scanner inputScanner = new Scanner(System.in)) {

                    String choiceLine = inputScanner.nextLine();

                    if (choiceLine.equals("1")) {
                        System.out.println("Seleccionaste RandomHeuristic.");
                        chosenHeuristic = new RandomHeuristic();
                    } else if (choiceLine.equals("2")) {
                        System.out.println("Seleccionaste QuickHeuristic.");
                        chosenHeuristic = new QuickHeuristic();
                    } else {
                        System.out.println("Opción no reconocida. Por defecto se usará QuickHeuristic.");
                        chosenHeuristic = new QuickHeuristic(); // Por defecto si la entrada es incorrecta.
                    }
                } // El Scanner 'inputScanner' se cerrará automáticamente aca.

                for (SingleSubscription singleSub : subscription.getSubscriptionsList()) {
                    processSubscription(singleSub, true, chosenHeuristic);
                }

            } catch (Exception e) {
                System.err.println("Error procesando feed: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            printHelp();
        }
    }

    private static void processSubscription(SingleSubscription subscription, boolean analyzeNamedEntities, Heuristic sharedHeuristic) throws IOException {

        httpRequester requester = new httpRequester();
        File feedContent = null;

        for (int i = 0; i < subscription.getUlrParamsSize(); i++) {
            String feedUrl = subscription.getFeedToRequest(i);
            System.out.println("Procesando feed: " + feedUrl);

            Feed feed = null;

                if (subscription.getUrlType().equals("rss")) {
                    feedContent = requester.getFeedRssAsFile(feedUrl);
                    RssParser parser = new RssParser();
                    feed = parser.parse(feedContent);
                } else {
                    feedContent = requester.getFeedRedditAsFile(feedUrl);
                    RedditParser parser = new RedditParser();
                    feed = parser.parse(feedContent);
                }

                if (analyzeNamedEntities) {
        
                    computeNamedEntities(feed, sharedHeuristic);

                    // asignar tema
                    for (Article article : feed.getArticleList()) {
                    for (NamedEntity entity : article.getNamedEntityList()) {
                    entity.setTopic(TopicGuesser.guessTopic(entity.getName())); // esto lo vas a crear
                    }
                    }

                    printNamedEntitiesTable(feed);
                } else {
                    feed.prettyPrint();
            	 }
        }
    }

    // --- Los métodos originales permanecen igual ---
    private static void computeNamedEntities(Feed feed, Heuristic heuristic) {
        for (Article article : feed.getArticleList()) {
            article.computeNamedEntities(heuristic);
        }
    }

	private static void printNamedEntitiesTable(Feed feed) {
        if (feed == null) {
            System.out.println("Feed es null, no hay datos para procesar.");
            return;
        }
        List<Article> articles = feed.getArticleList();
        if (articles == null || articles.isEmpty()) {
            System.out.println("No hay artículos en el feed.");
            return;
        }

        // Aplanar la lista de entidades de todos los artículos
        List<NamedEntity> allEntities = articles.stream()
            .filter(a -> a.getNamedEntityList() != null)
            .flatMap(a -> a.getNamedEntityList().stream())
            .collect(Collectors.toList());

        if (allEntities.isEmpty()) {
            System.out.println("No se encontraron entidades nombradas en los artículos.");
            return;
        }

        NamedEntityStats.printNamedEntityStats(allEntities);
    }
	
}