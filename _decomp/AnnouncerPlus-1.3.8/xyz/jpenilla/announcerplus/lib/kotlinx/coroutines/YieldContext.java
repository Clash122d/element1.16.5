// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.AbstractCoroutineContextElement;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/YieldContext;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/AbstractCoroutineContextElement;", "()V", "dispatcherWasUnconfined", "", "Key", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class YieldContext extends AbstractCoroutineContextElement
{
    @JvmField
    public boolean dispatcherWasUnconfined;
    public static final Key Key;
    
    public YieldContext() {
        super((CoroutineContext.Key<?>)YieldContext.Key);
    }
    
    static {
        Key = new Key(null);
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/YieldContext$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/YieldContext;", "()V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Key implements CoroutineContext.Key<YieldContext>
    {
        private Key() {
        }
    }
}
