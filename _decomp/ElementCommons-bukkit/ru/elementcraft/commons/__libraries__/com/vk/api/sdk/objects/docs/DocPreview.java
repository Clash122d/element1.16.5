// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocPreview implements Validable
{
    @SerializedName("audio_msg")
    private DocPreviewAudioMsg audioMsg;
    @SerializedName("graffiti")
    private DocPreviewGraffiti graffiti;
    @SerializedName("photo")
    private DocPreviewPhoto photo;
    @SerializedName("video")
    private DocPreviewVideo video;
    
    public DocPreviewAudioMsg getAudioMsg() {
        return this.audioMsg;
    }
    
    public DocPreview setAudioMsg(final DocPreviewAudioMsg audioMsg) {
        this.audioMsg = audioMsg;
        return this;
    }
    
    public DocPreviewGraffiti getGraffiti() {
        return this.graffiti;
    }
    
    public DocPreview setGraffiti(final DocPreviewGraffiti graffiti) {
        this.graffiti = graffiti;
        return this;
    }
    
    public DocPreviewPhoto getPhoto() {
        return this.photo;
    }
    
    public DocPreview setPhoto(final DocPreviewPhoto photo) {
        this.photo = photo;
        return this;
    }
    
    public DocPreviewVideo getVideo() {
        return this.video;
    }
    
    public DocPreview setVideo(final DocPreviewVideo video) {
        this.video = video;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.audioMsg, this.photo, this.graffiti, this.video);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocPreview docPreview = (DocPreview)o;
        return Objects.equals(this.audioMsg, docPreview.audioMsg) && Objects.equals(this.photo, docPreview.photo) && Objects.equals(this.graffiti, docPreview.graffiti) && Objects.equals(this.video, docPreview.video);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocPreview{");
        sb.append("audioMsg=").append(this.audioMsg);
        sb.append(", photo=").append(this.photo);
        sb.append(", graffiti=").append(this.graffiti);
        sb.append(", video=").append(this.video);
        sb.append('}');
        return sb.toString();
    }
}
