// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.calls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Call implements Validable
{
    @SerializedName("duration")
    private Integer duration;
    @SerializedName("initiator_id")
    @Required
    private Integer initiatorId;
    @SerializedName("participants")
    private Participants participants;
    @SerializedName("receiver_id")
    @Required
    private Integer receiverId;
    @SerializedName("state")
    @Required
    private EndState state;
    @SerializedName("time")
    @Required
    private Integer time;
    @SerializedName("video")
    private Boolean video;
    
    public Integer getDuration() {
        return this.duration;
    }
    
    public Call setDuration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public Integer getInitiatorId() {
        return this.initiatorId;
    }
    
    public Call setInitiatorId(final Integer initiatorId) {
        this.initiatorId = initiatorId;
        return this;
    }
    
    public Participants getParticipants() {
        return this.participants;
    }
    
    public Call setParticipants(final Participants participants) {
        this.participants = participants;
        return this;
    }
    
    public Integer getReceiverId() {
        return this.receiverId;
    }
    
    public Call setReceiverId(final Integer receiverId) {
        this.receiverId = receiverId;
        return this;
    }
    
    public EndState getState() {
        return this.state;
    }
    
    public Call setState(final EndState state) {
        this.state = state;
        return this;
    }
    
    public Integer getTime() {
        return this.time;
    }
    
    public Call setTime(final Integer time) {
        this.time = time;
        return this;
    }
    
    public Boolean getVideo() {
        return this.video;
    }
    
    public Call setVideo(final Boolean video) {
        this.video = video;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.duration, this.receiverId, this.initiatorId, this.state, this.time, this.video, this.participants);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Call call = (Call)o;
        return Objects.equals(this.duration, call.duration) && Objects.equals(this.initiatorId, call.initiatorId) && Objects.equals(this.receiverId, call.receiverId) && Objects.equals(this.state, call.state) && Objects.equals(this.time, call.time) && Objects.equals(this.video, call.video) && Objects.equals(this.participants, call.participants);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Call{");
        sb.append("duration=").append(this.duration);
        sb.append(", initiatorId=").append(this.initiatorId);
        sb.append(", receiverId=").append(this.receiverId);
        sb.append(", state=").append(this.state);
        sb.append(", time=").append(this.time);
        sb.append(", video=").append(this.video);
        sb.append(", participants=").append(this.participants);
        sb.append('}');
        return sb.toString();
    }
}
