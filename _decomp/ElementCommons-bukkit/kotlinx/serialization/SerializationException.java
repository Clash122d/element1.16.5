// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0002j\u0002`\u0001B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u001d\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\nB\u0013\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\u000b¨\u0006\f" }, d2 = { "Lkotlinx/serialization/SerializationException;", "Lkotlin/IllegalArgumentException;", "Ljava/lang/IllegalArgumentException;", "<init>", "()V", "message", "", "(Ljava/lang/String;)V", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/Throwable;)V", "kotlinx-serialization-core" })
public class SerializationException extends IllegalArgumentException
{
    public SerializationException() {
    }
    
    public SerializationException(@Nullable final String message) {
        super(message);
    }
    
    public SerializationException(@Nullable final String message, @Nullable final Throwable cause) {
        super(message, cause);
    }
    
    public SerializationException(@Nullable final Throwable cause) {
        super(cause);
    }
}
