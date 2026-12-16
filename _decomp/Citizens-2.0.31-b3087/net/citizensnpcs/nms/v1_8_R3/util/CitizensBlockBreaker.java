// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import net.minecraft.server.v1_8_R3.Material;
import net.minecraft.server.v1_8_R3.MobEffectList;
import net.minecraft.server.v1_8_R3.EnchantmentManager;
import net.minecraft.server.v1_8_R3.World;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.EntityLiving;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.citizensnpcs.api.npc.BlockBreaker;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.AbstractBlockBreaker;

public class CitizensBlockBreaker extends AbstractBlockBreaker
{
    public CitizensBlockBreaker(final Entity entity, final Block target, final BlockBreakerConfiguration config) {
        super(entity, target, config);
    }
    
    private ItemStack getCurrentItem() {
        return (this.configuration.item() != null) ? CraftItemStack.asNMSCopy(this.configuration.item()) : ((this.getHandle() instanceof EntityLiving) ? ((EntityLiving)this.getHandle()).getEquipment(0) : null);
    }
    
    @Override
    protected float getDamage(final int tickDifference) {
        return this.getStrength(this.getHandle().world.getType(new BlockPosition(this.x, this.y, this.z)).getBlock()) * (tickDifference + 1) * this.configuration.blockStrengthModifier();
    }
    
    private net.minecraft.server.v1_8_R3.Entity getHandle() {
        return NMSImpl.getHandle(this.entity);
    }
    
    private float getStrength(final net.minecraft.server.v1_8_R3.Block block) {
        final float base = block.g((World)null, new BlockPosition(0, 0, 0));
        return (base < 0.0f) ? 0.0f : (this.isDestroyable(block) ? (this.strengthMod(block) / base / 30.0f) : (1.0f / base / 100.0f));
    }
    
    private boolean isDestroyable(final net.minecraft.server.v1_8_R3.Block block) {
        if (block.getMaterial().isAlwaysDestroyable()) {
            return true;
        }
        final ItemStack current = this.getCurrentItem();
        return current != null && current.b(block);
    }
    
    @Override
    protected void setBlockDamage(final int modifiedDamage) {
        this.getHandle().world.c(this.getHandle().getId(), new BlockPosition(this.x, this.y, this.z), modifiedDamage);
    }
    
    private float strengthMod(final net.minecraft.server.v1_8_R3.Block block) {
        final ItemStack itemstack = this.getCurrentItem();
        float f = itemstack.a(block);
        if (this.getHandle() instanceof EntityLiving) {
            final EntityLiving handle = (EntityLiving)this.getHandle();
            if (f > 1.0f) {
                final int i = EnchantmentManager.getDigSpeedEnchantmentLevel(handle);
                if (i > 0) {
                    f += i * i + 1;
                }
            }
            if (handle.hasEffect(MobEffectList.FASTER_DIG)) {
                f *= 1.0f + (handle.getEffect(MobEffectList.FASTER_DIG).getAmplifier() + 1) * 0.2f;
            }
            if (handle.hasEffect(MobEffectList.SLOWER_DIG)) {
                float f2 = 1.0f;
                switch (handle.getEffect(MobEffectList.SLOWER_DIG).getAmplifier()) {
                    case 0: {
                        f2 = 0.3f;
                        break;
                    }
                    case 1: {
                        f2 = 0.09f;
                        break;
                    }
                    case 2: {
                        f2 = 0.0027f;
                        break;
                    }
                    default: {
                        f2 = 8.1E-4f;
                        break;
                    }
                }
                f *= f2;
            }
            if (handle.a(Material.WATER) && !EnchantmentManager.j(handle)) {
                f /= 5.0f;
            }
        }
        if (!this.getHandle().onGround) {
            f /= 5.0f;
        }
        return f;
    }
}
