// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer.compatibility;

import java.util.List;
import org.bukkit.entity.Player;

public interface Announcer
{
    void send(final Player p0, final String p1);
    
    void send(final Player p0, final List<String> p1);
}
