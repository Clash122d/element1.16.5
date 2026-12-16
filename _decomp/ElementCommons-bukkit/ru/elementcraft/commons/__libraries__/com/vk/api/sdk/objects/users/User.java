// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Sex;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.RequestsMutual;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.FriendStatusStatus;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class User extends UserMin implements Validable
{
    @SerializedName("friend_status")
    private FriendStatusStatus friendStatus;
    @SerializedName("mutual")
    private RequestsMutual mutual;
    @SerializedName("online")
    private BoolInt online;
    @SerializedName("online_app")
    private Integer onlineApp;
    @SerializedName("online_info")
    private OnlineInfo onlineInfo;
    @SerializedName("online_mobile")
    private BoolInt onlineMobile;
    @SerializedName("photo_100")
    private URI photo100;
    @SerializedName("photo_50")
    private URI photo50;
    @SerializedName("screen_name")
    private String screenName;
    @SerializedName("sex")
    private Sex sex;
    @SerializedName("trending")
    private BoolInt trending;
    @SerializedName("verified")
    private BoolInt verified;
    
    public FriendStatusStatus getFriendStatus() {
        return this.friendStatus;
    }
    
    public User setFriendStatus(final FriendStatusStatus friendStatus) {
        this.friendStatus = friendStatus;
        return this;
    }
    
    public RequestsMutual getMutual() {
        return this.mutual;
    }
    
    public User setMutual(final RequestsMutual mutual) {
        this.mutual = mutual;
        return this;
    }
    
    public boolean isOnline() {
        return this.online == BoolInt.YES;
    }
    
    public BoolInt getOnline() {
        return this.online;
    }
    
    public Integer getOnlineApp() {
        return this.onlineApp;
    }
    
    public User setOnlineApp(final Integer onlineApp) {
        this.onlineApp = onlineApp;
        return this;
    }
    
    public OnlineInfo getOnlineInfo() {
        return this.onlineInfo;
    }
    
    public User setOnlineInfo(final OnlineInfo onlineInfo) {
        this.onlineInfo = onlineInfo;
        return this;
    }
    
    public boolean isOnlineMobile() {
        return this.onlineMobile == BoolInt.YES;
    }
    
    public BoolInt getOnlineMobile() {
        return this.onlineMobile;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public User setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public User setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    public String getScreenName() {
        return this.screenName;
    }
    
    public User setScreenName(final String screenName) {
        this.screenName = screenName;
        return this;
    }
    
    public Sex getSex() {
        return this.sex;
    }
    
    public User setSex(final Sex sex) {
        this.sex = sex;
        return this;
    }
    
    public boolean isTrending() {
        return this.trending == BoolInt.YES;
    }
    
    public BoolInt getTrending() {
        return this.trending;
    }
    
    public boolean isVerified() {
        return this.verified == BoolInt.YES;
    }
    
    public BoolInt getVerified() {
        return this.verified;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trending, this.friendStatus, this.mutual, this.photo100, this.onlineInfo, this.onlineApp, this.sex, this.verified, this.photo50, this.online, this.screenName, this.onlineMobile);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final User user = (User)o;
        return Objects.equals(this.trending, user.trending) && Objects.equals(this.friendStatus, user.friendStatus) && Objects.equals(this.mutual, user.mutual) && Objects.equals(this.photo50, user.photo50) && Objects.equals(this.screenName, user.screenName) && Objects.equals(this.onlineMobile, user.onlineMobile) && Objects.equals(this.sex, user.sex) && Objects.equals(this.onlineApp, user.onlineApp) && Objects.equals(this.verified, user.verified) && Objects.equals(this.online, user.online) && Objects.equals(this.photo100, user.photo100) && Objects.equals(this.onlineInfo, user.onlineInfo);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("User{");
        sb.append("trending=").append(this.trending);
        sb.append(", friendStatus=").append(this.friendStatus);
        sb.append(", mutual=").append(this.mutual);
        sb.append(", photo50=").append(this.photo50);
        sb.append(", screenName='").append(this.screenName).append("'");
        sb.append(", onlineMobile=").append(this.onlineMobile);
        sb.append(", sex=").append(this.sex);
        sb.append(", onlineApp=").append(this.onlineApp);
        sb.append(", verified=").append(this.verified);
        sb.append(", online=").append(this.online);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", onlineInfo=").append(this.onlineInfo);
        sb.append('}');
        return sb.toString();
    }
}
