// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.gameprofile;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import net.minecraft.util.com.mojang.authlib.properties.Property;
import io.github.repooper.packetevents.utils.player.Skin;
import org.bukkit.entity.Player;
import net.minecraft.util.com.mojang.authlib.GameProfile;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.Bukkit;
import java.util.UUID;

class GameProfileUtil_7
{
    private static final long a;
    
    public static Object Vulcan_Z(final Object[] array) {
        final UUID uuid = (UUID)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = GameProfileUtil_7.a ^ longValue;
        final String[] vulcan_o = WrappedGameProfile.Vulcan_o();
        final Player player = Bukkit.getPlayer(uuid);
        final String[] array2 = vulcan_o;
        Object cast = null;
        Label_0062: {
            Player player2;
            try {
                player2 = (Player)(cast = player);
                if (array2 != null) {
                    return new WrappedPacket(new NMSPacket(cast), NMSUtils.entityHumanClass).readObject(0, GameProfile.class);
                }
                if (player2 != null) {
                    break Label_0062;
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
    
    public static WrappedGameProfile Vulcan_u(final Object[] array) {
        final GameProfile gameProfile = (GameProfile)array[0];
        return new WrappedGameProfile(gameProfile.getId(), gameProfile.getName());
    }
    
    public static void Vulcan_G(final Object[] array) {
        final Object o = array[0];
        final Skin skin = (Skin)array[1];
        ((GameProfile)o).getProperties().put((Object)"textures", (Object)new Property(skin.Vulcan_F(new Object[0]), skin.Vulcan_j(new Object[0])));
    }
    
    public static Skin Vulcan_u(final Object[] array) {
        final Object o = array[0];
        final long n = GameProfileUtil_7.a ^ (long)array[1];
        WrappedGameProfile.Vulcan_o();
        final Property property = ((GameProfile)o).getProperties().get((Object)"textures").iterator().next();
        final String value = property.getValue();
        final String signature = property.getSignature();
        Skin skin;
        try {
            skin = new Skin(value, signature);
            if (AbstractCheck.Vulcan_K() != 0) {
                WrappedGameProfile.Vulcan_V(new String[3]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return skin;
    }
    
    static {
        a = Vulcan_a.a(-5106026267166423610L, 8247294155197237632L, MethodHandles.lookup().lookupClass()).a(191429730489335L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
