// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old;

import ru.cwcode.tkach.locale.wrapper.adventure.MiniMessageWrapper;
import net.kyori.adventure.text.serializer.plain.PlainComponentSerializer;
import org.bukkit.Bukkit;
import java.util.UUID;
import net.kyori.adventure.title.Title;
import java.time.Duration;
import java.util.Iterator;
import net.kyori.adventure.audience.ForwardingAudience;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.messageDirection.MessageDirection;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.entity.Player;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.paper.old.placeholders.ItemStackPlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.PlayerPlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.UnparsedStringPlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.NumberPlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.DatePlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.BooleanPlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.ComponentPlaceholderType;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;
import ru.cwcode.tkach.locale.paper.old.placeholders.StringPlaceholderType;
import ru.cwcode.tkach.locale.placeholders.PlaceholderTypesRegistryImpl;
import ru.cwcode.tkach.locale.placeholders.PlaceholderTypesRegistry;
import ru.cwcode.tkach.locale.platform.MiniLocale;

public class MiniLocaleOld extends MiniLocale
{
    MiniMessageWrapperOld miniMessageWrapper;
    MessagePreprocessor messagePreprocessor;
    PlaceholderTypesRegistry placeholderTypesRegistry;
    
    public MiniLocaleOld() {
        this.miniMessageWrapper = new MiniMessageWrapperOld();
        this.messagePreprocessor = new MessagePreprocessor();
        (this.placeholderTypesRegistry = new PlaceholderTypesRegistryImpl()).registerType(new StringPlaceholderType());
        this.placeholderTypesRegistry.registerType(new ComponentPlaceholderType());
        this.placeholderTypesRegistry.registerType(new BooleanPlaceholderType());
        this.placeholderTypesRegistry.registerType(new DatePlaceholderType());
        this.placeholderTypesRegistry.registerType(new NumberPlaceholderType());
        this.placeholderTypesRegistry.registerType(new UnparsedStringPlaceholderType());
        this.placeholderTypesRegistry.registerType(new PlayerPlaceholderType());
        this.placeholderTypesRegistry.registerType(new ItemStackPlaceholderType());
    }
    
    @Override
    public Component legacySection(final String message) {
        return LegacyComponentSerializer.legacySection().deserialize(message);
    }
    
    @Override
    public String getLanguage(final Audience receiver) {
        String language;
        if (receiver instanceof final Player player) {
            language = player.locale().getLanguage();
        }
        else {
            language = null;
        }
        return language;
    }
    
    @Override
    public void send(final Message message, final MessageDirection direction, final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        for (final Audience audience : audiences) {
            if (audience instanceof final ForwardingAudience forwardingAudience) {
                for (final Audience a : forwardingAudience.audiences()) {
                    direction.send(a, message.get(placeholders, a));
                }
            }
            else {
                direction.send(audience, message.get(placeholders, audience));
            }
        }
    }
    
    @Override
    public void showTitle(final Audience audience, final Component title, final Component subtitle, final int fadeIn, final int stay, final int fadeOut) {
        audience.showTitle(Title.title((title == null) ? Component.empty() : title, (subtitle == null) ? Component.empty() : subtitle, Title.Times.of(Duration.ofMillis(fadeIn), Duration.ofMillis(stay), Duration.ofMillis(fadeOut))));
    }
    
    @Override
    public boolean isPlayer(final Audience audience) {
        return audience instanceof Player;
    }
    
    @Override
    public Audience getOnlinePlayer(final UUID uuid) {
        return (Audience)Bukkit.getPlayer(uuid);
    }
    
    @Override
    public Audience getPlayer(final String name) {
        return (Audience)Bukkit.getPlayer(name);
    }
    
    @Override
    public String plain(final Component component) {
        return PlainComponentSerializer.plain().serialize(component);
    }
    
    @Override
    public Audience getOnlinePlayers() {
        return Audience.audience(Bukkit.getOnlinePlayers());
    }
    
    @Override
    public MiniMessageWrapper miniMessageWrapper() {
        return this.miniMessageWrapper;
    }
    
    @Override
    public MessagePreprocessor messagePreprocessor() {
        return this.messagePreprocessor;
    }
    
    @Override
    public Audience console() {
        return (Audience)Bukkit.getConsoleSender();
    }
    
    @Override
    public String legacyAmpersand(final Component component) {
        return LegacyComponentSerializer.legacyAmpersand().serialize(component);
    }
    
    @Override
    public Component legacyAmpersand(final String message) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(message);
    }
    
    @Override
    public Placeholders emptyPlaceholders() {
        return new PlaceholdersOld();
    }
    
    @Override
    public PlaceholderTypesRegistry placeholderTypesRegistry() {
        return this.placeholderTypesRegistry;
    }
}
