// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Exports implements Validable
{
    @SerializedName("facebook")
    private Integer facebook;
    @SerializedName("livejournal")
    private Integer livejournal;
    @SerializedName("twitter")
    private Integer twitter;
    
    public Integer getFacebook() {
        return this.facebook;
    }
    
    public Exports setFacebook(final Integer facebook) {
        this.facebook = facebook;
        return this;
    }
    
    public Integer getLivejournal() {
        return this.livejournal;
    }
    
    public Exports setLivejournal(final Integer livejournal) {
        this.livejournal = livejournal;
        return this;
    }
    
    public Integer getTwitter() {
        return this.twitter;
    }
    
    public Exports setTwitter(final Integer twitter) {
        this.twitter = twitter;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.twitter, this.facebook, this.livejournal);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Exports exports = (Exports)o;
        return Objects.equals(this.twitter, exports.twitter) && Objects.equals(this.facebook, exports.facebook) && Objects.equals(this.livejournal, exports.livejournal);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Exports{");
        sb.append("twitter=").append(this.twitter);
        sb.append(", facebook=").append(this.facebook);
        sb.append(", livejournal=").append(this.livejournal);
        sb.append('}');
        return sb.toString();
    }
}
