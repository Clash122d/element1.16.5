// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AudioMessage implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("duration")
    @Required
    private Integer duration;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("link_mp3")
    @Required
    private URI linkMp3;
    @SerializedName("link_ogg")
    @Required
    private URI linkOgg;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("transcript_error")
    private Integer transcriptError;
    @SerializedName("waveform")
    @Required
    private List<Integer> waveform;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public AudioMessage setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getDuration() {
        return this.duration;
    }
    
    public AudioMessage setDuration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public AudioMessage setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public URI getLinkMp3() {
        return this.linkMp3;
    }
    
    public AudioMessage setLinkMp3(final URI linkMp3) {
        this.linkMp3 = linkMp3;
        return this;
    }
    
    public URI getLinkOgg() {
        return this.linkOgg;
    }
    
    public AudioMessage setLinkOgg(final URI linkOgg) {
        this.linkOgg = linkOgg;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public AudioMessage setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getTranscriptError() {
        return this.transcriptError;
    }
    
    public AudioMessage setTranscriptError(final Integer transcriptError) {
        this.transcriptError = transcriptError;
        return this;
    }
    
    public List<Integer> getWaveform() {
        return this.waveform;
    }
    
    public AudioMessage setWaveform(final List<Integer> waveform) {
        this.waveform = waveform;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.duration, this.transcriptError, this.accessKey, this.linkOgg, this.linkMp3, this.id, this.ownerId, this.waveform);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AudioMessage audioMessage = (AudioMessage)o;
        return Objects.equals(this.duration, audioMessage.duration) && Objects.equals(this.ownerId, audioMessage.ownerId) && Objects.equals(this.accessKey, audioMessage.accessKey) && Objects.equals(this.linkOgg, audioMessage.linkOgg) && Objects.equals(this.linkMp3, audioMessage.linkMp3) && Objects.equals(this.id, audioMessage.id) && Objects.equals(this.waveform, audioMessage.waveform) && Objects.equals(this.transcriptError, audioMessage.transcriptError);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AudioMessage{");
        sb.append("duration=").append(this.duration);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", linkOgg=").append(this.linkOgg);
        sb.append(", linkMp3=").append(this.linkMp3);
        sb.append(", id=").append(this.id);
        sb.append(", waveform=").append(this.waveform);
        sb.append(", transcriptError=").append(this.transcriptError);
        sb.append('}');
        return sb.toString();
    }
}
