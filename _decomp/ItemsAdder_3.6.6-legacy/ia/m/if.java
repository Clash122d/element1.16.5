// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.entity.EntityEvent;

public class iF extends EntityEvent implements Cancellable
{
    private static final HandlerList DO;
    private final ItemStack DP;
    private final ItemStack DQ;
    private Entity DR;
    private final EquipmentSlot DS;
    private final float DT;
    private boolean DU;
    private boolean cancelled;
    
    public iF(final LivingEntity livingEntity, final ItemStack dp, final ItemStack dq, final Entity dr, final EquipmentSlot ds, final float dt, final boolean du) {
        super((Entity)livingEntity);
        this.DP = dp;
        this.DQ = dq;
        this.DR = dr;
        this.DS = ds;
        this.DT = dt;
        this.DU = du;
    }
    
    public LivingEntity ji() {
        return (LivingEntity)this.entity;
    }
    
    public ItemStack jj() {
        return this.DP;
    }
    
    public ItemStack jk() {
        return this.DQ;
    }
    
    public Entity jl() {
        return this.DR;
    }
    
    public void K(final Entity dr) {
        this.DR = dr;
    }
    
    public EquipmentSlot getHand() {
        return this.DS;
    }
    
    public float jm() {
        return this.DT;
    }
    
    public void Q(final boolean du) {
        this.DU = du;
    }
    
    public boolean jn() {
        return this.DU;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return iF.DO;
    }
    
    public static HandlerList getHandlerList() {
        return iF.DO;
    }
    
    static {
        DO = new HandlerList();
    }
}
