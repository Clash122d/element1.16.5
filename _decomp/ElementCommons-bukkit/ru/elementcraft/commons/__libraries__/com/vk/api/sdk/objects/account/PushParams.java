// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PushParams implements Validable
{
    @SerializedName("app_request")
    private List<PushParamsOnoff> appRequest;
    @SerializedName("birthday")
    private List<PushParamsOnoff> birthday;
    @SerializedName("chat")
    private List<PushParamsMode> chat;
    @SerializedName("comment")
    private List<PushParamsSettings> comment;
    @SerializedName("event_soon")
    private List<PushParamsOnoff> eventSoon;
    @SerializedName("friend")
    private List<PushParamsOnoff> friend;
    @SerializedName("friend_accepted")
    private List<PushParamsOnoff> friendAccepted;
    @SerializedName("friend_found")
    private List<PushParamsOnoff> friendFound;
    @SerializedName("group_accepted")
    private List<PushParamsOnoff> groupAccepted;
    @SerializedName("group_invite")
    private List<PushParamsOnoff> groupInvite;
    @SerializedName("like")
    private List<PushParamsSettings> like;
    @SerializedName("mention")
    private List<PushParamsSettings> mention;
    @SerializedName("msg")
    private List<PushParamsMode> msg;
    @SerializedName("new_post")
    private List<PushParamsOnoff> newPost;
    @SerializedName("reply")
    private List<PushParamsOnoff> reply;
    @SerializedName("repost")
    private List<PushParamsSettings> repost;
    @SerializedName("sdk_open")
    private List<PushParamsOnoff> sdkOpen;
    @SerializedName("wall_post")
    private List<PushParamsOnoff> wallPost;
    @SerializedName("wall_publish")
    private List<PushParamsOnoff> wallPublish;
    
    public List<PushParamsOnoff> getAppRequest() {
        return this.appRequest;
    }
    
    public PushParams setAppRequest(final List<PushParamsOnoff> appRequest) {
        this.appRequest = appRequest;
        return this;
    }
    
    public List<PushParamsOnoff> getBirthday() {
        return this.birthday;
    }
    
    public PushParams setBirthday(final List<PushParamsOnoff> birthday) {
        this.birthday = birthday;
        return this;
    }
    
    public List<PushParamsMode> getChat() {
        return this.chat;
    }
    
    public PushParams setChat(final List<PushParamsMode> chat) {
        this.chat = chat;
        return this;
    }
    
    public List<PushParamsSettings> getComment() {
        return this.comment;
    }
    
    public PushParams setComment(final List<PushParamsSettings> comment) {
        this.comment = comment;
        return this;
    }
    
    public List<PushParamsOnoff> getEventSoon() {
        return this.eventSoon;
    }
    
    public PushParams setEventSoon(final List<PushParamsOnoff> eventSoon) {
        this.eventSoon = eventSoon;
        return this;
    }
    
    public List<PushParamsOnoff> getFriend() {
        return this.friend;
    }
    
    public PushParams setFriend(final List<PushParamsOnoff> friend) {
        this.friend = friend;
        return this;
    }
    
    public List<PushParamsOnoff> getFriendAccepted() {
        return this.friendAccepted;
    }
    
    public PushParams setFriendAccepted(final List<PushParamsOnoff> friendAccepted) {
        this.friendAccepted = friendAccepted;
        return this;
    }
    
    public List<PushParamsOnoff> getFriendFound() {
        return this.friendFound;
    }
    
    public PushParams setFriendFound(final List<PushParamsOnoff> friendFound) {
        this.friendFound = friendFound;
        return this;
    }
    
    public List<PushParamsOnoff> getGroupAccepted() {
        return this.groupAccepted;
    }
    
    public PushParams setGroupAccepted(final List<PushParamsOnoff> groupAccepted) {
        this.groupAccepted = groupAccepted;
        return this;
    }
    
    public List<PushParamsOnoff> getGroupInvite() {
        return this.groupInvite;
    }
    
    public PushParams setGroupInvite(final List<PushParamsOnoff> groupInvite) {
        this.groupInvite = groupInvite;
        return this;
    }
    
    public List<PushParamsSettings> getLike() {
        return this.like;
    }
    
    public PushParams setLike(final List<PushParamsSettings> like) {
        this.like = like;
        return this;
    }
    
    public List<PushParamsSettings> getMention() {
        return this.mention;
    }
    
    public PushParams setMention(final List<PushParamsSettings> mention) {
        this.mention = mention;
        return this;
    }
    
    public List<PushParamsMode> getMsg() {
        return this.msg;
    }
    
    public PushParams setMsg(final List<PushParamsMode> msg) {
        this.msg = msg;
        return this;
    }
    
    public List<PushParamsOnoff> getNewPost() {
        return this.newPost;
    }
    
    public PushParams setNewPost(final List<PushParamsOnoff> newPost) {
        this.newPost = newPost;
        return this;
    }
    
    public List<PushParamsOnoff> getReply() {
        return this.reply;
    }
    
    public PushParams setReply(final List<PushParamsOnoff> reply) {
        this.reply = reply;
        return this;
    }
    
    public List<PushParamsSettings> getRepost() {
        return this.repost;
    }
    
    public PushParams setRepost(final List<PushParamsSettings> repost) {
        this.repost = repost;
        return this;
    }
    
    public List<PushParamsOnoff> getSdkOpen() {
        return this.sdkOpen;
    }
    
    public PushParams setSdkOpen(final List<PushParamsOnoff> sdkOpen) {
        this.sdkOpen = sdkOpen;
        return this;
    }
    
    public List<PushParamsOnoff> getWallPost() {
        return this.wallPost;
    }
    
    public PushParams setWallPost(final List<PushParamsOnoff> wallPost) {
        this.wallPost = wallPost;
        return this;
    }
    
    public List<PushParamsOnoff> getWallPublish() {
        return this.wallPublish;
    }
    
    public PushParams setWallPublish(final List<PushParamsOnoff> wallPublish) {
        this.wallPublish = wallPublish;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.birthday, this.msg, this.wallPost, this.appRequest, this.groupAccepted, this.friendAccepted, this.like, this.eventSoon, this.mention, this.wallPublish, this.chat, this.groupInvite, this.friend, this.friendFound, this.newPost, this.comment, this.reply, this.sdkOpen, this.repost);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PushParams pushParams = (PushParams)o;
        return Objects.equals(this.birthday, pushParams.birthday) && Objects.equals(this.msg, pushParams.msg) && Objects.equals(this.friendAccepted, pushParams.friendAccepted) && Objects.equals(this.wallPublish, pushParams.wallPublish) && Objects.equals(this.like, pushParams.like) && Objects.equals(this.wallPost, pushParams.wallPost) && Objects.equals(this.appRequest, pushParams.appRequest) && Objects.equals(this.newPost, pushParams.newPost) && Objects.equals(this.eventSoon, pushParams.eventSoon) && Objects.equals(this.mention, pushParams.mention) && Objects.equals(this.groupAccepted, pushParams.groupAccepted) && Objects.equals(this.sdkOpen, pushParams.sdkOpen) && Objects.equals(this.chat, pushParams.chat) && Objects.equals(this.friend, pushParams.friend) && Objects.equals(this.comment, pushParams.comment) && Objects.equals(this.friendFound, pushParams.friendFound) && Objects.equals(this.groupInvite, pushParams.groupInvite) && Objects.equals(this.reply, pushParams.reply) && Objects.equals(this.repost, pushParams.repost);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PushParams{");
        sb.append("birthday=").append(this.birthday);
        sb.append(", msg=").append(this.msg);
        sb.append(", friendAccepted=").append(this.friendAccepted);
        sb.append(", wallPublish=").append(this.wallPublish);
        sb.append(", like=").append(this.like);
        sb.append(", wallPost=").append(this.wallPost);
        sb.append(", appRequest=").append(this.appRequest);
        sb.append(", newPost=").append(this.newPost);
        sb.append(", eventSoon=").append(this.eventSoon);
        sb.append(", mention=").append(this.mention);
        sb.append(", groupAccepted=").append(this.groupAccepted);
        sb.append(", sdkOpen=").append(this.sdkOpen);
        sb.append(", chat=").append(this.chat);
        sb.append(", friend=").append(this.friend);
        sb.append(", comment=").append(this.comment);
        sb.append(", friendFound=").append(this.friendFound);
        sb.append(", groupInvite=").append(this.groupInvite);
        sb.append(", reply=").append(this.reply);
        sb.append(", repost=").append(this.repost);
        sb.append('}');
        return sb.toString();
    }
}
