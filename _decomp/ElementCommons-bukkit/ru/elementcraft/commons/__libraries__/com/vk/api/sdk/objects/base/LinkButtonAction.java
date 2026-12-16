// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkButtonAction implements Validable
{
    @SerializedName("consume_reason")
    private String consumeReason;
    @SerializedName("type")
    @Required
    private LinkButtonActionType type;
    @SerializedName("url")
    private String url;
    
    public String getConsumeReason() {
        return this.consumeReason;
    }
    
    public LinkButtonAction setConsumeReason(final String consumeReason) {
        this.consumeReason = consumeReason;
        return this;
    }
    
    public LinkButtonActionType getType() {
        return this.type;
    }
    
    public LinkButtonAction setType(final LinkButtonActionType type) {
        this.type = type;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public LinkButtonAction setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.consumeReason, this.type, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkButtonAction linkButtonAction = (LinkButtonAction)o;
        return Objects.equals(this.consumeReason, linkButtonAction.consumeReason) && Objects.equals(this.type, linkButtonAction.type) && Objects.equals(this.url, linkButtonAction.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkButtonAction{");
        sb.append("consumeReason='").append(this.consumeReason).append("'");
        sb.append(", type=").append(this.type);
        sb.append(", url='").append(this.url).append("'");
        sb.append('}');
        return sb.toString();
    }
}
