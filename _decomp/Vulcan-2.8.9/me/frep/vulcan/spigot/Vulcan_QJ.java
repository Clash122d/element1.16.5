// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.event.player.PlayerRiptideEvent;
import org.bukkit.event.Listener;

public class Vulcan_QJ implements Listener
{
    private static final long a;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void Vulcan_b(final PlayerRiptideEvent playerRiptideEvent) {
        final long n = Vulcan_QJ.a ^ 0x3E545EB9810AL;
        final AbstractCheck[] vulcan_f = Vulcan_Q2.Vulcan_f();
        final Player player = playerRiptideEvent.getPlayer();
        final AbstractCheck[] array = vulcan_f;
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
        vulcan_eR.Vulcan_p(new Object[0]).Vulcan_M8(new Object[] { 0 });
    }
    
    static {
        a = Vulcan_a.a(6044830759396750986L, -4390189521378722666L, MethodHandles.lookup().lookupClass()).a(144170877067502L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
