// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import java.util.function.Predicate;
import java.util.Set;
import org.bukkit.entity.Player;
import java.util.regex.Pattern;

public interface AbstractChatEvent
{
    public static final Pattern URL_PATTERN = Pattern.compile("((?:(?:https?)://)?[\\w-_\\.]{2,})\\.([a-zA-Z]{2,3}(?:/\\S+)?)");
    
    boolean isAsynchronous();
    
    boolean isCancelled();
    
    void setCancelled(final boolean toCancel);
    
    String getFormat();
    
    void setFormat(final String format);
    
    String getMessage();
    
    void setMessage(final String message);
    
    Player getPlayer();
    
    Set<Player> recipients();
    
    void removeRecipients(final Predicate<Player> predicate);
    
    void addRecipient(final Player player);
}
