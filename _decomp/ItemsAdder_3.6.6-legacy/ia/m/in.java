// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.ChatColor;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.Location;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.Material;
import com.comphenix.protocol.wrappers.BlockPosition;
import java.util.function.Consumer;
import java.util.function.BiPredicate;
import java.util.List;
import org.bukkit.entity.Player;

public class iN
{
    private final Player Fl;
    private final List<String> Fm;
    private BiPredicate<Player, String[]> Fn;
    private boolean Fo;
    private Consumer<BlockPosition> Fp;
    
    iN(final Player fl, final List<String> fm) {
        this.Fl = fl;
        this.Fm = fm;
    }
    
    void a(final Consumer<BlockPosition> fp) {
        this.Fp = fp;
    }
    
    public iN jE() {
        this.Fo = true;
        return this;
    }
    
    public iN a(final BiPredicate<Player, String[]> fn) {
        this.Fn = fn;
        return this;
    }
    
    public void jF() {
        final Location location = this.Fl.getLocation();
        location.setY((double)(location.getBlockY() - 4));
        this.Fl.sendBlockChange(location, Material.OAK_SIGN.createBlockData());
        this.Fl.sendSignChange(location, (String[])null);
        final BlockPosition blockPosition = new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ());
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.OPEN_SIGN_EDITOR);
        packet.getBlockPositionModifier().write(0, (Object)blockPosition);
        try {
            ProtocolLibrary.getProtocolManager().sendServerPacket(this.Fl, packet);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        this.Fp.accept(blockPosition);
    }
    
    private String bJ(final String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }
}
