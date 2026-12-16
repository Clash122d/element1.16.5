// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserConnections implements Validable
{
    @SerializedName("facebook")
    @Required
    private String facebook;
    @SerializedName("facebook_name")
    private String facebookName;
    @SerializedName("instagram")
    @Required
    private String instagram;
    @SerializedName("livejournal")
    private String livejournal;
    @SerializedName("skype")
    @Required
    private String skype;
    @SerializedName("twitter")
    @Required
    private String twitter;
    
    public String getFacebook() {
        return this.facebook;
    }
    
    public UserConnections setFacebook(final String facebook) {
        this.facebook = facebook;
        return this;
    }
    
    public String getFacebookName() {
        return this.facebookName;
    }
    
    public UserConnections setFacebookName(final String facebookName) {
        this.facebookName = facebookName;
        return this;
    }
    
    public String getInstagram() {
        return this.instagram;
    }
    
    public UserConnections setInstagram(final String instagram) {
        this.instagram = instagram;
        return this;
    }
    
    public String getLivejournal() {
        return this.livejournal;
    }
    
    public UserConnections setLivejournal(final String livejournal) {
        this.livejournal = livejournal;
        return this;
    }
    
    public String getSkype() {
        return this.skype;
    }
    
    public UserConnections setSkype(final String skype) {
        this.skype = skype;
        return this;
    }
    
    public String getTwitter() {
        return this.twitter;
    }
    
    public UserConnections setTwitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.skype, this.twitter, this.facebook, this.livejournal, this.instagram, this.facebookName);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserConnections userConnections = (UserConnections)o;
        return Objects.equals(this.skype, userConnections.skype) && Objects.equals(this.twitter, userConnections.twitter) && Objects.equals(this.facebook, userConnections.facebook) && Objects.equals(this.facebookName, userConnections.facebookName) && Objects.equals(this.livejournal, userConnections.livejournal) && Objects.equals(this.instagram, userConnections.instagram);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserConnections{");
        sb.append("skype='").append(this.skype).append("'");
        sb.append(", twitter='").append(this.twitter).append("'");
        sb.append(", facebook='").append(this.facebook).append("'");
        sb.append(", facebookName='").append(this.facebookName).append("'");
        sb.append(", livejournal='").append(this.livejournal).append("'");
        sb.append(", instagram='").append(this.instagram).append("'");
        sb.append('}');
        return sb.toString();
    }
}
