// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task;

import ru.elementcraft.dailytasks.model.task.impl.EnchantItemTask;
import ru.elementcraft.dailytasks.model.task.impl.CatchFishTask;
import ru.elementcraft.dailytasks.model.task.impl.UseDyeTask;
import ru.elementcraft.dailytasks.model.task.impl.TameAnyAnimalTask;
import ru.elementcraft.dailytasks.model.task.impl.BreakAnyBlockTask;
import ru.elementcraft.dailytasks.model.task.impl.MineOreTask;
import ru.elementcraft.dailytasks.model.task.impl.HarvestCropTask;
import ru.elementcraft.dailytasks.model.task.impl.KillMobInSpecificBiomeTask;
import ru.elementcraft.dailytasks.model.task.impl.KillMonsterTask;
import ru.elementcraft.dailytasks.model.task.impl.KillPlayerTask;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.model.task.impl.ChopWoodTask;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000R
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\b\u001a\u00020	2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010
                                                   \u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u001a\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/TaskFactories;", "", "createChopWoodTask", "Lru/elementcraft/dailytasks/model/task/impl/ChopWoodTask;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "createKillPlayerTask", "Lru/elementcraft/dailytasks/model/task/impl/KillPlayerTask;", "createKillSpecificMobTask", "Lru/elementcraft/dailytasks/model/task/impl/KillMonsterTask;", "createKillSpecificMobInSpecificBiome", "Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask;", "createHarvestCropTask", "Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask;", "createMineOreTask", "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask;", "createBreakAnyBlockTask", "Lru/elementcraft/dailytasks/model/task/impl/BreakAnyBlockTask;", "createTameAnyAnimalTask", "Lru/elementcraft/dailytasks/model/task/impl/TameAnyAnimalTask;", "createUseDyeTask", "Lru/elementcraft/dailytasks/model/task/impl/UseDyeTask;", "createCatchFishTask", "Lru/elementcraft/dailytasks/model/task/impl/CatchFishTask;", "createEnchantItemTask", "Lru/elementcraft/dailytasks/model/task/impl/EnchantItemTask;", "element-daily-tasks" })
public interface TaskFactories
{
    @NotNull
    ChopWoodTask createChopWoodTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    KillPlayerTask createKillPlayerTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    KillMonsterTask createKillSpecificMobTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    KillMobInSpecificBiomeTask createKillSpecificMobInSpecificBiome(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    HarvestCropTask createHarvestCropTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    MineOreTask createMineOreTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    BreakAnyBlockTask createBreakAnyBlockTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    TameAnyAnimalTask createTameAnyAnimalTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    UseDyeTask createUseDyeTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    CatchFishTask createCatchFishTask(@Nullable final SerializedTaskData serializedData);
    
    @NotNull
    EnchantItemTask createEnchantItemTask(@Nullable final SerializedTaskData serializedData);
}
