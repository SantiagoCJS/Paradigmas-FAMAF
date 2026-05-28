import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;


import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.sql.SparkSession;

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
import java.util.ArrayList; 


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
                
                SparkSession spark = SparkSession
                    .builder()
                    .appName("FeedReader sin NE")
                    .master("local[*]")
                    .getOrCreate();

                org.apache.spark.api.java.JavaSparkContext jsc = new org.apache.spark.api.java.JavaSparkContext(spark.sparkContext());

                JavaRDD<SingleSubscription> singleSubscriptions = jsc.parallelize(subscription.getSubscriptionsList());

                singleSubscriptions.foreach(singleSubscription -> processSubscription(singleSubscription, false, null));

                spark.stop();

            } catch (Exception e) {
                System.err.println("Error procesando feed: " + e.getMessage());
                e.printStackTrace();
            }
        } else if (args.length == 1 && args[0].equals("-ne")) {
            try {
                File jsonFile = new File("config/subscriptions.json").getCanonicalFile();
                SubscriptionParser subscriptionParser = new SubscriptionParser();
                subscription.Subscription subscription = subscriptionParser.parse(jsonFile);

                Heuristic chosenHeuristic;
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
                        chosenHeuristic = new QuickHeuristic();
                    }
                }

                List<Feed> allFeeds = new ArrayList<>();

                for (SingleSubscription singleSub : subscription.getSubscriptionsList()) {
                    Feed processedFeed = processSubscription(singleSub, true, chosenHeuristic);
                    if (processedFeed != null) {
                        allFeeds.add(processedFeed);
                    }
                }

                printNamedEntitiesTable(allFeeds);

            } catch (Exception e) {
                System.err.println("Error procesando feed: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            printHelp();
        }
    }


private static Feed processSubscription(SingleSubscription subscription, boolean analyzeNamedEntities, Heuristic sharedHeuristic) throws IOException {
    httpRequester requester = new httpRequester();
    File feedContent = null;
    Feed feed = null; // Declarado afuera del for

    for (int i = 0; i < subscription.getUlrParamsSize(); i++) {
        String feedUrl = subscription.getFeedToRequest(i);
        System.out.println("Procesando feed: " + feedUrl);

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

            for (Article article : feed.getArticleList()) {
                for (NamedEntity entity : article.getNamedEntityList()) {
                    entity.setTopic(TopicGuesser.guessTopic(entity.getName()));
                }
            }

            // Si querés ver los resultados en consola podrías volver a poner esto:
            // printNamedEntitiesTable(feed);
        } else {
            feed.prettyPrint();
        }
    }

    return feed; // Siempre retorna algo
}



private static void computeNamedEntities(Feed feed, Heuristic heuristic) {

        SparkSession spark2 = SparkSession
            .builder()
            .appName("NamedEntityComputation") 
            .master("local[*]")
            .getOrCreate();

        org.apache.spark.api.java.JavaSparkContext jsc2 = new org.apache.spark.api.java.JavaSparkContext(spark2.sparkContext());


        JavaRDD<Article> originalArticlesRDD = jsc2.parallelize(feed.getArticleList());

        
        JavaRDD<Article> processedArticlesRDD = originalArticlesRDD.map(article -> {

            article.computeNamedEntities(heuristic);
            return article; 
        });


        List<Article> processedArticlesList = processedArticlesRDD.collect();


        feed.setArticleList(processedArticlesList);

        spark2.stop(); 
    }

    
private static void printNamedEntitiesTable(List<Feed> feeds) {
    if (feeds == null || feeds.isEmpty()) {
        System.out.println("No hay feeds para procesar.");
        return;
    }

    List<NamedEntity> allEntities = feeds.stream()
        .flatMap(feed -> feed.getArticleList().stream())
        .filter(article -> article.getNamedEntityList() != null)
        .flatMap(article -> article.getNamedEntityList().stream())
        .collect(Collectors.toList());

    if (allEntities.isEmpty()) {
        System.out.println("No se encontraron entidades nombradas en ningún feed.");
        return;
    }

    NamedEntityStats.printNamedEntityStats(allEntities);
}
}


















