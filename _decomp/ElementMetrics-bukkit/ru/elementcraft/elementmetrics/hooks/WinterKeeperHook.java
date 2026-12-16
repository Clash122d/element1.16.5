// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.hooks;

import ru.elementcraft.elementmetrics.common.metrics.Metric;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.sort.SortMethod;
import ru.elementcraft.elementmetrics.common.PlayTimeFilter;
import org.apache.poi.ss.usermodel.Sheet;

public interface WinterKeeperHook
{
    List<? extends Metric> processSpellsWinter(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository);
    
    List<? extends Metric> processQuestsWinterKeeper(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository);
}
