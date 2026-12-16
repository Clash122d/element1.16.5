// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch;

import java.util.Collection;
import java.util.HashSet;
import org.bukkit.Material;
import org.bukkit.block.Block;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import java.util.Set;

public class MaterialSet
{
    private final Set<MaterialData> materialDataSet;
    
    public MaterialSet() {
        this.materialDataSet = (Set<MaterialData>)FastSet.objects.create();
    }
    
    public void add(final MaterialData materialData) {
        this.materialDataSet.add(materialData);
    }
    
    public void remove(final MaterialData materialData) {
        this.materialDataSet.remove(materialData);
    }
    
    public boolean contains(final Block block) {
        return this.materialDataSet.contains(new MaterialData(block.getType()));
    }
    
    public boolean contains(final MaterialData materialData) {
        return this.materialDataSet.contains(materialData);
    }
    
    public boolean contains(final Material material) {
        return this.materialDataSet.contains(new MaterialData(material));
    }
    
    public Set<MaterialData> getMaterials() {
        return new HashSet<MaterialData>(this.materialDataSet);
    }
    
    public int size() {
        return this.materialDataSet.size();
    }
}
