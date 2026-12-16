// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lkotlin/jvm/internal/BooleanCompanionObject;", "", "<init>", "()V", "kotlin-stdlib" })
@SinceKotlin(version = "1.3")
public final class BooleanCompanionObject
{
    @NotNull
    public static final BooleanCompanionObject INSTANCE;
    
    private BooleanCompanionObject() {
    }
    
    static {
        INSTANCE = new BooleanCompanionObject();
    }
}
