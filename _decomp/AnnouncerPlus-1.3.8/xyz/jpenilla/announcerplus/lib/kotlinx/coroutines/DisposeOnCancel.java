// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposeOnCancel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancelHandler;", "handle", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "(Lkotlinx/coroutines/DisposableHandle;)V", "invoke", "", "cause", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class DisposeOnCancel extends CancelHandler
{
    private final DisposableHandle handle;
    
    @Override
    public void invoke(@Nullable final Throwable cause) {
        this.handle.dispose();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DisposeOnCancel[" + this.handle + ']';
    }
    
    public DisposeOnCancel(@NotNull final DisposableHandle handle) {
        this.handle = handle;
    }
}
