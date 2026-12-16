// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old.placeholders;

import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import net.kyori.adventure.text.minimessage.Template;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class PlayerPlaceholderType implements PlaceholderType<Template>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof OfflinePlayer;
    }
    
    @Override
    public Template convert(final String key, final Object value) {
        final OfflinePlayer offlinePlayer = (OfflinePlayer)value;
        final Player onlinePlayer = offlinePlayer.getPlayer();
        if (onlinePlayer != null) {
            return Template.of(key, onlinePlayer.displayName());
        }
        return Template.of(key, offlinePlayer.getName());
    }
}
