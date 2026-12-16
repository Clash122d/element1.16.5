// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.Objects;
import java.util.List;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.PacketType;
import java.util.HashMap;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.wrappers.BlockPosition;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public class iL
{
    private static final int Fc = 9;
    private static final int Fd = 4;
    private static final String Fe = "{\"text\":\"%s\"}";
    private static final String Ff = "minecraft:sign";
    private final Plugin Fg;
    private final Map<Player, iN> Fh;
    private final Map<Player, BlockPosition> Fi;
    final PacketAdapter Fj;
    
    public iL(final Plugin fg) {
        this.Fg = fg;
        this.Fh = new HashMap<Player, iN>();
        this.Fi = new HashMap<Player, BlockPosition>();
        this.Fj = new iM(this, this.Fg, new PacketType[] { PacketType$Play$Client.UPDATE_SIGN });
        this.fq();
    }
    
    public iN a(final Player obj, final List<String> obj2) {
        Objects.requireNonNull(obj, "player");
        Objects.requireNonNull(obj2, "text");
        final iN in = new iN(obj, obj2);
        in.a(blockPosition -> {
            this.Fi.put(key, blockPosition);
            this.Fh.putIfAbsent(key, value);
            return;
        });
        return in;
    }
    
    private void fq() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)this.Fj);
    }
}
