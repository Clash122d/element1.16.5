// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.block.Block;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0014
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                   j\u0002\b\u000bj\u0002\b\fj\u0002\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/commons/paper/FlowerType;", "", "material", "Lorg/bukkit/Material;", "<init>", "(Ljava/lang/String;ILorg/bukkit/Material;)V", "getMaterial", "()Lorg/bukkit/Material;", "ALLIUM", "AZURE_BLUET", "BLUE_ORCHID", "DANDELION", "LILAC", "ORANGE_TULIP", "OXEYE_DAISY", "PEONY", "PINK_TULIP", "POPPY", "RED_TULIP", "ROSE_BUSH", "SUNFLOWER", "WHITE_TULIP", "CHORUS_FLOWER", "isRelated", "", "block", "Lorg/bukkit/block/Block;", "paper" })
public enum FlowerType
{
    @NotNull
    private final Material material;
    
    ALLIUM(Material.ALLIUM), 
    AZURE_BLUET(Material.AZURE_BLUET), 
    BLUE_ORCHID(Material.BLUE_ORCHID), 
    DANDELION(Material.DANDELION), 
    LILAC(Material.LILAC), 
    ORANGE_TULIP(Material.ORANGE_TULIP), 
    OXEYE_DAISY(Material.OXEYE_DAISY), 
    PEONY(Material.PEONY), 
    PINK_TULIP(Material.PINK_TULIP), 
    POPPY(Material.POPPY), 
    RED_TULIP(Material.RED_TULIP), 
    ROSE_BUSH(Material.ROSE_BUSH), 
    SUNFLOWER(Material.SUNFLOWER), 
    WHITE_TULIP(Material.WHITE_TULIP), 
    CHORUS_FLOWER(Material.CHORUS_FLOWER);
    
    private static final /* synthetic */ FlowerType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private FlowerType(final Material material) {
        this.material = material;
    }
    
    @NotNull
    public final Material getMaterial() {
        return this.material;
    }
    
    public final boolean isRelated(@NotNull final Block block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.getType() == this.material;
    }
    
    @NotNull
    public static EnumEntries<FlowerType> getEntries() {
        return FlowerType.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])FlowerType.$VALUES);
    }
}
