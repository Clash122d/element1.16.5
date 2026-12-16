// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/IncompleteStateBox;", "", "state", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;", "(Lkotlinx/coroutines/Incomplete;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class IncompleteStateBox
{
    @JvmField
    @NotNull
    public final Incomplete state;
    
    public IncompleteStateBox(@NotNull final Incomplete state) {
        this.state = state;
    }
}
