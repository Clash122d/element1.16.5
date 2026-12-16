// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import org.bukkit.block.Block;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.world.wrapper.BlockInformation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/paper/FastWorldInteractions;", "", "<init>", "()V", "Companion", "paper" })
public final class FastWorldInteractions
{
    @NotNull
    public static final Companion Companion;
    
    private FastWorldInteractions() {
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/commons/paper/FastWorldInteractions$Companion;", "", "<init>", "()V", "setBlock", "", "blockInformation", "Lru/elementcraft/commons/paper/world/wrapper/BlockInformation;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final void setBlock(@NotNull final BlockInformation blockInformation) {
            Intrinsics.checkNotNullParameter(blockInformation, "blockInformation");
            final Block block2 = blockInformation.getLocation().getBlock();
            Intrinsics.checkNotNullExpressionValue(block2, "getBlock(...)");
            final Block block = block2;
            block.setType(blockInformation.getMaterial());
        }
    }
}
