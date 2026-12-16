// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.texture;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.PropertyType;
import org.bukkit.Material;

public final class BlockTexture extends ParticleTexture
{
    public BlockTexture(final Material material) {
        super(material, (byte)0);
    }
    
    public BlockTexture(final Material material, final byte data) {
        super(material, data);
    }
    
    @Override
    public Object toNMSData() {
        if (this.getMaterial() == null || !this.getMaterial().isBlock() || this.getEffect() == null || !this.getEffect().hasProperty(PropertyType.REQUIRES_BLOCK)) {
            return null;
        }
        if (ReflectionUtils.MINECRAFT_VERSION < 13.0) {
            return super.toNMSData();
        }
        final Object block = this.getBlockData(this.getMaterial());
        if (block == null) {
            return null;
        }
        try {
            return ParticleConstants.PARTICLE_PARAM_BLOCK_CONSTRUCTOR.newInstance(this.getEffect().getNMSObject(), block);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public Object getBlockData(final Material material) {
        try {
            Object block;
            if (ReflectionUtils.MINECRAFT_VERSION < 17.0) {
                final Field blockField = ReflectionUtils.getFieldOrNull(ParticleConstants.BLOCKS_CLASS, material.name(), false);
                if (blockField == null) {
                    return null;
                }
                block = ReflectionUtils.readField(blockField, null);
            }
            else {
                block = ParticleConstants.REGISTRY_GET_METHOD.invoke(ParticleConstants.BLOCK_REGISTRY, ReflectionUtils.getMinecraftKey(material.name().toLowerCase()));
            }
            return ParticleConstants.BLOCK_GET_BLOCK_DATA_METHOD.invoke(block, new Object[0]);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
