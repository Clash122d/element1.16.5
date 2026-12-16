// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Player;
import com.google.common.collect.Maps;
import java.util.Map;

public final class Vulcan_Y
{
    private final Map Vulcan_N;
    private static boolean Vulcan_P;
    private static final long a;
    
    public Vulcan_Y() {
        this.Vulcan_N = Maps.newConcurrentMap();
    }
    
    public Vulcan_eR Vulcan_x(final Object[] array) {
        return this.Vulcan_N.get(((Player)array[0]).getUniqueId());
    }
    
    public void Vulcan_w(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = Vulcan_Y.a ^ (long)array[1];
        final boolean vulcan_d = Vulcan_d();
        this.Vulcan_N.put(player.getUniqueId(), new Vulcan_eR(player));
        if (vulcan_d) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public void Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = Vulcan_Y.a ^ longValue;
        final boolean vulcan_d = Vulcan_d();
        this.Vulcan_N.remove(player.getUniqueId());
        final boolean b = vulcan_d;
        boolean b3 = false;
        Label_0073: {
            Label_0064: {
                try {
                    if (AbstractCheck.Vulcan_U() != 0) {
                        return;
                    }
                    final boolean b2 = b;
                    if (b2) {
                        break Label_0064;
                    }
                    break Label_0064;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b2 = b;
                    if (b2) {
                        b3 = false;
                        break Label_0073;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b3 = true;
        }
        Vulcan_E(b3);
    }
    
    public Collection Vulcan_w(final Object[] array) {
        return this.Vulcan_N.values();
    }
    
    public static void Vulcan_E(final boolean vulcan_P) {
        Vulcan_Y.Vulcan_P = vulcan_P;
    }
    
    public static boolean Vulcan_d() {
        return Vulcan_Y.Vulcan_P;
    }
    
    public static boolean Vulcan_A() {
        final boolean vulcan_d = Vulcan_d();
        try {
            if (!vulcan_d) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-5827346599418009828L, 6890008458804972309L, MethodHandles.lookup().lookupClass()).a(252373335957203L);
        if (Vulcan_d()) {
            Vulcan_E(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
