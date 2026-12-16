// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenTextBackgroundFields implements UnblockScreenItem, Validable
{
    @SerializedName("bg_image")
    private String bgImage;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private UnblockScreenTextBackgroundFieldsType type;
    
    public String getBgImage() {
        return this.bgImage;
    }
    
    public UnblockScreenTextBackgroundFields setBgImage(final String bgImage) {
        this.bgImage = bgImage;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenTextBackgroundFields setText(final String text) {
        this.text = text;
        return this;
    }
    
    public UnblockScreenTextBackgroundFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenTextBackgroundFields setType(final UnblockScreenTextBackgroundFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.bgImage, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenTextBackgroundFields unblockScreenTextBackgroundFields = (UnblockScreenTextBackgroundFields)o;
        return Objects.equals(this.text, unblockScreenTextBackgroundFields.text) && Objects.equals(this.type, unblockScreenTextBackgroundFields.type) && Objects.equals(this.bgImage, unblockScreenTextBackgroundFields.bgImage);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenTextBackgroundFields{");
        sb.append("text='").append(this.text).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", bgImage='").append(this.bgImage).append("'");
        sb.append('}');
        return sb.toString();
    }
}
