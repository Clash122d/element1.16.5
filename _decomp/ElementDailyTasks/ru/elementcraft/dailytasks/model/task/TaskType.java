// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.enums.EnumEntries;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                   j\u0002\b\u000bj\u0002\b\fj\u0002\bj\u0002\b\u000e¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/TaskType;", "", "<init>", "(Ljava/lang/String;I)V", "KILL_SPECIFIC_MOB", "KILL_SPECIFIC_MOB_IN_SPECIFIC_BIOME", "KILL_PLAYER", "CHOP_WOOD", "HARVEST_CROP", "MINE_ORE", "BREAK_ANY_BLOCK", "TAME_ANY_ANIMAL", "USE_DYE", "CATCH_FISH", "ENCHANT_ITEM", "element-daily-tasks" })
public enum TaskType
{
    KILL_SPECIFIC_MOB, 
    KILL_SPECIFIC_MOB_IN_SPECIFIC_BIOME, 
    KILL_PLAYER, 
    CHOP_WOOD, 
    HARVEST_CROP, 
    MINE_ORE, 
    BREAK_ANY_BLOCK, 
    TAME_ANY_ANIMAL, 
    USE_DYE, 
    CATCH_FISH, 
    ENCHANT_ITEM;
    
    private static final /* synthetic */ TaskType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<TaskType> getEntries() {
        return (EnumEntries<TaskType>)TaskType.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])TaskType.$VALUES);
    }
}
