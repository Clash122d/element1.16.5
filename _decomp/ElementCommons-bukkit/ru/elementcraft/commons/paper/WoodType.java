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
                                                   \u0002\b\u000b
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                   j\u0002\b\u000bj\u0002\b\fj\u0002\b¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/commons/paper/WoodType;", "", "material", "Lorg/bukkit/Material;", "<init>", "(Ljava/lang/String;ILorg/bukkit/Material;)V", "getMaterial", "()Lorg/bukkit/Material;", "OAK", "SPRUCE", "BIRCH", "JUNGLE", "ACACIA", "DARK_OAK", "isRelated", "", "block", "Lorg/bukkit/block/Block;", "paper" })
public enum WoodType
{
    @NotNull
    private final Material material;
    
    OAK(Material.OAK_LOG), 
    SPRUCE(Material.SPRUCE_LOG), 
    BIRCH(Material.BIRCH_LOG), 
    JUNGLE(Material.JUNGLE_LOG), 
    ACACIA(Material.ACACIA_LOG), 
    DARK_OAK(Material.DARK_OAK_LOG);
    
    private static final /* synthetic */ WoodType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private WoodType(final Material material) {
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
    public static EnumEntries<WoodType> getEntries() {
        return WoodType.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])WoodType.$VALUES);
    }
}
