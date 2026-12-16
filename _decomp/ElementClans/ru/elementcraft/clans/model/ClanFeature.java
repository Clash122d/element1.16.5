// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b 
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006
                                                   
                                                   \u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006
                                                   
                                                   \u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b"j\u0002\b#j\u0002\b$¨\u0006(""" }, d2 = { "Lru/elementcraft/clans/model/ClanFeature;", "", "fromLevel", "", "unlocksBank", "", "unlocksChest", "<init>", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/Integer;)V", "getFromLevel", "()I", "getUnlocksBank", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUnlocksChest", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "EFFECTS", "CHAT", "BROADCAST", "HOME", "CHEST", "BANK", "ROLES", "BANK_200K", "EXCHANGE", "CHEST_18_SLOTS", "BANK_500K", "CHEST_36_SLOTS", "BANK_700K", "CHEST_45_SLOTS", "EFFECTS_2", "BANK_1000K", "CHEST_54_SLOTS", "EXCHANGE_2", "RECALL", "ALL_FACTIONS_EFFECTS", "isApplicable", "", "forLevel", "element-clans" })
public enum ClanFeature
{
    private final int fromLevel;
    @Nullable
    private final Long unlocksBank;
    @Nullable
    private final Integer unlocksChest;
    
    EFFECTS(1, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    CHAT(2, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    BROADCAST(3, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    HOME(4, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    CHEST(5, (Long)null, Integer.valueOf(9), 2, (DefaultConstructorMarker)null), 
    BANK(6, Long.valueOf(100000L), (Integer)null, 4, (DefaultConstructorMarker)null), 
    ROLES(7, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    BANK_200K(8, Long.valueOf(200000L), (Integer)null, 4, (DefaultConstructorMarker)null), 
    EXCHANGE(9, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    CHEST_18_SLOTS(10, (Long)null, Integer.valueOf(18), 2, (DefaultConstructorMarker)null), 
    BANK_500K(11, Long.valueOf(500000L), (Integer)null, 4, (DefaultConstructorMarker)null), 
    CHEST_36_SLOTS(12, (Long)null, Integer.valueOf(36), 2, (DefaultConstructorMarker)null), 
    BANK_700K(13, Long.valueOf(700000L), (Integer)null, 4, (DefaultConstructorMarker)null), 
    CHEST_45_SLOTS(14, (Long)null, Integer.valueOf(45), 2, (DefaultConstructorMarker)null), 
    EFFECTS_2(15, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    BANK_1000K(16, Long.valueOf(1000000L), (Integer)null, 4, (DefaultConstructorMarker)null), 
    CHEST_54_SLOTS(17, (Long)null, Integer.valueOf(54), 2, (DefaultConstructorMarker)null), 
    EXCHANGE_2(18, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    RECALL(19, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null), 
    ALL_FACTIONS_EFFECTS(20, (Long)null, (Integer)null, 6, (DefaultConstructorMarker)null);
    
    private static final /* synthetic */ ClanFeature[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private ClanFeature(final int fromLevel, final Long unlocksBank, final Integer unlocksChest) {
        this.fromLevel = fromLevel;
        this.unlocksBank = unlocksBank;
        this.unlocksChest = unlocksChest;
    }
    
    public final int getFromLevel() {
        return this.fromLevel;
    }
    
    @Nullable
    public final Long getUnlocksBank() {
        return this.unlocksBank;
    }
    
    @Nullable
    public final Integer getUnlocksChest() {
        return this.unlocksChest;
    }
    
    public final boolean isApplicable(final int forLevel) {
        return forLevel >= this.fromLevel;
    }
    
    @NotNull
    public static EnumEntries<ClanFeature> getEntries() {
        return (EnumEntries<ClanFeature>)ClanFeature.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ClanFeature.$VALUES);
    }
}
