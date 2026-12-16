// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.config;

import ru.cwcode.tkach.config.repository.RepositoryEntry;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.World;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.comprador.data.AutoSellArea;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class AutoSellAreaRepository extends YmlRepository<String, AutoSellArea>
{
    public boolean skipAreaCheck;
    
    public AutoSellAreaRepository() {
        this.skipAreaCheck = true;
        final World world = Bukkit.getWorlds().get(0);
        this.put((RepositoryEntry)new AutoSellArea("test", new Location(world, 0.0, 0.0, 0.0), new Location(world, 1.0, 1.0, 1.0)));
    }
}
