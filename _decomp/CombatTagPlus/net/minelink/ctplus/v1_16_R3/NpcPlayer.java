// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.v1_16_R3;

import java.util.Iterator;
import com.mojang.authlib.properties.Property;
import java.util.Map;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minelink.ctplus.compat.api.NpcNameGeneratorFactory;
import java.util.UUID;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_16_R3.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minelink.ctplus.compat.api.NpcIdentity;
import net.minecraft.server.v1_16_R3.EntityPlayer;

public final class NpcPlayer extends EntityPlayer
{
    private NpcIdentity identity;
    
    private NpcPlayer(final MinecraftServer minecraftserver, final WorldServer worldserver, final GameProfile gameprofile, final PlayerInteractManager playerinteractmanager) {
        super(minecraftserver, worldserver, gameprofile, playerinteractmanager);
    }
    
    public static NpcPlayer valueOf(final Player player) {
        final MinecraftServer minecraftServer = MinecraftServer.getServer();
        final WorldServer worldServer = ((CraftWorld)player.getWorld()).getHandle();
        final PlayerInteractManager playerInteractManager = new PlayerInteractManager(worldServer);
        final GameProfile gameProfile = new GameProfile(UUID.randomUUID(), NpcNameGeneratorFactory.getNameGenerator().generate(player));
        for (final Map.Entry<String, Property> entry : ((CraftPlayer)player).getProfile().getProperties().entries()) {
            gameProfile.getProperties().put((Object)entry.getKey(), (Object)entry.getValue());
        }
        final NpcPlayer npcPlayer = new NpcPlayer(minecraftServer, worldServer, gameProfile, playerInteractManager);
        npcPlayer.identity = new NpcIdentity(player);
        new NpcPlayerConnection(npcPlayer);
        return npcPlayer;
    }
    
    public NpcIdentity getNpcIdentity() {
        return this.identity;
    }
}
