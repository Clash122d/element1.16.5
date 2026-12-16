// 
// Decompiled by Procyon v0.6.0
// 

package me.william278.husksync.bukkit.data;

import org.bukkit.World;
import java.time.Instant;
import java.util.List;
import java.util.Date;
import java.util.Map;
import org.bukkit.entity.EntityType;
import org.bukkit.Material;
import org.bukkit.Statistic;
import java.util.HashMap;
import java.util.ArrayList;
import java.io.Serializable;

public class DataSerializer
{
    @Deprecated
    record AdvancementRecord(String advancementKey, ArrayList<String> awardedAdvancementCriteria) implements Serializable {}
    
    record StatisticData(HashMap<Statistic, Integer> untypedStatisticValues, HashMap<Statistic, HashMap<Material, Integer>> blockStatisticValues, HashMap<Statistic, HashMap<Material, Integer>> itemStatisticValues, HashMap<Statistic, HashMap<EntityType, Integer>> entityStatisticValues) implements Serializable {}
    
    record AdvancementRecordDate(String key, Map<String, Date> criteriaMap) implements Serializable {
        public AdvancementRecordDate(final String key, final List<String> criteriaList) {
            this(key, new HashMap<String, Date>() {
                {
                    criteriaList.forEach(s -> this.put(s, Date.from(Instant.EPOCH)));
                }
            });
        }
    }
    
    record PlayerLocation(double x, double y, double z, float yaw, float pitch, String worldName, World.Environment environment) implements Serializable {}
}
