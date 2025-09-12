package moe.scar;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import okhttp3.ResponseBody;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.*;

public class DeckList {
    private deckData info;
    private String baseURL;
    private String deckLink;
    private String deckFormat = "mtgo";



    public DeckList(String link, String format){
        baseURL = "https://api2.moxfield.com/v2/decks/all/";
        deckLink = cutLink(link);
        deckFormat = format;
    }

    private String cutLink(String link){
        return link.substring(link.lastIndexOf("/")+1);
    }
    public void getList(){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Retrofit retrofit = new Retrofit.Builder().addConverterFactory(GsonConverterFactory.create(gson)).baseUrl(baseURL).build();
        iDecks api =   retrofit.create(iDecks.class);

        try {
            retrofit2.Response<deckData> response = api.getDeckExport(deckLink).execute();
            if(response.isSuccessful()){
                deckData deckdata = response.body();

                new File("./deck.json").createNewFile();
                try(Writer writer = new FileWriter(new File("./deck.json"))) {
                    gson.toJson(deckdata,writer);
                    System.out.println("Saved Decklist request response to ./deck.json");
                }

                retrofit2.Response<ResponseBody> response2 = api.getDeckPlain(
                        deckLink,
                        "tcgplayer",
                        false,
                        deckFormat,
                        deckdata.exportId)
                        .execute();
                if(response2.isSuccessful()){
                    String body = response2.body().string();
                    String[] lines = body.split("\\R");
                    writeList(deckdata.name, lines);
//                    writeList(deckdata.name, new ArrayList<>(Arrays.asList(response2.body().split("\\R"))));
                } else {
                    System.out.println(response2.code());
                }
            } else {
                System.out.println(response.code());
            }



        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private void writeList(String deckName, String[] deckList) throws FileNotFoundException {
        File myFile = new File("decklists/"+deckName+".txt");
        PrintWriter pw = new PrintWriter(myFile);
        for (String s : deckList) {
            pw.println(s);
        }
        pw.close();
    }
}
