// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPromoButtonAction implements Validable
{
    @SerializedName("target")
    private String target;
    @SerializedName("type")
    private String type;
    @SerializedName("url")
    private String url;
    
    public String getTarget() {
        return this.target;
    }
    
    public ItemPromoButtonAction setTarget(final String target) {
        this.target = target;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public ItemPromoButtonAction setType(final String type) {
        this.type = type;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public ItemPromoButtonAction setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.url, this.target);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemPromoButtonAction itemPromoButtonAction = (ItemPromoButtonAction)o;
        return Objects.equals(this.type, itemPromoButtonAction.type) && Objects.equals(this.url, itemPromoButtonAction.url) && Objects.equals(this.target, itemPromoButtonAction.target);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPromoButtonAction{");
        sb.append("type='").append(this.type).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append(", target='").append(this.target).append("'");
        sb.append('}');
        return sb.toString();
    }
}
