// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway.GiveawayWinners;
import ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway.Giveaway;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMediaInfo;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOrigin;
import java.io.Serializable;

public class ExternalReplyInfo implements Serializable
{
    private static final long serialVersionUID = 0L;
    private MessageOrigin origin;
    private Chat chat;
    private Integer message_id;
    private LinkPreviewOptions link_preview_options;
    private Animation animation;
    private Audio audio;
    private PaidMediaInfo paid_media;
    private Document document;
    private PhotoSize[] photo;
    private Sticker sticker;
    private Story story;
    private Video video;
    private VideoNote video_note;
    private Voice voice;
    private Boolean has_media_spoiler;
    private Contact contact;
    private Dice dice;
    private Game game;
    private Giveaway giveaway;
    private GiveawayWinners giveaway_winners;
    private Invoice invoice;
    private Location location;
    private Poll poll;
    private Venue venue;
    
    public MessageOrigin origin() {
        return this.origin;
    }
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer messageId() {
        return this.message_id;
    }
    
    public LinkPreviewOptions linkPreviewOptions() {
        return this.link_preview_options;
    }
    
    public Animation animation() {
        return this.animation;
    }
    
    public Audio audio() {
        return this.audio;
    }
    
    public PaidMediaInfo paidMedia() {
        return this.paid_media;
    }
    
    public Document document() {
        return this.document;
    }
    
    public PhotoSize[] photo() {
        return this.photo;
    }
    
    public Sticker sticker() {
        return this.sticker;
    }
    
    public Story story() {
        return this.story;
    }
    
    public Video video() {
        return this.video;
    }
    
    public VideoNote videoNote() {
        return this.video_note;
    }
    
    public Voice voice() {
        return this.voice;
    }
    
    public Boolean hasMediaSpoiler() {
        return this.has_media_spoiler;
    }
    
    public Contact contact() {
        return this.contact;
    }
    
    public Dice dice() {
        return this.dice;
    }
    
    public Game game() {
        return this.game;
    }
    
    public Giveaway giveaway() {
        return this.giveaway;
    }
    
    public GiveawayWinners giveawayWinners() {
        return this.giveaway_winners;
    }
    
    public Invoice invoice() {
        return this.invoice;
    }
    
    public Location location() {
        return this.location;
    }
    
    public Poll poll() {
        return this.poll;
    }
    
    public Venue venue() {
        return this.venue;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ExternalReplyInfo that = (ExternalReplyInfo)o;
        return Objects.equals(this.origin, that.origin) && Objects.equals(this.chat, that.chat) && Objects.equals(this.message_id, that.message_id) && Objects.equals(this.link_preview_options, that.link_preview_options) && Objects.equals(this.animation, that.animation) && Objects.equals(this.audio, that.audio) && Objects.equals(this.paid_media, that.paid_media) && Objects.equals(this.document, that.document) && Arrays.equals(this.photo, that.photo) && Objects.equals(this.sticker, that.sticker) && Objects.equals(this.story, that.story) && Objects.equals(this.video, that.video) && Objects.equals(this.video_note, that.video_note) && Objects.equals(this.voice, that.voice) && Objects.equals(this.has_media_spoiler, that.has_media_spoiler) && Objects.equals(this.contact, that.contact) && Objects.equals(this.dice, that.dice) && Objects.equals(this.game, that.game) && Objects.equals(this.giveaway, that.giveaway) && Objects.equals(this.giveaway_winners, that.giveaway_winners) && Objects.equals(this.invoice, that.invoice) && Objects.equals(this.location, that.location) && Objects.equals(this.poll, that.poll) && Objects.equals(this.venue, that.venue);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.origin, this.chat, this.message_id, this.link_preview_options, this.animation, this.audio, this.paid_media, this.document, this.sticker, this.story, this.video, this.video_note, this.voice, this.has_media_spoiler, this.contact, this.dice, this.game, this.giveaway, this.giveaway_winners, this.invoice, this.location, this.poll, this.venue);
        result = 31 * result + Arrays.hashCode(this.photo);
        return result;
    }
    
    @Override
    public String toString() {
        return "ExternalReplyInfo{origin=" + this.origin + ", chat=" + this.chat + ", message_id=" + this.message_id + ", link_preview_options=" + this.link_preview_options + ", animation=" + this.animation + ", audio=" + this.audio + ", paid_media=" + this.paid_media + ", document=" + this.document + ", photo=" + Arrays.toString(this.photo) + ", sticker=" + this.sticker + ", story=" + this.story + ", video=" + this.video + ", video_note=" + this.video_note + ", voice=" + this.voice + ", has_media_spoiler=" + this.has_media_spoiler + ", contact=" + this.contact + ", dice=" + this.dice + ", game=" + this.game + ", giveaway=" + this.giveaway + ", giveaway_winners=" + this.giveaway_winners + ", invoice=" + this.invoice + ", location=" + this.location + ", poll=" + this.poll + ", venue=" + this.venue + '}';
    }
}
