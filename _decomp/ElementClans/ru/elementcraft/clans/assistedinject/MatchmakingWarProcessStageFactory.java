// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.assistedinject;

import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.model.war.stage.impl.MatchmakingWarProcessStage;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0018
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u0007\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/clans/assistedinject/MatchmakingWarProcessStageFactory;", "", "create", "Lru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage;", "firstClanId", "", "secondClanId", "element-clans" })
public interface MatchmakingWarProcessStageFactory
{
    @NotNull
    MatchmakingWarProcessStage create(@Assisted("firstClanId") final int firstClanId, @Assisted("secondClanId") final int secondClanId);
}
