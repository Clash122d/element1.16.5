// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.velocity;

import ru.cwcode.tkach.locale.wrapper.adventure.MiniMessageWrapper;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import java.util.UUID;
import net.kyori.adventure.title.Title;
import java.time.Duration;
import java.util.Iterator;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.messageDirection.MessageDirection;
import ru.cwcode.tkach.locale.Message;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.velocity.placeholders.UnparsedStringPlaceholderType;
import ru.cwcode.tkach.locale.velocity.placeholders.NumberPlaceholderType;
import ru.cwcode.tkach.locale.velocity.placeholders.DatePlaceholderType;
import ru.cwcode.tkach.locale.velocity.placeholders.BooleanPlaceholderType;
import ru.cwcode.tkach.locale.velocity.placeholders.ComponentLikePlaceholderType;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;
import ru.cwcode.tkach.locale.velocity.placeholders.StringPlaceholderType;
import ru.cwcode.tkach.locale.placeholders.PlaceholderTypesRegistryImpl;
import ru.cwcode.tkach.locale.placeholders.PlaceholderTypesRegistry;
import com.velocitypowered.api.proxy.ProxyServer;
import ru.cwcode.tkach.locale.platform.MiniLocale;

public class MiniLocaleVelocity extends MiniLocale
{
    MiniMessageWrapperVelocity miniMessageWrapper;
    MessagePreprocessor messagePreprocessor;
    ProxyServer proxyServer;
    PlaceholderTypesRegistry placeholderTypesRegistry;
    
    public MiniLocaleVelocity(final ProxyServer proxyServer) {
        this.miniMessageWrapper = new MiniMessageWrapperVelocity();
        this.messagePreprocessor = new MessagePreprocessor();
        (this.placeholderTypesRegistry = new PlaceholderTypesRegistryImpl()).registerType(new StringPlaceholderType());
        this.placeholderTypesRegistry.registerType(new ComponentLikePlaceholderType());
        this.placeholderTypesRegistry.registerType(new BooleanPlaceholderType());
        this.placeholderTypesRegistry.registerType(new DatePlaceholderType());
        this.placeholderTypesRegistry.registerType(new NumberPlaceholderType());
        this.placeholderTypesRegistry.registerType(new UnparsedStringPlaceholderType());
        this.proxyServer = proxyServer;
    }
    
    @Override
    public Component legacySection(final String message) {
        return LegacyComponentSerializer.legacySection().deserialize(message);
    }
    
    @Override
    public String getLanguage(final Audience receiver) {
        String s;
        if (receiver instanceof final Player player) {
            s = ((player.getEffectiveLocale() != null) ? player.getEffectiveLocale().getLanguage() : null);
        }
        else {
            s = null;
        }
        return s;
    }
    
    @Override
    public void send(final Message message, final MessageDirection direction, final Iterable<? extends Audience> audiences, final Placeholders placeholders) {
        for (final Audience audience : audiences) {
            audience.forEachAudience(item -> direction.send(item, message.get(placeholders, item)));
        }
    }
    
    @Override
    public void showTitle(final Audience audience, final Component title, final Component subtitle, final int fadeIn, final int stay, final int fadeOut) {
        audience.showTitle(Title.title((title == null) ? Component.empty() : title, (subtitle == null) ? Component.empty() : subtitle, Title.Times.times(Duration.ofMillis(fadeIn), Duration.ofMillis(stay), Duration.ofMillis(fadeOut))));
    }
    
    @Override
    public boolean isPlayer(final Audience audience) {
        return audience instanceof Player;
    }
    
    @Override
    public Audience getOnlinePlayer(final UUID uuid) {
        return this.proxyServer.getPlayer(uuid).orElse(null);
    }
    
    @Override
    public Audience getPlayer(final String name) {
        return this.proxyServer.getPlayer(name).orElse(null);
    }
    
    @Override
    public String plain(final Component component) {
        return PlainTextComponentSerializer.plainText().serialize(component);
    }
    
    @Override
    public Audience getOnlinePlayers() {
        return Audience.audience(this.proxyServer.getAllPlayers());
    }
    
    @Override
    public MiniMessageWrapper miniMessageWrapper() {
        return this.miniMessageWrapper;
    }
    
    @Override
    public ru.cwcode.tkach.locale.platform.MessagePreprocessor messagePreprocessor() {
        return this.messagePreprocessor;
    }
    
    @Override
    public Audience console() {
        return (Audience)this.proxyServer.getConsoleCommandSource();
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
        return new PlaceholdersVelocity();
    }
    
    @Override
    public PlaceholderTypesRegistry placeholderTypesRegistry() {
        return this.placeholderTypesRegistry;
    }
}
