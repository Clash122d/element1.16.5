// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.collections;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/State;", "", "()V", "DONE", "", "FAILED", "NOT_READY", "READY", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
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
