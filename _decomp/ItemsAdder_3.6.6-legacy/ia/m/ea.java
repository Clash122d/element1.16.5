// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class eA implements U
{
    private final Plugin tH;
    private final G tI;
    
    public eA(final Plugin th, final G ti) {
        this.tH = th;
        this.tI = ti;
        sf.a((Listener)this, th);
        ti.aZ.a(new dr<Event>((Class<Event>)ProjectileLaunchEvent.class, (dv<Event>)this::b));
        ti.aZ.a(new dr<Event>((Class<Event>)iF.class, (dv<Event>)this::b));
    }
    
    @ds
    public void b(final ProjectileLaunchEvent projectileLaunchEvent, final eL el, final ItemStack itemStack) {
        el.a((Entity)projectileLaunchEvent.getEntity().getShooter(), bw.ITEM_THROW, ei -> ei.a(projectileLaunchEvent2, el2, itemStack2));
        projectileLaunchEvent.getEntity().setMetadata("IAProjectileNamespacedID", (MetadataValue)new FixedMetadataValue(this.tH, (Object)el.getNamespacedID()));
        projectileLaunchEvent.getEntity().setMetadata("IAProjectileItemStack", (MetadataValue)new FixedMetadataValue(this.tH, (Object)itemStack));
    }
    
    @ds
    public void b(final iF if1, final eL el, final ItemStack itemStack) {
        el.a((Entity)if1.ji(), bw.ITEM_THROW, ei -> ei.a(if2, el2, itemStack2));
        if1.jl().setMetadata("IAProjectileNamespacedID", (MetadataValue)new FixedMetadataValue(this.tH, (Object)el.getNamespacedID()));
        if1.jl().setMetadata("IAProjectileItemStack", (MetadataValue)new FixedMetadataValue(this.tH, (Object)itemStack));
    }
    
    @EventHandler
    public void c(final ProjectileHitEvent projectileHitEvent) {
        if (!projectileHitEvent.getEntity().hasMetadata("IAProjectileNamespacedID")) {
            return;
        }
        final eL n = this.tI.n(projectileHitEvent.getEntity().getMetadata("IAProjectileNamespacedID").get(0).asString());
        final ItemStack itemStack = (ItemStack)projectileHitEvent.getEntity().getMetadata("IAProjectileItemStack").get(0).value();
        if (projectileHitEvent.getHitEntity() == null) {
            n.a((Entity)projectileHitEvent.getEntity().getShooter(), bw.ITEM_HIT_GROUND, ei -> ei.a(projectileHitEvent2, el, itemStack2));
        }
        else {
            n.a((Entity)projectileHitEvent.getEntity().getShooter(), bw.ITEM_HIT_ENTITY, ei2 -> ei2.a(projectileHitEvent3, el2, itemStack3));
        }
    }
}
