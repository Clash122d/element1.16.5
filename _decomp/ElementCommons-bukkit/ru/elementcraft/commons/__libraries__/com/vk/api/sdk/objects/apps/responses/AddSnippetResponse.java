// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddSnippetResponse implements Validable
{
    @SerializedName("snippet_id")
    @Required
    private Integer snippetId;
    
    public Integer getSnippetId() {
        return this.snippetId;
    }
    
    public AddSnippetResponse setSnippetId(final Integer snippetId) {
        this.snippetId = snippetId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.snippetId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddSnippetResponse addSnippetResponse = (AddSnippetResponse)o;
        return Objects.equals(this.snippetId, addSnippetResponse.snippetId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddSnippetResponse{");
        sb.append("snippetId=").append(this.snippetId);
        sb.append('}');
        return sb.toString();
    }
}
