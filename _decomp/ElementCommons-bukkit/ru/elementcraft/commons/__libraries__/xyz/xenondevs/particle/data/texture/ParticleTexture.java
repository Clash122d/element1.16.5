// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.texture;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import org.bukkit.Material;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.ParticleData;

public class ParticleTexture extends ParticleData
{
    private final Material material;
    private final byte data;
    
    ParticleTexture(final Material material, final byte data) {
        this.material = material;
        this.data = data;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public byte getData() {
        return this.data;
    }
    
    @Override
    public Object toNMSData() {
        final int id = this.getMaterial().getId();
        final byte data = this.getData();
        return (this.getEffect() == ParticleEffect.ITEM_CRACK) ? new int[] { id, data } : new int[] { id | data << 12 };
    }
}
