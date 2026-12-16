// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutAbilities;
import net.minecraft.world.entity.player.PlayerAbilities;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.network.protocol.game.PacketPlayOutGameStateChange;
import net.minecraft.network.protocol.game.PacketPlayOutGameStateChange$a;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType$Play$Server;
import org.bukkit.entity.Player;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = ly.class, version = Version.v1_17_R1)
public class lB implements ly
{
    @Override
    public void b(final Player player, final float f) {
        final PacketContainer packetContainer = new PacketContainer(PacketType$Play$Server.GAME_STATE_CHANGE);
        packetContainer.getSpecificModifier((Class)PacketPlayOutGameStateChange$a.class).write(0, (Object)PacketPlayOutGameStateChange.d);
        packetContainer.getFloat().write(0, (Object)f);
        lw.b(player, packetContainer);
    }
    
    @Override
    public void aW(final Player player) {
        ((CraftPlayer)player).getHandle().updateAbilities();
    }
    
    @Override
    public void a(final Player player, final boolean c, final boolean b, final float f) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        final PlayerAbilities abilities = handle.getAbilities();
        final PlayerAbilities playerAbilities = new PlayerAbilities();
        playerAbilities.b = b;
        playerAbilities.c = c;
        playerAbilities.f = f;
        playerAbilities.d = abilities.d;
        playerAbilities.a = abilities.a;
        playerAbilities.g = abilities.g;
        if (handle.b != null) {
            handle.b.sendPacket((Packet)new PacketPlayOutAbilities(playerAbilities));
        }
    }
}
