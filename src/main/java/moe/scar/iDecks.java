package moe.scar;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface iDecks {
    @GET("{id}")
    Call<deckData> getDeckExport(@Path("id") String id);

    @GET("{id}/export")
    Call<ResponseBody> getDeckPlain(@Path("id") String id,
                                    @Query("pricingProvider") String pricingProvider,
                                    @Query("arenaOnly")  boolean arenaOnly,
                                    @Query("format") String format,
                                    @Query("exportId") String exportId
    );
}
