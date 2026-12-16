// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.service;

import ru.cwcode.cwutils.scheduler.annotationRepeatable.Repeat;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import java.util.Iterator;
import ru.cwcode.tkach.comprador.data.AutoSellArea;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.Map;
import ru.cwcode.tkach.comprador.config.AutoSellAreaRepository;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class AutoSellAreaService
{
    private AutoSellAreaRepository autoSellAreaRepository;
    transient Map<Player, Boolean> isInAutoSellArea;
    
    public AutoSellAreaService() {
        this.isInAutoSellArea = Map.of();
    }
    
    public boolean isInAutoSellArea(final Player player) {
        if (this.autoSellAreaRepository.skipAreaCheck) {
            return true;
        }
        final Boolean isInArea = this.isInAutoSellArea.get(player);
        if (isInArea == null) {
            return this.isInAutoSellArea(player.getLocation());
        }
        return isInArea;
    }
    
    private boolean isInAutoSellArea(@NotNull final Location location) {
        if (this.autoSellAreaRepository.skipAreaCheck) {
            return true;
        }
        for (final AutoSellArea autoSellArea : this.autoSellAreaRepository.list()) {
            if (autoSellArea.contains(location)) {
                return true;
            }
        }
        return false;
    }
    
    @Repeat(delay = 20L, async = true)
    private void tick() {
        if (this.autoSellAreaRepository.skipAreaCheck) {
            return;
        }
        this.isInAutoSellArea = Bukkit.getOnlinePlayers().stream().collect(Collectors.toMap(x -> x, x -> this.isInAutoSellArea(x.getLocation())));
    }
}
