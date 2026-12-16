// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.gameprofile;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import com.mojang.authlib.properties.Property;
import io.github.repooper.packetevents.utils.player.Skin;
import org.bukkit.entity.Player;
import com.mojang.authlib.GameProfile;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.Bukkit;
import java.util.UUID;

class GameProfileUtil_8
{
    private static final long a;
    
    public static Object Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final String s = (String)array[2];
        final long n = GameProfileUtil_8.a ^ longValue;
        final String[] vulcan_o = WrappedGameProfile.Vulcan_o();
        final Player player = Bukkit.getPlayer(uuid);
        final String[] array2 = vulcan_o;
        Object cast = null;
        Label_0061: {
            Player player2;
            try {
                player2 = (Player)(cast = player);
                if (array2 != null) {
                    return new WrappedPacket(new NMSPacket(cast), NMSUtils.entityHumanClass).readObject(0, GameProfile.class);
                }
                if (player2 != null) {
                    break Label_0061;
                }
                return new GameProfile(uuid, s);
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (player2 == null) {
                    return new GameProfile(uuid, s);
                }
                cast = NMSUtils.entityHumanClass.cast(NMSUtils.Vulcan_J(new Object[] { player }));
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return new WrappedPacket(new NMSPacket(cast), NMSUtils.entityHumanClass).readObject(0, GameProfile.class);
    }
    
    public static WrappedGameProfile Vulcan_A(final Object[] array) {
        final GameProfile gameProfile = (GameProfile)array[0];
        return new WrappedGameProfile(gameProfile.getId(), gameProfile.getName());
    }
    
    public static void Vulcan_x(final Object[] array) {
        final Object o = array[0];
        final Skin skin = (Skin)array[1];
        ((GameProfile)o).getProperties().put((Object)"textures", (Object)new Property(skin.Vulcan_F(new Object[0]), skin.Vulcan_j(new Object[0])));
    }
    
    public static Skin Vulcan_Z(final Object[] array) {
        final Object o = array[0];
        final long n = GameProfileUtil_8.a ^ (long)array[1];
        final String[] vulcan_o = WrappedGameProfile.Vulcan_o();
        final Property property = ((GameProfile)o).getProperties().get((Object)"textures").iterator().next();
        final String[] array2 = vulcan_o;
        final Skin skin = new Skin(property.getValue(), property.getSignature());
        if (array2 != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return skin;
    }
    
    static {
        a = Vulcan_a.a(845162110896748917L, -9152222619481085283L, MethodHandles.lookup().lookupClass()).a(103258018455162L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
