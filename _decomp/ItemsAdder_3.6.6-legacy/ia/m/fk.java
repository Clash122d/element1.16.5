// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;
import org.bukkit.event.Listener;

public class fK implements Listener
{
    PacketAdapter ou;
    
    public void register() {
        ms.a((PacketListener)(this.ou = new fL(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).types(new PacketType[] { PacketType$Play$Server.SCOREBOARD_SCORE }))));
        sf.b((Listener)this, (Plugin)Main.iU());
    }
    
    public void unregister() {
        ms.b((PacketListener)this.ou);
    }
}
