// 
// Decompiled by Procyon v0.6.0
// 

package kotlin;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006" }, d2 = { "Lkotlin/KotlinVersionCurrentValue;", "", "<init>", "()V", "get", "Lkotlin/KotlinVersion;", "kotlin-stdlib" })
final class KotlinVersionCurrentValue
{
    @NotNull
    public static final KotlinVersionCurrentValue INSTANCE;
    
    private KotlinVersionCurrentValue() {
    }
    
    @JvmStatic
    @NotNull
    public static final KotlinVersion get() {
        return new KotlinVersion(2, 1, 10);
    }
    
    static {
        INSTANCE = new KotlinVersionCurrentValue();
    }
}
