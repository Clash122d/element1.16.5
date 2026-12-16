// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0005R\u0012\u0010\u0003\u001a\u00020\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/MainCoroutineDispatcher;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "()V", "immediate", "getImmediate", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "toString", "", "toStringInternalImpl", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher
{
    @NotNull
    public abstract MainCoroutineDispatcher getImmediate();
    
    @NotNull
    @Override
    public String toString() {
        String s;
        if ((s = this.toStringInternalImpl()) == null) {
            s = DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this);
        }
        return s;
    }
    
    @InternalCoroutinesApi
    @Nullable
    protected final String toStringInternalImpl() {
        final MainCoroutineDispatcher main = Dispatchers.getMain();
        if (this == main) {
            return "Dispatchers.Main";
        }
        MainCoroutineDispatcher immediate2;
        try {
            immediate2 = main.getImmediate();
        }
        catch (final UnsupportedOperationException e) {
            immediate2 = null;
        }
        final MainCoroutineDispatcher immediate = immediate2;
        if (this == immediate) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
