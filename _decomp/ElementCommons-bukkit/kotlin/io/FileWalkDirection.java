// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.enums.EnumEntries;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006" }, d2 = { "Lkotlin/io/FileWalkDirection;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_DOWN", "BOTTOM_UP", "kotlin-stdlib" })
public enum FileWalkDirection
{
    TOP_DOWN, 
    BOTTOM_UP;
    
    private static final /* synthetic */ FileWalkDirection[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<FileWalkDirection> getEntries() {
        return FileWalkDirection.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])FileWalkDirection.$VALUES);
    }
}
