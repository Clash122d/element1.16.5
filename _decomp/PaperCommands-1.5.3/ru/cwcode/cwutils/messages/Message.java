// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import net.kyori.adventure.text.format.TextDecoration;
import java.util.Iterator;
import java.util.Map;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.Collection;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.TextComponent;

public abstract class Message
{
    private TextComponent message;
    
    public Message(final TextComponent message) {
        this.message = message;
    }
    
    public Message(final String message) {
        this(from(message));
    }
    
    public abstract void send(final Audience p0);
    
    public abstract void send(final String p0, final Collection<? extends Audience> p1);
    
    public abstract void sendActionBar(final Audience p0);
    
    public abstract void sendActionBar(final String p0, final Collection<? extends Audience> p1);
    
    @Override
    protected abstract Message clone();
    
    public static TextComponent from(final String message) {
        return LegacyComponentSerializer.legacySection().deserialize(message);
    }
    
    public static String from(final Component message) {
        return LegacyComponentSerializer.legacySection().serialize(message);
    }
    
    public Message placeholder(final String placeholder, final Component value) {
        return Placeholder.getInstance(this).replacePlaceholders(placeholder, value);
    }
    
    public Message placeholder(final String placeholder, final String value) {
        return this.placeholder(placeholder, from(value));
    }
    
    public Message placeholder(final String placeholder, final Object value) {
        if (value instanceof final Component component) {
            return this.placeholder(placeholder, component);
        }
        return this.placeholder(placeholder, String.valueOf(value));
    }
    
    public Message placeholders(final Map<String, String> placeholders) {
        Message message = this.clone();
        for (final String placeholder : placeholders.keySet()) {
            message = message.placeholder(placeholder, placeholders.get(placeholder));
        }
        return message;
    }
    
    public TextComponent get() {
        return (TextComponent)this.message.decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
    
    public void set(final TextComponent message) {
        this.message = message;
    }
    
    public void broadcast(final Collection<? extends Audience> receivers) {
        for (final Audience audience : receivers) {
            this.send(audience);
        }
    }
    
    public void broadcastActionBar(final Collection<? extends Audience> receivers) {
        for (final Audience audience : receivers) {
            this.sendActionBar(audience);
        }
    }
    
    @Override
    public String toString() {
        return from(this.message);
    }
}
