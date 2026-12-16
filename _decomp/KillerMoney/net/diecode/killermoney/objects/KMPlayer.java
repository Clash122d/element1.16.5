// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import org.bukkit.entity.Player;

public class KMPlayer
{
    private final Player player;
    
    public KMPlayer(final Player p) {
        this.player = p;
    }
    
    public Player getPlayer() {
        return this.player;
    }
}
