// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data;

import org.bukkit.Material;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

record HotItemData(Material material, double price, int limit) implements RepositoryEntry<Material> {
    public Material getKey() {
        return this.material;
    }
}
