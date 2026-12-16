// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.calls.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StartResponse implements Validable
{
    @SerializedName("broadcast_ov_id")
    private String broadcastOvId;
    @SerializedName("broadcast_video_id")
    private String broadcastVideoId;
    @SerializedName("call_id")
    private String callId;
    @SerializedName("join_link")
    @Required
    private String joinLink;
    @SerializedName("ok_join_link")
    @Required
    private String okJoinLink;
    
    public String getBroadcastOvId() {
        return this.broadcastOvId;
    }
    
    public StartResponse setBroadcastOvId(final String broadcastOvId) {
        this.broadcastOvId = broadcastOvId;
        return this;
    }
    
    public String getBroadcastVideoId() {
        return this.broadcastVideoId;
    }
    
    public StartResponse setBroadcastVideoId(final String broadcastVideoId) {
        this.broadcastVideoId = broadcastVideoId;
        return this;
    }
    
    public String getCallId() {
        return this.callId;
    }
    
    public StartResponse setCallId(final String callId) {
        this.callId = callId;
        return this;
    }
    
    public String getJoinLink() {
        return this.joinLink;
    }
    
    public StartResponse setJoinLink(final String joinLink) {
        this.joinLink = joinLink;
        return this;
    }
    
    public String getOkJoinLink() {
        return this.okJoinLink;
    }
    
    public StartResponse setOkJoinLink(final String okJoinLink) {
        this.okJoinLink = okJoinLink;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.broadcastOvId, this.callId, this.broadcastVideoId, this.joinLink, this.okJoinLink);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StartResponse startResponse = (StartResponse)o;
        return Objects.equals(this.broadcastOvId, startResponse.broadcastOvId) && Objects.equals(this.joinLink, startResponse.joinLink) && Objects.equals(this.broadcastVideoId, startResponse.broadcastVideoId) && Objects.equals(this.okJoinLink, startResponse.okJoinLink) && Objects.equals(this.callId, startResponse.callId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StartResponse{");
        sb.append("broadcastOvId='").append(this.broadcastOvId).append("'");
        sb.append(", joinLink='").append(this.joinLink).append("'");
        sb.append(", broadcastVideoId='").append(this.broadcastVideoId).append("'");
        sb.append(", okJoinLink='").append(this.okJoinLink).append("'");
        sb.append(", callId='").append(this.callId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
