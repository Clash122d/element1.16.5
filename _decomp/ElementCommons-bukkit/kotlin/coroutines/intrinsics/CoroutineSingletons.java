// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.coroutines.intrinsics;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.enums.EnumEntries;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007" }, d2 = { "Lkotlin/coroutines/intrinsics/CoroutineSingletons;", "", "<init>", "(Ljava/lang/String;I)V", "COROUTINE_SUSPENDED", "UNDECIDED", "RESUMED", "kotlin-stdlib" })
@SinceKotlin(version = "1.3")
@PublishedApi
public enum CoroutineSingletons
{
    COROUTINE_SUSPENDED, 
    UNDECIDED, 
    RESUMED;
    
    private static final /* synthetic */ CoroutineSingletons[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<CoroutineSingletons> getEntries() {
        return CoroutineSingletons.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])CoroutineSingletons.$VALUES);
    }
}
