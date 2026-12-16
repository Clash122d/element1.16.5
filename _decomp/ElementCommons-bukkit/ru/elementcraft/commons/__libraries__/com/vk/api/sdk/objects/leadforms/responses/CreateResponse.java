// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateResponse implements Validable
{
    @SerializedName("form_id")
    @Required
    private Integer formId;
    @SerializedName("url")
    @Required
    private URI url;
    
    public Integer getFormId() {
        return this.formId;
    }
    
    public CreateResponse setFormId(final Integer formId) {
        this.formId = formId;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public CreateResponse setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.formId, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateResponse createResponse = (CreateResponse)o;
        return Objects.equals(this.formId, createResponse.formId) && Objects.equals(this.url, createResponse.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateResponse{");
        sb.append("formId=").append(this.formId);
        sb.append(", url=").append(this.url);
        sb.append('}');
        return sb.toString();
    }
}
