// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.collections;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lkotlin/collections/State;", "", "<init>", "()V", "NOT_READY", "", "READY", "DONE", "FAILED", "kotlin-stdlib" })
final class State
{
    @NotNull
    public static final State INSTANCE;
    public static final int NOT_READY = 0;
    public static final int READY = 1;
    public static final int DONE = 2;
    public static final int FAILED = 3;
    
    private State() {
    }
    
    static {
        INSTANCE = new State();
    }
}
