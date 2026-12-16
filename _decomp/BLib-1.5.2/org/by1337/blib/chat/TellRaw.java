// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat;

import com.google.gson.JsonParseException;
import org.bukkit.entity.Player;

public interface TellRaw
{
    void tell(final String p0, final Player p1) throws JsonParseException;
}
