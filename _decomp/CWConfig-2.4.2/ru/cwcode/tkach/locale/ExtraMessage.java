// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.messageDirection.MessageDirections;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.messageDirection.MessageDirection;
import ru.cwcode.tkach.locale.data.SoundData;
import java.util.Map;
import java.io.Serializable;

public class ExtraMessage extends Message implements Serializable
{
    private static final long serialVersionUID = 1L;
    Map<String, Message> extraDirections;
    SoundData sound;
    TitleMessage title;
    
    @Override
    public void send(final MessageDirection direction, final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        if (this.message != null) {
            MiniLocale.getInstance().send(this, direction, audiences, placeholders);
        }
        if (this.title != null) {
            audiences.forEach(x -> this.title.show(x, placeholders));
        }
        if (this.extraDirections != null) {
            this.extraDirections.forEach((directionCandidate, msg) -> {
                final MessageDirection messageDirection = MessageDirections.values().get(directionCandidate);
                if (messageDirection != null) {
                    msg.send(messageDirection, audiences, placeholders);
                }
                return;
            });
        }
        if (this.sound != null) {
            audiences.forEach(audience -> this.sound.play(audience));
        }
    }
    
    public Map<String, Message> getExtraDirections() {
        return this.extraDirections;
    }
    
    public void setExtraDirections(final Map<String, Message> extraDirections) {
        this.extraDirections = extraDirections;
    }
    
    public SoundData getSound() {
        return this.sound;
    }
    
    public void setSound(final SoundData sound) {
        this.sound = sound;
    }
    
    public TitleMessage getTitle() {
        return this.title;
    }
    
    public void setTitle(final TitleMessage title) {
        this.title = title;
    }
    
    public ExtraMessage() {
    }
    
    public ExtraMessage(final String... message) {
        super(message);
    }
    
    public ExtraMessage(final String message) {
        super(message);
    }
    
    public ExtraMessage(final Component message) {
        super(message);
    }
    
    public ExtraMessage(final Mode mode, final String... message) {
        super(mode, message);
    }
    
    public ExtraMessage(final String message, final Mode mode) {
        super(message, mode);
    }
}
