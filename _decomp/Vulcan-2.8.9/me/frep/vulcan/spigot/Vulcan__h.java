// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import com.dre.brewery.api.events.PlayerPushEvent;
import org.bukkit.event.Listener;

public class Vulcan__h implements Listener
{
    private static String[] Vulcan_O;
    private static final long a;
    
    @EventHandler
    public void Vulcan_I(final PlayerPushEvent playerPushEvent) {
        final long n = Vulcan__h.a ^ 0x3974DEA68DE5L;
        final String[] vulcan_l = Vulcan_l();
        final Player player = playerPushEvent.getPlayer();
        final String[] array = vulcan_l;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Vulcan_eR vulcan_eR = null;
        Label_0059: {
            try {
                vulcan_eR = vulcan_x;
                if (array != null) {
                    break Label_0059;
                }
                if (vulcan_eR != null) {
                    break Label_0059;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_pm(new Object[] { 0 });
        if (array != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public static void Vulcan__(final String[] vulcan_O) {
        Vulcan__h.Vulcan_O = vulcan_O;
    }
    
    public static String[] Vulcan_l() {
        return Vulcan__h.Vulcan_O;
    }
    
    static {
        a = Vulcan_a.a(-3750697221297279227L, -7356986832727558318L, MethodHandles.lookup().lookupClass()).a(29991430669040L);
        if (Vulcan_l() != null) {
            Vulcan__(new String[1]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
