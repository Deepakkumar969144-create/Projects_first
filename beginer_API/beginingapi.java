package beginer_API;

import java.util.Scanner;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.*;

public class beginingapi {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("          ======        ");
        System.out.println(" -- Joke Generator -- ");
        System.out.println("          ======         ");

        while (true) {
        System.out.println("1.new joke");
        System.out.println("2.exit");
        System.out.print("enter your input : ");
        int choice = sc.nextInt();
        if(choice == 1 ){
            getjoke();

        }
        else if( choice == 2 ){
            System.out.println("thank you ");
            break;

        }
        else {
            System.out.println("invalid choice ");

        }
        while (true) {
            
            
        }
        }
        sc.close();

    }
    public static void getjoke(){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.chucknorris.io/jokes/random"))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String jsonData = response.body();
            // System.out.println(jsonData);

            JsonObject obj = JsonParser.parseString(jsonData).getAsJsonObject();
            String joke = obj.get("value").getAsString();
            System.out.println("joke : " + joke );


        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());

        }

    }
}