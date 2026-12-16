// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutAbilities;
import net.minecraft.server.v1_16_R3.PlayerAbilities;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.PacketPlayOutGameStateChange;
import net.minecraft.server.v1_16_R3.PacketPlayOutGameStateChange$a;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType$Play$Server;
import org.bukkit.entity.Player;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = ly.class, version = Version.v1_16_R3)
public class lA implements ly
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
    public void a(final Player player, final boolean canFly, final boolean isFlying, final float flySpeed) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        final PlayerAbilities abilities = handle.abilities;
        final PlayerAbilities playerAbilities = new PlayerAbilities();
        playerAbilities.isFlying = isFlying;
        playerAbilities.canFly = canFly;
        playerAbilities.flySpeed = flySpeed;
        playerAbilities.canInstantlyBuild = abilities.canInstantlyBuild;
        playerAbilities.isInvulnerable = abilities.isInvulnerable;
        playerAbilities.walkSpeed = abilities.walkSpeed;
        if (handle.playerConnection != null) {
            handle.playerConnection.sendPacket((Packet)new PacketPlayOutAbilities(playerAbilities));
        }
    }
}
