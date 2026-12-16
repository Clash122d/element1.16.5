// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.uuid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.io.ObjectInput;
import kotlin.jvm.internal.Intrinsics;
import java.io.ObjectOutput;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.io.Externalizable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0018" }, d2 = { "Lkotlin/uuid/UuidSerialized;", "Ljava/io/Externalizable;", "mostSignificantBits", "", "leastSignificantBits", "<init>", "(JJ)V", "()V", "getMostSignificantBits", "()J", "setMostSignificantBits", "(J)V", "getLeastSignificantBits", "setLeastSignificantBits", "writeExternal", "", "output", "Ljava/io/ObjectOutput;", "readExternal", "input", "Ljava/io/ObjectInput;", "readResolve", "", "Companion", "kotlin-stdlib" })
@ExperimentalUuidApi
final class UuidSerialized implements Externalizable
{
    @NotNull
    public static final Companion Companion;
    private long mostSignificantBits;
    private long leastSignificantBits;
    private static final long serialVersionUID = 0L;
    
    public UuidSerialized(final long mostSignificantBits, final long leastSignificantBits) {
        this.mostSignificantBits = mostSignificantBits;
        this.leastSignificantBits = leastSignificantBits;
    }
    
    public final long getMostSignificantBits() {
        return this.mostSignificantBits;
    }
    
    public final void setMostSignificantBits(final long <set-?>) {
        this.mostSignificantBits = <set-?>;
    }
    
    public final long getLeastSignificantBits() {
        return this.leastSignificantBits;
    }
    
    public final void setLeastSignificantBits(final long <set-?>) {
        this.leastSignificantBits = <set-?>;
    }
    
    public UuidSerialized() {
        this(0L, 0L);
    }
    
    @Override
    public void writeExternal(@NotNull final ObjectOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        output.writeLong(this.mostSignificantBits);
        output.writeLong(this.leastSignificantBits);
    }
    
    @Override
    public void readExternal(@NotNull final ObjectInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.mostSignificantBits = input.readLong();
        this.leastSignificantBits = input.readLong();
    }
    
    private final Object readResolve() {
        return Uuid.Companion.fromLongs(this.mostSignificantBits, this.leastSignificantBits);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lkotlin/uuid/UuidSerialized$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
