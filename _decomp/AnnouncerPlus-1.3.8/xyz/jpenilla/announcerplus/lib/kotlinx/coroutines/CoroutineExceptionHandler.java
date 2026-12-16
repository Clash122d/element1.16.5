// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext.Element;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineExceptionHandler;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;", "handleException", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "exception", "", "Key", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface CoroutineExceptionHandler extends Element
{
    public static final Key Key = CoroutineExceptionHandler.Key.$$INSTANCE;
    
    void handleException(@NotNull final CoroutineContext p0, @NotNull final Throwable p1);
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineExceptionHandler$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineExceptionHandler;", "()V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Key implements CoroutineContext.Key<CoroutineExceptionHandler>
    {
        static final /* synthetic */ Key $$INSTANCE;
        
        private Key() {
        }
        
        static {
            $$INSTANCE = new Key();
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        public static <R> R fold(@NotNull final CoroutineExceptionHandler $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
            return Element.DefaultImpls.fold((Element)$this, initial, operation);
        }
        
        @Nullable
        public static <E extends Element> E get(@NotNull final CoroutineExceptionHandler $this, @NotNull final CoroutineContext.Key<E> key) {
            return Element.DefaultImpls.get((Element)$this, key);
        }
        
        @NotNull
        public static CoroutineContext minusKey(@NotNull final CoroutineExceptionHandler $this, @NotNull final CoroutineContext.Key<?> key) {
            return Element.DefaultImpls.minusKey((Element)$this, key);
        }
        
        @NotNull
        public static CoroutineContext plus(@NotNull final CoroutineExceptionHandler $this, @NotNull final CoroutineContext context) {
            return Element.DefaultImpls.plus((Element)$this, context);
        }
    }
}
