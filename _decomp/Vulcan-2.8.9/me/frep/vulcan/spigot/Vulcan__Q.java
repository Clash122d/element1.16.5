// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.LivingEntity;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.event.Listener;

public class Vulcan__Q implements Listener
{
    private static final long a;
    
    @EventHandler(ignoreCancelled = true)
    public void Vulcan_y(final EntityResurrectEvent entityResurrectEvent) {
        final long n = Vulcan__Q.a ^ 0x74421F0AC0C2L;
        final AbstractCheck[] vulcan_f = Vulcan_Q2.Vulcan_f();
        LivingEntity livingEntity2 = null;
        Label_0035: {
            LivingEntity livingEntity;
            try {
                livingEntity = (livingEntity2 = entityResurrectEvent.getEntity());
                if (vulcan_f != null) {
                    break Label_0035;
                }
                final boolean b = livingEntity instanceof Player;
                if (b) {
                    break Label_0035;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = livingEntity instanceof Player;
                if (!b) {
                    return;
                }
                livingEntity2 = entityResurrectEvent.getEntity();
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { (Player)livingEntity2 });
        Vulcan_eR vulcan_eR = null;
        Label_0091: {
            try {
                vulcan_eR = vulcan_x;
                if (vulcan_f != null) {
                    break Label_0091;
                }
                if (vulcan_eR != null) {
                    break Label_0091;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
            return;
        }
        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_Dd(new Object[0]);
    }
    
    static {
        a = Vulcan_a.a(-5657192866740418232L, -6980477095504106876L, MethodHandles.lookup().lookupClass()).a(162962857674122L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
