// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.event;

import org.bukkit.OfflinePlayer;
import org.by1337.bauction.Main;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;

public class Event implements Placeholderable
{
    @NotNull
    private final Player player;
    @NotNull
    private final EventType type;
    @NotNull
    private final Placeholderable placeholder;
    
    public Event(@NotNull final Player player, @NotNull final EventType type, @NotNull final Placeholderable placeholder) {
        this.player = player;
        this.placeholder = placeholder;
        this.type = type;
    }
    
    public String replace(final String string) {
        return Main.getMessage().setPlaceholders((OfflinePlayer)this.player, this.placeholder.replace(string));
    }
    
    @NotNull
    public Player getPlayer() {
        return this.player;
    }
    
    @NotNull
    public EventType getType() {
        return this.type;
    }
}
