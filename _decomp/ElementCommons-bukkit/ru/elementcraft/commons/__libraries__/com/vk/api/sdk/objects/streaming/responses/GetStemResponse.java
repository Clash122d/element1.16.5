// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetStemResponse implements Validable
{
    @SerializedName("stem")
    private String stem;
    
    public String getStem() {
        return this.stem;
    }
    
    public GetStemResponse setStem(final String stem) {
        this.stem = stem;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stem);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetStemResponse getStemResponse = (GetStemResponse)o;
        return Objects.equals(this.stem, getStemResponse.stem);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetStemResponse{");
        sb.append("stem='").append(this.stem).append("'");
        sb.append('}');
        return sb.toString();
    }
}
