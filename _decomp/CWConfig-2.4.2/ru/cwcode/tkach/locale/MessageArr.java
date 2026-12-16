// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.audience.Audience;
import java.io.Serializable;

public class MessageArr implements Serializable
{
    private static final long serialVersionUID = 1L;
    String[] message;
    
    public MessageArr(final String... message) {
        this.message = message;
    }
    
    public MessageArr() {
    }
    
    public void send(final Audience audience) {
        final MiniLocale ml = MiniLocale.getInstance();
        final String[] preprocessed = ml.messagePreprocessor().preprocess(this.message, audience);
        for (final Component component : ml.miniMessageWrapper().deserialize(preprocessed)) {
            audience.sendMessage(component);
        }
    }
    
    public void send(final Audience audience, final Placeholders placeholders) {
        final MiniLocale ml = MiniLocale.getInstance();
        final List<String> preprocessed = Arrays.asList(ml.messagePreprocessor().preprocess(this.message, audience));
        for (final Component component : ml.miniMessageWrapper().deserialize(preprocessed, placeholders, false)) {
            audience.sendMessage(component);
        }
    }
    
    public List<Component> get() {
        final MiniLocale ml = MiniLocale.getInstance();
        return ml.miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.message, null));
    }
    
    public List<Component> get(final Placeholders placeholders) {
        final MiniLocale ml = MiniLocale.getInstance();
        final List<String> preprocessed = Arrays.asList(ml.messagePreprocessor().preprocess(this.message, null));
        return ml.miniMessageWrapper().deserialize(preprocessed, placeholders, false);
    }
    
    public Message toSingleMessage() {
        return new Message(this.message);
    }
    
    public List<Message> toMessages() {
        return Arrays.stream(this.message).map((Function<? super String, ?>)Message::new).collect((Collector<? super Object, ?, List<Message>>)Collectors.toList());
    }
    
    public List<String> toList() {
        return List.of(this.message);
    }
}
