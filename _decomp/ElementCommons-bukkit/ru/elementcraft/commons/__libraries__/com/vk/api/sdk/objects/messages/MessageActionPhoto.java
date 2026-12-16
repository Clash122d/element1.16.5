// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageActionPhoto implements Validable
{
    @SerializedName("photo_100")
    @Required
    private URI photo100;
    @SerializedName("photo_200")
    @Required
    private URI photo200;
    @SerializedName("photo_50")
    @Required
    private URI photo50;
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public MessageActionPhoto setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public MessageActionPhoto setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public MessageActionPhoto setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo100, this.photo50, this.photo200);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageActionPhoto messageActionPhoto = (MessageActionPhoto)o;
        return Objects.equals(this.photo50, messageActionPhoto.photo50) && Objects.equals(this.photo100, messageActionPhoto.photo100) && Objects.equals(this.photo200, messageActionPhoto.photo200);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageActionPhoto{");
        sb.append("photo50=").append(this.photo50);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", photo200=").append(this.photo200);
        sb.append('}');
        return sb.toString();
    }
}
