package parser;

import java.io.File;
import java.io.FileReader;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import subscription.SingleSubscription;
import subscription.Subscription;


/*
 * Esta clase implementa el parser del  archivo de suscripcion (json)
 * Leer https://www.w3docs.com/snippets/java/how-to-parse-json-in-java.html
 * */


public class SubscriptionParser extends GeneralParser <Subscription> {
    @Override
    public Subscription parse(File subscriptionFile) {

        Subscription urls = new Subscription("reddit");
        try {
            // Leer el archivo subscripcion.json 
            
            FileReader reader = new FileReader(subscriptionFile.getPath());
            JSONArray data = new JSONArray(new JSONTokener(reader));
                    
            // Extraer url, urlType y urlParams
            for (int i = 0; i < data.length(); i++) {
                JSONObject postData = data.getJSONObject(i);
                        
                String url = postData.getString("url");
                String urlType = postData.getString("urlType");
                JSONArray urlParams = postData.getJSONArray("urlParams");
                
                SingleSubscription singleSubscription = new SingleSubscription(url, null, urlType);
                
                for (int j = 0; j < urlParams.length(); j++) {
                    singleSubscription.setUlrParams(urlParams.getString(j));
                }

                urls.addSingleSubscription(singleSubscription);
            }
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error al parsear el archivo JSON de Reddit: " + e.getMessage());
            e.printStackTrace();
        }
        return urls;
    }
}