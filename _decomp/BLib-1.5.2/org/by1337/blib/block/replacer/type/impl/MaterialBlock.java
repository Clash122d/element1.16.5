// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer.type.impl;

import org.bukkit.Material;
import org.by1337.blib.block.replacer.type.ReplaceBlock;

public class MaterialBlock implements ReplaceBlock
{
    public static final MaterialBlock AIR;
    public final Material material;
    public final int flag;
    
    public MaterialBlock(final Material material) {
        this.material = material;
        this.flag = -1;
    }
    
    public MaterialBlock(final Material material, final int flag) {
        this.material = material;
        this.flag = flag;
    }
    
    @Override
    public Material getType() {
        return this.material;
    }
    
    @Override
    public ReplaceBlock withPlaceFlag(final int flag0) {
        return new MaterialBlock(this.material, flag0);
    }
    
    @Override
    public int getFlag() {
        return this.flag;
    }
    
    static {
        AIR = new MaterialBlock(Material.AIR);
    }
}
