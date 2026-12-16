// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Player;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Entity;

public interface kN
{
    void a(final Entity p0, final float p1);
    
    float N(final Entity p0);
    
    float O(final Entity p0);
    
    float P(final Entity p0);
    
    void c(final Entity p0, final float p1);
    
    void e(final Entity p0, final boolean p1);
    
    void Q(final Entity p0);
    
    void b(final Entity p0, final float p1);
    
    @Deprecated
    void a(final Entity p0, final double p1, final double p2, final double p3);
    
    @Deprecated
    void b(final Entity p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6);
    
    void a(final Entity p0, final double p1, final double p2, final double p3, final float p4, final float p5, final boolean p6);
    
    void b(final Entity p0, final double p1, final double p2, final double p3);
    
    void a(final Entity p0, final Object p1);
    
    Object R(final Entity p0);
    
    void S(final Entity p0);
    
    void a(final Mob p0, final boolean p1);
    
    boolean a(final Mob p0);
    
    void a(final Entity p0, final float p1, final float p2);
    
    boolean T(final Entity p0);
    
    void e(final Player p0, final int p1);
    
    void a(final Player p0, final int... p1);
    
    ItemStack d(final Projectile p0);
    
    void a(final Entity p0, final byte p1);
    
    default void U(final Entity entity) {
        this.a(entity, (byte)32);
    }
    
    int F(final Location p0);
    
    default void a(final Player player, final LivingEntity livingEntity) {
    }
    
    void a(final PacketEvent p0, final boolean p1);
    
    void c(final LivingEntity p0, final boolean p1);
}
