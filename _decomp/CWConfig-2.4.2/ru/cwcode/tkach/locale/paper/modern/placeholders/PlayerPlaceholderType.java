// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.modern.placeholders;

import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.Tag;
import org.bukkit.OfflinePlayer;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class PlayerPlaceholderType implements PlaceholderType<TagResolver>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof OfflinePlayer;
    }
    
    @Override
    public TagResolver convert(final String key, final Object value) {
        final OfflinePlayer offlinePlayer = (OfflinePlayer)value;
        final Player onlinePlayer = offlinePlayer.getPlayer();
        return (TagResolver)TagResolver.resolver(key.toLowerCase(), (onlinePlayer != null) ? Tag.selfClosingInserting(onlinePlayer.displayName()) : Tag.selfClosingInserting((Component)Component.text(offlinePlayer.getName())));
    }
}
