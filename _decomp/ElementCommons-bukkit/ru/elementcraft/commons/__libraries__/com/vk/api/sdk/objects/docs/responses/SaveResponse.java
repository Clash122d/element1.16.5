// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.DocAttachmentType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Graffiti;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.Doc;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.AudioMessage;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveResponse implements Validable
{
    @SerializedName("audio_message")
    private AudioMessage audioMessage;
    @SerializedName("doc")
    private Doc doc;
    @SerializedName("graffiti")
    private Graffiti graffiti;
    @SerializedName("type")
    private DocAttachmentType type;
    
    public AudioMessage getAudioMessage() {
        return this.audioMessage;
    }
    
    public SaveResponse setAudioMessage(final AudioMessage audioMessage) {
        this.audioMessage = audioMessage;
        return this;
    }
    
    public Doc getDoc() {
        return this.doc;
    }
    
    public SaveResponse setDoc(final Doc doc) {
        this.doc = doc;
        return this;
    }
    
    public Graffiti getGraffiti() {
        return this.graffiti;
    }
    
    public SaveResponse setGraffiti(final Graffiti graffiti) {
        this.graffiti = graffiti;
        return this;
    }
    
    public DocAttachmentType getType() {
        return this.type;
    }
    
    public SaveResponse setType(final DocAttachmentType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.doc, this.graffiti, this.audioMessage, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveResponse saveResponse = (SaveResponse)o;
        return Objects.equals(this.doc, saveResponse.doc) && Objects.equals(this.graffiti, saveResponse.graffiti) && Objects.equals(this.audioMessage, saveResponse.audioMessage) && Objects.equals(this.type, saveResponse.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveResponse{");
        sb.append("doc=").append(this.doc);
        sb.append(", graffiti=").append(this.graffiti);
        sb.append(", audioMessage=").append(this.audioMessage);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
