// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.text;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.enums.EnumEntries;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012" }, d2 = { "Lkotlin/text/RegexOption;", "Lkotlin/text/FlagEnum;", "", "value", "", "mask", "<init>", "(Ljava/lang/String;III)V", "getValue", "()I", "getMask", "IGNORE_CASE", "MULTILINE", "LITERAL", "UNIX_LINES", "COMMENTS", "DOT_MATCHES_ALL", "CANON_EQ", "kotlin-stdlib" })
public enum RegexOption implements FlagEnum
{
    private final int value;
    private final int mask;
    
    IGNORE_CASE(2, 0, 2, (DefaultConstructorMarker)null), 
    MULTILINE(8, 0, 2, (DefaultConstructorMarker)null), 
    LITERAL(16, 0, 2, (DefaultConstructorMarker)null), 
    UNIX_LINES(1, 0, 2, (DefaultConstructorMarker)null), 
    COMMENTS(4, 0, 2, (DefaultConstructorMarker)null), 
    DOT_MATCHES_ALL(32, 0, 2, (DefaultConstructorMarker)null), 
    CANON_EQ(128, 0, 2, (DefaultConstructorMarker)null);
    
    private static final /* synthetic */ RegexOption[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private RegexOption(final int value, final int mask) {
        this.value = value;
        this.mask = mask;
    }
    
    @Override
    public int getValue() {
        return this.value;
    }
    
    @Override
    public int getMask() {
        return this.mask;
    }
    
    @NotNull
    public static EnumEntries<RegexOption> getEntries() {
        return RegexOption.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])RegexOption.$VALUES);
    }
}
