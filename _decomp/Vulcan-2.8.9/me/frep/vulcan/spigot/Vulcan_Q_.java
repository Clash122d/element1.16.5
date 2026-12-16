// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import dev.geco.gsit.api.event.PlayerGetUpCrawlEvent;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import dev.geco.gsit.api.event.PlayerCrawlEvent;
import dev.geco.gsit.api.event.PlayerGetUpPlayerSitEvent;
import org.bukkit.event.EventHandler;
import dev.geco.gsit.api.event.PlayerPlayerSitEvent;
import org.bukkit.event.Listener;

public class Vulcan_Q_ implements Listener
{
    private static int[] Vulcan_K;
    private static final long a;
    
    @EventHandler
    public void Vulcan_j(final PlayerPlayerSitEvent playerPlayerSitEvent) {
        final long n = Vulcan_Q_.a ^ 0x37B9E5068FBL;
        final int[] vulcan_H = Vulcan_H();
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { playerPlayerSitEvent.getPlayer() });
        final int[] array = vulcan_H;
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
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_DV(new Object[] { true });
    }
    
    @EventHandler
    public void Vulcan_n(final PlayerGetUpPlayerSitEvent playerGetUpPlayerSitEvent) {
        final long n = Vulcan_Q_.a ^ 0x167AB6AAC9DCL;
        final int[] vulcan_H = Vulcan_H();
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { playerGetUpPlayerSitEvent.getPlayer() });
        final int[] array = vulcan_H;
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
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_DV(new Object[] { false });
    }
    
    @EventHandler
    public void Vulcan_m(final PlayerCrawlEvent playerCrawlEvent) {
        final long n = Vulcan_Q_.a ^ 0x1828659FEEFDL;
        final int[] vulcan_H = Vulcan_H();
        final Player player = playerCrawlEvent.getPlayer();
        final int[] array = vulcan_H;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Label_0061: {
            Vulcan_eR vulcan_eR = null;
            Label_0059: {
                try {
                    vulcan_eR = vulcan_x;
                    if (array != null) {
                        break Label_0061;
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
            try {
                vulcan_eR.Vulcan_F(new Object[0]).Vulcan_Da(new Object[] { true });
                if (AbstractCheck.Vulcan_U() == 0) {
                    Vulcan_S(new int[1]);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
    }
    
    @EventHandler
    public void Vulcan_o(final PlayerGetUpCrawlEvent playerGetUpCrawlEvent) {
        final long n = Vulcan_Q_.a ^ 0x1198EC2F1CC6L;
        final int[] vulcan_H = Vulcan_H();
        final Player player = playerGetUpCrawlEvent.getPlayer();
        final int[] array = vulcan_H;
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
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_Da(new Object[] { false });
        if (array != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public static void Vulcan_S(final int[] vulcan_K) {
        Vulcan_Q_.Vulcan_K = vulcan_K;
    }
    
    public static int[] Vulcan_H() {
        return Vulcan_Q_.Vulcan_K;
    }
    
    static {
        a = Vulcan_a.a(1809124877708172264L, 8341137018190810780L, MethodHandles.lookup().lookupClass()).a(136099968239244L);
        if (Vulcan_H() != null) {
            Vulcan_S(new int[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
