// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store.StickersKeyword;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetStickersKeywordsResponse implements Validable
{
    @SerializedName("chunks_count")
    private Integer chunksCount;
    @SerializedName("chunks_hash")
    private String chunksHash;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("dictionary")
    @Required
    private List<StickersKeyword> dictionary;
    
    public Integer getChunksCount() {
        return this.chunksCount;
    }
    
    public GetStickersKeywordsResponse setChunksCount(final Integer chunksCount) {
        this.chunksCount = chunksCount;
        return this;
    }
    
    public String getChunksHash() {
        return this.chunksHash;
    }
    
    public GetStickersKeywordsResponse setChunksHash(final String chunksHash) {
        this.chunksHash = chunksHash;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetStickersKeywordsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<StickersKeyword> getDictionary() {
        return this.dictionary;
    }
    
    public GetStickersKeywordsResponse setDictionary(final List<StickersKeyword> dictionary) {
        this.dictionary = dictionary;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chunksCount, this.dictionary, this.count, this.chunksHash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetStickersKeywordsResponse getStickersKeywordsResponse = (GetStickersKeywordsResponse)o;
        return Objects.equals(this.dictionary, getStickersKeywordsResponse.dictionary) && Objects.equals(this.chunksCount, getStickersKeywordsResponse.chunksCount) && Objects.equals(this.chunksHash, getStickersKeywordsResponse.chunksHash) && Objects.equals(this.count, getStickersKeywordsResponse.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetStickersKeywordsResponse{");
        sb.append("dictionary=").append(this.dictionary);
        sb.append(", chunksCount=").append(this.chunksCount);
        sb.append(", chunksHash='").append(this.chunksHash).append("'");
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
