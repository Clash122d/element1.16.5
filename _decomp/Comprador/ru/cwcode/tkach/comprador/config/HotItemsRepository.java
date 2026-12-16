// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.config;

import lombok.Generated;
import ru.cwcode.tkach.config.repository.RepositoryEntry;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.comprador.data.HotItemData;
import org.bukkit.Material;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class HotItemsRepository extends YmlRepository<Material, HotItemData>
{
    long refreshDuration;
    int hotItemsAmount;
    
    public HotItemsRepository() {
        this.refreshDuration = 10800000L;
        this.hotItemsAmount = 6;
        this.put((RepositoryEntry)new HotItemData(Material.STONE, 1.0, 100));
        this.put((RepositoryEntry)new HotItemData(Material.PODZOL, 1.0, 100));
        this.put((RepositoryEntry)new HotItemData(Material.DIRT, 1.0, 100));
    }
    
    @Generated
    public long getRefreshDuration() {
        return this.refreshDuration;
    }
    
    @Generated
    public int getHotItemsAmount() {
        return this.hotItemsAmount;
    }
}
