// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.podcasts.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.podcast.ExternalData;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SearchPodcastResponse implements Validable
{
    @SerializedName("podcasts")
    @Required
    private List<ExternalData> podcasts;
    @SerializedName("results_total")
    @Required
    private Integer resultsTotal;
    
    public List<ExternalData> getPodcasts() {
        return this.podcasts;
    }
    
    public SearchPodcastResponse setPodcasts(final List<ExternalData> podcasts) {
        this.podcasts = podcasts;
        return this;
    }
    
    public Integer getResultsTotal() {
        return this.resultsTotal;
    }
    
    public SearchPodcastResponse setResultsTotal(final Integer resultsTotal) {
        this.resultsTotal = resultsTotal;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.podcasts, this.resultsTotal);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SearchPodcastResponse searchPodcastResponse = (SearchPodcastResponse)o;
        return Objects.equals(this.podcasts, searchPodcastResponse.podcasts) && Objects.equals(this.resultsTotal, searchPodcastResponse.resultsTotal);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchPodcastResponse{");
        sb.append("podcasts=").append(this.podcasts);
        sb.append(", resultsTotal=").append(this.resultsTotal);
        sb.append('}');
        return sb.toString();
    }
}
