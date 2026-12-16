// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.texture;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.PropertyType;
import org.bukkit.inventory.ItemStack;

public final class ItemTexture extends ParticleTexture
{
    private final ItemStack itemStack;
    
    public ItemTexture(final ItemStack itemStack) {
        super((itemStack == null) ? null : itemStack.getType(), (byte)0);
        this.itemStack = itemStack;
    }
    
    @Override
    public Object toNMSData() {
        if (this.getMaterial() == null || this.getData() < 0 || this.getEffect() == null || !this.getEffect().hasProperty(PropertyType.REQUIRES_ITEM)) {
            return null;
        }
        if (ReflectionUtils.MINECRAFT_VERSION < 13.0) {
            return super.toNMSData();
        }
        try {
            return ParticleConstants.PARTICLE_PARAM_ITEM_CONSTRUCTOR.newInstance(this.getEffect().getNMSObject(), toNMSItemStack(this.getItemStack()));
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public static Object toNMSItemStack(final ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        try {
            return ParticleConstants.CRAFT_ITEM_STACK_AS_NMS_COPY_METHOD.invoke(null, itemStack);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
