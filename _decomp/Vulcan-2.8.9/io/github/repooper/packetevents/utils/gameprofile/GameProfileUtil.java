// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.gameprofile;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.player.Skin;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.util.UUID;

public class GameProfileUtil
{
    private static final long a;
    
    public static Object Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final String s = (String)array[2];
        final long n = GameProfileUtil.a ^ longValue;
        final long l = n ^ 0x26210881179BL;
        final long i = n ^ 0x2E3789992BEDL;
        try {
            if (NMSUtils.legacyNettyImportMode) {
                return GameProfileUtil_7.Vulcan_Z(new Object[] { uuid, i, s });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return GameProfileUtil_8.Vulcan_b(new Object[] { l, uuid, s });
    }
    
    public static WrappedGameProfile Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = GameProfileUtil.a ^ longValue;
        try {
            if (NMSUtils.legacyNettyImportMode) {
                return GameProfileUtil_7.Vulcan_u(new Object[] { o });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return GameProfileUtil_8.Vulcan_A(new Object[] { o });
    }
    
    public static void Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final Skin skin = (Skin)array[2];
        final long n = GameProfileUtil.a ^ longValue;
        final String[] vulcan_o = WrappedGameProfile.Vulcan_o();
        Label_0094: {
            Label_0056: {
                try {
                    if (vulcan_o != null) {
                        break Label_0094;
                    }
                    final boolean b = NMSUtils.legacyNettyImportMode;
                    if (b) {
                        break Label_0056;
                    }
                    break Label_0094;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = NMSUtils.legacyNettyImportMode;
                    if (!b) {
                        break Label_0094;
                    }
                    GameProfileUtil_7.Vulcan_G(new Object[] { o, skin });
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                final String[] array3;
                final String[] array2 = array3 = vulcan_o;
                Object[] array4 = null;
                if (n > 0L) {
                    if (array2 == null) {
                        return;
                    }
                    array4 = new Object[] { o, skin };
                }
                GameProfileUtil_8.Vulcan_x(array4);
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public static Skin Vulcan_F(final Object[] array) {
        final Object o = array[0];
        final long n = GameProfileUtil.a ^ (long)array[1];
        final long l = n ^ 0x354CB81194C7L;
        final long i = n ^ 0x554186B64C9CL;
        try {
            if (NMSUtils.legacyNettyImportMode) {
                return GameProfileUtil_7.Vulcan_u(new Object[] { o, i });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return GameProfileUtil_8.Vulcan_Z(new Object[] { o, l });
    }
    
    static {
        a = Vulcan_a.a(7353184559421605537L, -5432523970071663493L, MethodHandles.lookup().lookupClass()).a(83327984370312L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
