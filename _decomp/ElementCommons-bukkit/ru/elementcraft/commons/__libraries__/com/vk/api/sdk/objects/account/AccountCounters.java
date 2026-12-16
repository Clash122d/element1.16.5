// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AccountCounters implements Validable
{
    @SerializedName("app_requests")
    private Integer appRequests;
    @SerializedName("events")
    private Integer events;
    @SerializedName("faves")
    private Integer faves;
    @SerializedName("friends")
    private Integer friends;
    @SerializedName("friends_recommendations")
    private Integer friendsRecommendations;
    @SerializedName("gifts")
    private Integer gifts;
    @SerializedName("groups")
    private Integer groups;
    @SerializedName("memories")
    private Integer memories;
    @SerializedName("messages")
    private Integer messages;
    @SerializedName("notes")
    private Integer notes;
    @SerializedName("notifications")
    private Integer notifications;
    @SerializedName("photos")
    private Integer photos;
    
    public Integer getAppRequests() {
        return this.appRequests;
    }
    
    public AccountCounters setAppRequests(final Integer appRequests) {
        this.appRequests = appRequests;
        return this;
    }
    
    public Integer getEvents() {
        return this.events;
    }
    
    public AccountCounters setEvents(final Integer events) {
        this.events = events;
        return this;
    }
    
    public Integer getFaves() {
        return this.faves;
    }
    
    public AccountCounters setFaves(final Integer faves) {
        this.faves = faves;
        return this;
    }
    
    public Integer getFriends() {
        return this.friends;
    }
    
    public AccountCounters setFriends(final Integer friends) {
        this.friends = friends;
        return this;
    }
    
    public Integer getFriendsRecommendations() {
        return this.friendsRecommendations;
    }
    
    public AccountCounters setFriendsRecommendations(final Integer friendsRecommendations) {
        this.friendsRecommendations = friendsRecommendations;
        return this;
    }
    
    public Integer getGifts() {
        return this.gifts;
    }
    
    public AccountCounters setGifts(final Integer gifts) {
        this.gifts = gifts;
        return this;
    }
    
    public Integer getGroups() {
        return this.groups;
    }
    
    public AccountCounters setGroups(final Integer groups) {
        this.groups = groups;
        return this;
    }
    
    public Integer getMemories() {
        return this.memories;
    }
    
    public AccountCounters setMemories(final Integer memories) {
        this.memories = memories;
        return this;
    }
    
    public Integer getMessages() {
        return this.messages;
    }
    
    public AccountCounters setMessages(final Integer messages) {
        this.messages = messages;
        return this;
    }
    
    public Integer getNotes() {
        return this.notes;
    }
    
    public AccountCounters setNotes(final Integer notes) {
        this.notes = notes;
        return this;
    }
    
    public Integer getNotifications() {
        return this.notifications;
    }
    
    public AccountCounters setNotifications(final Integer notifications) {
        this.notifications = notifications;
        return this;
    }
    
    public Integer getPhotos() {
        return this.photos;
    }
    
    public AccountCounters setPhotos(final Integer photos) {
        this.photos = photos;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.faves, this.notes, this.appRequests, this.memories, this.groups, this.messages, this.photos, this.events, this.friends, this.notifications, this.friendsRecommendations, this.gifts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AccountCounters accountCounters = (AccountCounters)o;
        return Objects.equals(this.friendsRecommendations, accountCounters.friendsRecommendations) && Objects.equals(this.appRequests, accountCounters.appRequests) && Objects.equals(this.faves, accountCounters.faves) && Objects.equals(this.notes, accountCounters.notes) && Objects.equals(this.memories, accountCounters.memories) && Objects.equals(this.groups, accountCounters.groups) && Objects.equals(this.messages, accountCounters.messages) && Objects.equals(this.photos, accountCounters.photos) && Objects.equals(this.events, accountCounters.events) && Objects.equals(this.friends, accountCounters.friends) && Objects.equals(this.notifications, accountCounters.notifications) && Objects.equals(this.gifts, accountCounters.gifts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AccountCounters{");
        sb.append("friendsRecommendations=").append(this.friendsRecommendations);
        sb.append(", appRequests=").append(this.appRequests);
        sb.append(", faves=").append(this.faves);
        sb.append(", notes=").append(this.notes);
        sb.append(", memories=").append(this.memories);
        sb.append(", groups=").append(this.groups);
        sb.append(", messages=").append(this.messages);
        sb.append(", photos=").append(this.photos);
        sb.append(", events=").append(this.events);
        sb.append(", friends=").append(this.friends);
        sb.append(", notifications=").append(this.notifications);
        sb.append(", gifts=").append(this.gifts);
        sb.append('}');
        return sb.toString();
    }
}
