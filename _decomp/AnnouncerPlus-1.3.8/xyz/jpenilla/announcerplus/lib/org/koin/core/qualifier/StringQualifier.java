// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "value", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/QualifierValue;", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "koin-core" })
public final class StringQualifier implements Qualifier
{
    @NotNull
    private final String value;
    
    public StringQualifier(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
    
    @NotNull
    @Override
    public String getValue() {
        return this.value;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getValue();
    }
    
    @NotNull
    public final String component1() {
        return this.value;
    }
    
    @NotNull
    public final StringQualifier copy(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new StringQualifier(value);
    }
    
    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof StringQualifier && Intrinsics.areEqual(this.value, ((StringQualifier)other).value));
    }
}
