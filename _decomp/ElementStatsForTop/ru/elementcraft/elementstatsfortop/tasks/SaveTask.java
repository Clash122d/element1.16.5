// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.tasks;

import lombok.Generated;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;
import org.bukkit.scheduler.BukkitRunnable;

public class SaveTask extends BukkitRunnable
{
    private final StatisticsManager statisticsManager;
    
    public void run() {
        this.statisticsManager.save();
    }
    
    @Generated
    public SaveTask(final StatisticsManager statisticsManager) {
        this.statisticsManager = statisticsManager;
    }
}
