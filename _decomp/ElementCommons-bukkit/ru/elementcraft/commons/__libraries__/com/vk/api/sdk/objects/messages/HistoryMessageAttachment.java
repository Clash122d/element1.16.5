// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.Doc;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class HistoryMessageAttachment implements Validable
{
    @SerializedName("audio")
    private Audio audio;
    @SerializedName("audio_message")
    private AudioMessage audioMessage;
    @SerializedName("doc")
    private Doc doc;
    @SerializedName("graffiti")
    private Graffiti graffiti;
    @SerializedName("market")
    private MarketItem market;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("type")
    @Required
    private HistoryMessageAttachmentType type;
    
    public Audio getAudio() {
        return this.audio;
    }
    
    public HistoryMessageAttachment setAudio(final Audio audio) {
        this.audio = audio;
        return this;
    }
    
    public AudioMessage getAudioMessage() {
        return this.audioMessage;
    }
    
    public HistoryMessageAttachment setAudioMessage(final AudioMessage audioMessage) {
        this.audioMessage = audioMessage;
        return this;
    }
    
    public Doc getDoc() {
        return this.doc;
    }
    
    public HistoryMessageAttachment setDoc(final Doc doc) {
        this.doc = doc;
        return this;
    }
    
    public Graffiti getGraffiti() {
        return this.graffiti;
    }
    
    public HistoryMessageAttachment setGraffiti(final Graffiti graffiti) {
        this.graffiti = graffiti;
        return this;
    }
    
    public MarketItem getMarket() {
        return this.market;
    }
    
    public HistoryMessageAttachment setMarket(final MarketItem market) {
        this.market = market;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public HistoryMessageAttachment setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public HistoryMessageAttachmentType getType() {
        return this.type;
    }
    
    public HistoryMessageAttachment setType(final HistoryMessageAttachmentType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.market, this.doc, this.photo, this.graffiti, this.audio, this.audioMessage, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HistoryMessageAttachment historyMessageAttachment = (HistoryMessageAttachment)o;
        return Objects.equals(this.market, historyMessageAttachment.market) && Objects.equals(this.doc, historyMessageAttachment.doc) && Objects.equals(this.photo, historyMessageAttachment.photo) && Objects.equals(this.graffiti, historyMessageAttachment.graffiti) && Objects.equals(this.audio, historyMessageAttachment.audio) && Objects.equals(this.audioMessage, historyMessageAttachment.audioMessage) && Objects.equals(this.type, historyMessageAttachment.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("HistoryMessageAttachment{");
        sb.append("market=").append(this.market);
        sb.append(", doc=").append(this.doc);
        sb.append(", photo=").append(this.photo);
        sb.append(", graffiti=").append(this.graffiti);
        sb.append(", audio=").append(this.audio);
        sb.append(", audioMessage=").append(this.audioMessage);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
