// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAdUnitCodeResponse implements Validable
{
    @SerializedName("html")
    @Required
    private String html;
    
    public String getHtml() {
        return this.html;
    }
    
    public GetAdUnitCodeResponse setHtml(final String html) {
        this.html = html;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.html);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetAdUnitCodeResponse getAdUnitCodeResponse = (GetAdUnitCodeResponse)o;
        return Objects.equals(this.html, getAdUnitCodeResponse.html);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAdUnitCodeResponse{");
        sb.append("html='").append(this.html).append("'");
        sb.append('}');
        return sb.toString();
    }
}
