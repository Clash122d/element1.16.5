// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.player;

import org.bukkit.entity.Player;
import splug.slib.commands.data.CommandData;

public interface PlayerCommandData extends CommandData
{
    void setPlayer(final Player p0);
    
    Player getPlayer();
}
