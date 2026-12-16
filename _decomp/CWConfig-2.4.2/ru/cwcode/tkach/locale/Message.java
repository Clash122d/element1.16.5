// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import ru.cwcode.tkach.locale.messageDirection.ActionBarDirection;
import ru.cwcode.tkach.locale.wrapper.adventure.AudienceWrapper;
import ru.cwcode.tkach.locale.messageDirection.SubtitleDirection;
import ru.cwcode.tkach.locale.messageDirection.TitleDirection;
import java.util.Iterator;
import java.util.UUID;
import ru.cwcode.tkach.locale.messageDirection.ChatDirection;
import java.util.List;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.messageDirection.MessageDirection;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.collections.CollectionUtils;
import java.util.regex.Pattern;
import java.io.Serializable;

public class Message implements Serializable
{
    private static final long serialVersionUID = 1L;
    public static final Pattern LEGACY_AMPERSAND;
    public static final Pattern LEGACY_SECTION;
    public static final Placeholders EMPTY_PLACEHOLDERS;
    protected String message;
    
    public Message() {
    }
    
    public Message(final String... message) {
        this(CollectionUtils.toString((Object[])message, "", "\n", true));
    }
    
    public Message(final String message) {
        this.message = message;
    }
    
    public Message(final Component message) {
        this.message = LegacyComponentSerializer.legacySection().serialize(message);
    }
    
    public Message(final Mode mode, final String... message) {
        this(CollectionUtils.toString((Object[])message, "", "\n", true), mode);
    }
    
    public Message(final String message, final Mode mode) {
        this.message = message;
        switch (mode) {
            case LEGACY_AMPERSAND: {
                this.message = MiniLocale.getInstance().miniMessageWrapper().serialize(MiniLocale.getInstance().legacyAmpersand(message)).replaceAll("\\\\", "");
                break;
            }
            case LEGACY_SECTION: {
                this.message = MiniLocale.getInstance().miniMessageWrapper().serialize(MiniLocale.getInstance().legacySection(message)).replaceAll("\\\\", "");
                break;
            }
        }
    }
    
    public void send(final MessageDirection direction, final Audience audience) {
        this.send(direction, audience, Message.EMPTY_PLACEHOLDERS);
    }
    
    public void send(final MessageDirection direction, final Iterable<? extends Audience> audiences) {
        this.send(direction, audiences, Message.EMPTY_PLACEHOLDERS);
    }
    
    public void send(final MessageDirection direction, final Audience audience, final Placeholders placeholders) {
        this.send(direction, List.of(audience), placeholders);
    }
    
    public void send(final MessageDirection direction, final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        if (this.message == null) {
            return;
        }
        MiniLocale.getInstance().send(this, direction, audiences, placeholders);
    }
    
    public Component get() {
        final MiniLocale ml = MiniLocale.getInstance();
        return MiniLocale.getInstance().miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.message, null));
    }
    
    public Component get(final Placeholders placeholders) {
        final MiniLocale ml = MiniLocale.getInstance();
        return ml.miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.message, null), placeholders);
    }
    
    public Component get(final Audience receiver) {
        final MiniLocale ml = MiniLocale.getInstance();
        return ml.miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.message, receiver));
    }
    
    public Component get(final Placeholders placeholders, final Audience receiver) {
        final MiniLocale ml = MiniLocale.getInstance();
        return ml.miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.message, receiver), placeholders);
    }
    
    public Component get(final Audience receiver, final Placeholders placeholders) {
        return this.get(placeholders, receiver);
    }
    
    public void send(final Audience audience) {
        this.send(ChatDirection.INSTANCE, audience);
    }
    
    public void send(final Audience audience, final Placeholders placeholders) {
        this.send(ChatDirection.INSTANCE, audience, placeholders);
    }
    
    public void send(final UUID maybeOfflinePlayer) {
        final Audience player = MiniLocale.getInstance().getOnlinePlayer(maybeOfflinePlayer);
        if (player != null) {
            this.send(player);
        }
    }
    
    public void send(final UUID maybeOfflinePlayer, final Placeholders placeholders) {
        final Audience player = MiniLocale.getInstance().getOnlinePlayer(maybeOfflinePlayer);
        if (player != null) {
            this.send(player, placeholders);
        }
    }
    
    public void send(final String playerName) {
        final Audience player = MiniLocale.getInstance().getPlayer(playerName);
        if (player != null) {
            this.send(player);
        }
    }
    
    public void send(final String playerName, final Placeholders placeholders) {
        final Audience player = MiniLocale.getInstance().getPlayer(playerName);
        if (player != null) {
            this.send(player, placeholders);
        }
    }
    
    public void send(final Iterable<String> playerNames) {
        for (final String playerName : playerNames) {
            this.send(playerName);
        }
    }
    
    public void send(final Iterable<String> playerNames, final Placeholders placeholders) {
        for (final String playerName : playerNames) {
            this.send(playerName, placeholders);
        }
    }
    
    public void sendTitle(final Audience audience) {
        this.send(TitleDirection.INSTANCE, audience);
    }
    
    public void sendTitle(final Audience audience, final Placeholders placeholders) {
        this.send(TitleDirection.INSTANCE, audience, placeholders);
    }
    
    public void sendTitle(final Iterable<? extends Audience> audiences) {
        this.send(TitleDirection.INSTANCE, audiences);
    }
    
    public void sendTitle(final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        this.send(TitleDirection.INSTANCE, audiences, placeholders);
    }
    
    public void sendSubtitle(final Audience audience) {
        this.send(SubtitleDirection.INSTANCE, audience);
    }
    
    public void sendSubtitle(final Audience audience, final Placeholders placeholders) {
        this.send(SubtitleDirection.INSTANCE, audience, placeholders);
    }
    
    public void sendSubtitle(final Iterable<? extends Audience> audiences) {
        this.send(SubtitleDirection.INSTANCE, audiences);
    }
    
    public void sendSubtitle(final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        this.send(SubtitleDirection.INSTANCE, audiences, placeholders);
    }
    
    public void broadcast() {
        this.send(ChatDirection.INSTANCE, AudienceWrapper.onlinePlayers());
    }
    
    public void broadcast(final MessageDirection direction) {
        this.send(direction, AudienceWrapper.onlinePlayers());
    }
    
    public void broadcast(final MessageDirection direction, final Placeholders placeholders) {
        this.send(direction, AudienceWrapper.onlinePlayers(), placeholders);
    }
    
    public void broadcast(final Placeholders placeholders) {
        this.send(ChatDirection.INSTANCE, AudienceWrapper.onlinePlayers(), placeholders);
    }
    
    public void sendActionBar(final Audience audience) {
        this.send(ActionBarDirection.INSTANCE, audience);
    }
    
    public void sendActionBar(final Audience audience, final Placeholders placeholders) {
        this.send(ActionBarDirection.INSTANCE, audience, placeholders);
    }
    
    public void sendActionBar(final Iterable<? extends Audience> audiences) {
        this.send(ActionBarDirection.INSTANCE, audiences);
    }
    
    public void sendActionBar(final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        this.send(ActionBarDirection.INSTANCE, audiences, placeholders);
    }
    
    public void console() {
        this.send(ChatDirection.INSTANCE, MiniLocale.getInstance().console());
    }
    
    public void console(final Placeholders placeholders) {
        this.send(ChatDirection.INSTANCE, MiniLocale.getInstance().console(), placeholders);
    }
    
    public String getLegacy() {
        return MiniLocale.getInstance().legacyAmpersand(this.get());
    }
    
    public String getLegacy(final Placeholders placeholders) {
        return MiniLocale.getInstance().legacyAmpersand(this.get(placeholders));
    }
    
    public String getLegacy(final Audience receiver) {
        return MiniLocale.getInstance().legacyAmpersand(this.get(receiver));
    }
    
    public String getLegacy(final Placeholders placeholders, final Audience receiver) {
        return MiniLocale.getInstance().legacyAmpersand(this.get(placeholders, receiver));
    }
    
    public String getLegacySection() {
        return LegacyComponentSerializer.legacySection().serialize(this.get());
    }
    
    public String getLegacySection(final Placeholders placeholders) {
        return LegacyComponentSerializer.legacySection().serialize(this.get(placeholders));
    }
    
    public String getLegacySection(final Audience receiver) {
        return LegacyComponentSerializer.legacySection().serialize(this.get(receiver));
    }
    
    public String getLegacySection(final Placeholders placeholders, final Audience receiver) {
        return LegacyComponentSerializer.legacySection().serialize(this.get(placeholders, receiver));
    }
    
    public String getText() {
        return MiniLocale.getInstance().plain(this.get());
    }
    
    public String getText(final Audience receiver) {
        return MiniLocale.getInstance().plain(this.get(receiver));
    }
    
    public String getText(final Placeholders placeholders) {
        return MiniLocale.getInstance().plain(this.get(placeholders));
    }
    
    public String getText(final Placeholders placeholders, final Audience receiver) {
        return MiniLocale.getInstance().plain(this.get(placeholders, receiver));
    }
    
    public String serialize() {
        return this.message;
    }
    
    public boolean isNotEmpty() {
        return !this.message.isEmpty();
    }
    
    public boolean isEmpty() {
        return this.message.isEmpty();
    }
    
    public static Message parse(final String message) {
        Mode mode;
        if (isAmpersand(message)) {
            mode = Mode.LEGACY_AMPERSAND;
        }
        else if (isSection(message)) {
            mode = Mode.LEGACY_SECTION;
        }
        else {
            mode = Mode.MINI_MESSAGE;
        }
        return new Message(message, mode);
    }
    
    public static boolean isAmpersand(final String message) {
        return Message.LEGACY_AMPERSAND.matcher(message).find();
    }
    
    public static boolean isSection(final String message) {
        return Message.LEGACY_SECTION.matcher(message).find();
    }
    
    static {
        LEGACY_AMPERSAND = Pattern.compile("&[\\d#abcdefklmnrx]");
        LEGACY_SECTION = Pattern.compile("§[\\d#abcdefklmnrx]");
        EMPTY_PLACEHOLDERS = MiniLocale.getInstance().emptyPlaceholders();
    }
}
