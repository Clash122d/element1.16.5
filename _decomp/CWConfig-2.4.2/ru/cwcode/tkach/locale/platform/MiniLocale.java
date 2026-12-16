// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.platform;

import ru.cwcode.tkach.locale.placeholders.PlaceholderTypesRegistry;
import ru.cwcode.tkach.locale.wrapper.adventure.MiniMessageWrapper;
import java.util.UUID;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.messageDirection.MessageDirection;
import ru.cwcode.tkach.locale.Message;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;

public abstract class MiniLocale
{
    static MiniLocale instance;
    
    public abstract Component legacySection(final String p0);
    
    public abstract String getLanguage(final Audience p0);
    
    public abstract void send(final Message p0, final MessageDirection p1, final Iterable<? extends Audience> p2, final Placeholders p3);
    
    public abstract void showTitle(final Audience p0, final Component p1, final Component p2, final int p3, final int p4, final int p5);
    
    public static MiniLocale getInstance() {
        return MiniLocale.instance;
    }
    
    public static void setInstance(final MiniLocale instance) {
        MiniLocale.instance = instance;
    }
    
    public abstract boolean isPlayer(final Audience p0);
    
    public abstract Audience getOnlinePlayer(final UUID p0);
    
    public abstract Audience getPlayer(final String p0);
    
    public abstract String plain(final Component p0);
    
    public abstract Audience getOnlinePlayers();
    
    public abstract MiniMessageWrapper miniMessageWrapper();
    
    public abstract MessagePreprocessor messagePreprocessor();
    
    public abstract Audience console();
    
    public abstract String legacyAmpersand(final Component p0);
    
    public abstract Component legacyAmpersand(final String p0);
    
    public abstract Placeholders emptyPlaceholders();
    
    public abstract PlaceholderTypesRegistry placeholderTypesRegistry();
}
