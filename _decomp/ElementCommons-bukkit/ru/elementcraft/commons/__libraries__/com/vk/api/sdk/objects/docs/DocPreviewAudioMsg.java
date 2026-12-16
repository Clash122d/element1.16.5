// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocPreviewAudioMsg implements Validable
{
    @SerializedName("duration")
    @Required
    private Integer duration;
    @SerializedName("link_mp3")
    @Required
    private URI linkMp3;
    @SerializedName("link_ogg")
    @Required
    private URI linkOgg;
    @SerializedName("waveform")
    @Required
    private List<Integer> waveform;
    
    public Integer getDuration() {
        return this.duration;
    }
    
    public DocPreviewAudioMsg setDuration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public URI getLinkMp3() {
        return this.linkMp3;
    }
    
    public DocPreviewAudioMsg setLinkMp3(final URI linkMp3) {
        this.linkMp3 = linkMp3;
        return this;
    }
    
    public URI getLinkOgg() {
        return this.linkOgg;
    }
    
    public DocPreviewAudioMsg setLinkOgg(final URI linkOgg) {
        this.linkOgg = linkOgg;
        return this;
    }
    
    public List<Integer> getWaveform() {
        return this.waveform;
    }
    
    public DocPreviewAudioMsg setWaveform(final List<Integer> waveform) {
        this.waveform = waveform;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.duration, this.linkOgg, this.linkMp3, this.waveform);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocPreviewAudioMsg docPreviewAudioMsg = (DocPreviewAudioMsg)o;
        return Objects.equals(this.duration, docPreviewAudioMsg.duration) && Objects.equals(this.linkOgg, docPreviewAudioMsg.linkOgg) && Objects.equals(this.linkMp3, docPreviewAudioMsg.linkMp3) && Objects.equals(this.waveform, docPreviewAudioMsg.waveform);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocPreviewAudioMsg{");
        sb.append("duration=").append(this.duration);
        sb.append(", linkOgg=").append(this.linkOgg);
        sb.append(", linkMp3=").append(this.linkMp3);
        sb.append(", waveform=").append(this.waveform);
        sb.append('}');
        return sb.toString();
    }
}
