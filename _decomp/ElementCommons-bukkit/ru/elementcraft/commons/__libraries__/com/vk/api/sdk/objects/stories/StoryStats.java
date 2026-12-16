// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryStats implements Validable
{
    @SerializedName("answer")
    @Required
    private StoryStatsStat answer;
    @SerializedName("bans")
    @Required
    private StoryStatsStat bans;
    @SerializedName("likes")
    @Required
    private StoryStatsStat likes;
    @SerializedName("open_link")
    @Required
    private StoryStatsStat openLink;
    @SerializedName("replies")
    @Required
    private StoryStatsStat replies;
    @SerializedName("shares")
    @Required
    private StoryStatsStat shares;
    @SerializedName("subscribers")
    @Required
    private StoryStatsStat subscribers;
    @SerializedName("views")
    @Required
    private StoryStatsStat views;
    
    public StoryStatsStat getAnswer() {
        return this.answer;
    }
    
    public StoryStats setAnswer(final StoryStatsStat answer) {
        this.answer = answer;
        return this;
    }
    
    public StoryStatsStat getBans() {
        return this.bans;
    }
    
    public StoryStats setBans(final StoryStatsStat bans) {
        this.bans = bans;
        return this;
    }
    
    public StoryStatsStat getLikes() {
        return this.likes;
    }
    
    public StoryStats setLikes(final StoryStatsStat likes) {
        this.likes = likes;
        return this;
    }
    
    public StoryStatsStat getOpenLink() {
        return this.openLink;
    }
    
    public StoryStats setOpenLink(final StoryStatsStat openLink) {
        this.openLink = openLink;
        return this;
    }
    
    public StoryStatsStat getReplies() {
        return this.replies;
    }
    
    public StoryStats setReplies(final StoryStatsStat replies) {
        this.replies = replies;
        return this;
    }
    
    public StoryStatsStat getShares() {
        return this.shares;
    }
    
    public StoryStats setShares(final StoryStatsStat shares) {
        this.shares = shares;
        return this;
    }
    
    public StoryStatsStat getSubscribers() {
        return this.subscribers;
    }
    
    public StoryStats setSubscribers(final StoryStatsStat subscribers) {
        this.subscribers = subscribers;
        return this;
    }
    
    public StoryStatsStat getViews() {
        return this.views;
    }
    
    public StoryStats setViews(final StoryStatsStat views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.shares, this.answer, this.replies, this.subscribers, this.bans, this.openLink, this.views, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryStats storyStats = (StoryStats)o;
        return Objects.equals(this.shares, storyStats.shares) && Objects.equals(this.answer, storyStats.answer) && Objects.equals(this.replies, storyStats.replies) && Objects.equals(this.subscribers, storyStats.subscribers) && Objects.equals(this.openLink, storyStats.openLink) && Objects.equals(this.bans, storyStats.bans) && Objects.equals(this.views, storyStats.views) && Objects.equals(this.likes, storyStats.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryStats{");
        sb.append("shares=").append(this.shares);
        sb.append(", answer=").append(this.answer);
        sb.append(", replies=").append(this.replies);
        sb.append(", subscribers=").append(this.subscribers);
        sb.append(", openLink=").append(this.openLink);
        sb.append(", bans=").append(this.bans);
        sb.append(", views=").append(this.views);
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
