// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.tags.TagsFluid;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.item.enchantment.EnchantmentManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.entity.EntityLiving;
import org.bukkit.craftbukkit.v1_18_R2.inventory.CraftItemStack;
import net.minecraft.world.item.ItemStack;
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
        return (this.configuration.item() != null) ? CraftItemStack.asNMSCopy(this.configuration.item()) : ((this.getHandle() instanceof EntityLiving) ? ((EntityLiving)this.getHandle()).es() : null);
    }
    
    @Override
    protected float getDamage(final int tickDifference) {
        return this.getStrength(this.getHandle().s.a_(new BlockPosition(this.x, this.y, this.z))) * (tickDifference + 1) * this.configuration.blockStrengthModifier();
    }
    
    private net.minecraft.world.entity.Entity getHandle() {
        return NMSImpl.getHandle(this.entity);
    }
    
    protected float getStrength(final IBlockData block) {
        final float base = block.h((IBlockAccess)null, BlockPosition.b);
        return (base < 0.0f) ? 0.0f : (this.isDestroyable(block) ? (this.strengthMod(block) / base / 30.0f) : (1.0f / base / 100.0f));
    }
    
    private boolean isDestroyable(final IBlockData block) {
        if (block.s()) {
            return true;
        }
        final ItemStack current = this.getCurrentItem();
        return current != null && current.b(block);
    }
    
    @Override
    protected void setBlockDamage(final int modifiedDamage) {
        ((WorldServer)this.getHandle().s).a(this.getHandle().ae(), new BlockPosition(this.x, this.y, this.z), modifiedDamage);
    }
    
    private float strengthMod(final IBlockData block) {
        final ItemStack itemstack = this.getCurrentItem();
        float f = itemstack.a(block);
        if (this.getHandle() instanceof EntityLiving) {
            final EntityLiving handle = (EntityLiving)this.getHandle();
            if (f > 1.0f) {
                final int i = EnchantmentManager.f(handle);
                if (i > 0) {
                    f += i * i + 1;
                }
            }
            if (MobEffectUtil.a(handle)) {
                f *= 1.0f + (MobEffectUtil.b(handle) + 1) * 0.2f;
            }
            if (handle.a(MobEffects.d)) {
                float f2 = 1.0f;
                switch (handle.b(MobEffects.d).c()) {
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
            if (handle.a(TagsFluid.a) && !EnchantmentManager.h(handle)) {
                f /= 5.0f;
            }
        }
        if (!this.entity.isOnGround()) {
            f /= 5.0f;
        }
        return f;
    }
}
