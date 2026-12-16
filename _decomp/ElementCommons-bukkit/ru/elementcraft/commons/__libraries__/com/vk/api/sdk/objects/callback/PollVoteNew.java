// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PollVoteNew implements Validable, CallbackEvent
{
    @SerializedName("option_id")
    @Required
    private Integer optionId;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("poll_id")
    @Required
    private Integer pollId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getOptionId() {
        return this.optionId;
    }
    
    public PollVoteNew setOptionId(final Integer optionId) {
        this.optionId = optionId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public PollVoteNew setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getPollId() {
        return this.pollId;
    }
    
    public PollVoteNew setPollId(final Integer pollId) {
        this.pollId = pollId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public PollVoteNew setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pollId, this.optionId, this.ownerId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PollVoteNew pollVoteNew = (PollVoteNew)o;
        return Objects.equals(this.pollId, pollVoteNew.pollId) && Objects.equals(this.userId, pollVoteNew.userId) && Objects.equals(this.ownerId, pollVoteNew.ownerId) && Objects.equals(this.optionId, pollVoteNew.optionId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PollVoteNew{");
        sb.append("pollId=").append(this.pollId);
        sb.append(", userId=").append(this.userId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", optionId=").append(this.optionId);
        sb.append('}');
        return sb.toString();
    }
}
