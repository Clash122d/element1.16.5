// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.enums.EnumEntries;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006	""" }, d2 = { "Lru/elementcraft/rtp/RTPType;", "", "<init>", "(Ljava/lang/String;I)V", "DEF", "PORTAL", "FAR", "NEAR", "WORLD", "element-rtp" })
public enum RTPType
{
    DEF, 
    PORTAL, 
    FAR, 
    NEAR, 
    WORLD;
    
    private static final /* synthetic */ RTPType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<RTPType> getEntries() {
        return (EnumEntries<RTPType>)RTPType.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])RTPType.$VALUES);
    }
}
