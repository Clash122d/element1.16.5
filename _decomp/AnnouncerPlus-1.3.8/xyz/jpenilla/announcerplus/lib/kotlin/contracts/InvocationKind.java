// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.contracts;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.ContractsDsl;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/contracts/InvocationKind;", "", "(Ljava/lang/String;I)V", "AT_MOST_ONCE", "AT_LEAST_ONCE", "EXACTLY_ONCE", "UNKNOWN", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@ContractsDsl
@ExperimentalContracts
@SinceKotlin(version = "1.3")
public enum InvocationKind
{
    @ContractsDsl
    AT_MOST_ONCE, 
    @ContractsDsl
    AT_LEAST_ONCE, 
    @ContractsDsl
    EXACTLY_ONCE, 
    @ContractsDsl
    UNKNOWN;
    
    private static final /* synthetic */ InvocationKind[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<InvocationKind> getEntries() {
        return InvocationKind.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])InvocationKind.$VALUES);
    }
}
