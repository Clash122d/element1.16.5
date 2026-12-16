// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.UShort;
import kotlin.UByte;
import kotlin.ULong;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0005\n\u0002\u0010\n\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fH\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;", "Lkotlinx/serialization/json/internal/Composer;", "writer", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "forceQuoting", "", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Z)V", "print", "", "v", "", "", "", "", "kotlinx-serialization-json" })
@SuppressAnimalSniffer
public final class ComposerForUnsignedNumbers extends Composer
{
    private final boolean forceQuoting;
    
    public ComposerForUnsignedNumbers(@NotNull final InternalJsonWriter writer, final boolean forceQuoting) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super(writer);
        this.forceQuoting = forceQuoting;
    }
    
    @Override
    public void print(final int v) {
        if (this.forceQuoting) {
            this.printQuoted(Integer.toUnsignedString(UInt.constructor-impl(v)));
        }
        else {
            this.print(Integer.toUnsignedString(UInt.constructor-impl(v)));
        }
    }
    
    @Override
    public void print(final long v) {
        if (this.forceQuoting) {
            this.printQuoted(Long.toUnsignedString(ULong.constructor-impl(v)));
        }
        else {
            this.print(Long.toUnsignedString(ULong.constructor-impl(v)));
        }
    }
    
    @Override
    public void print(final byte v) {
        if (this.forceQuoting) {
            this.printQuoted(UByte.toString-impl(UByte.constructor-impl(v)));
        }
        else {
            this.print(UByte.toString-impl(UByte.constructor-impl(v)));
        }
    }
    
    @Override
    public void print(final short v) {
        if (this.forceQuoting) {
            this.printQuoted(UShort.toString-impl(UShort.constructor-impl(v)));
        }
        else {
            this.print(UShort.toString-impl(UShort.constructor-impl(v)));
        }
    }
}
