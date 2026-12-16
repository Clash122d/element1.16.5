// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ReactionAssetItemLinks implements Validable
{
    @SerializedName("big_animation")
    @Required
    private String bigAnimation;
    @SerializedName("small_animation")
    @Required
    private String smallAnimation;
    @SerializedName("static")
    @Required
    private String staticField;
    
    public String getBigAnimation() {
        return this.bigAnimation;
    }
    
    public ReactionAssetItemLinks setBigAnimation(final String bigAnimation) {
        this.bigAnimation = bigAnimation;
        return this;
    }
    
    public String getSmallAnimation() {
        return this.smallAnimation;
    }
    
    public ReactionAssetItemLinks setSmallAnimation(final String smallAnimation) {
        this.smallAnimation = smallAnimation;
        return this;
    }
    
    public String getStaticField() {
        return this.staticField;
    }
    
    public ReactionAssetItemLinks setStaticField(final String staticField) {
        this.staticField = staticField;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.smallAnimation, this.bigAnimation, this.staticField);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionAssetItemLinks reactionAssetItemLinks = (ReactionAssetItemLinks)o;
        return Objects.equals(this.bigAnimation, reactionAssetItemLinks.bigAnimation) && Objects.equals(this.smallAnimation, reactionAssetItemLinks.smallAnimation) && Objects.equals(this.staticField, reactionAssetItemLinks.staticField);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ReactionAssetItemLinks{");
        sb.append("bigAnimation='").append(this.bigAnimation).append("'");
        sb.append(", smallAnimation='").append(this.smallAnimation).append("'");
        sb.append(", staticField='").append(this.staticField).append("'");
        sb.append('}');
        return sb.toString();
    }
}
