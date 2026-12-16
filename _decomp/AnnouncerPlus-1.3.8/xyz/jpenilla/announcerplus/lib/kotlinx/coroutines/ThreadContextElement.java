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

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadContextElement;", "S", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;", "restoreThreadContext", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "oldState", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "updateThreadContext", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface ThreadContextElement<S> extends Element
{
    S updateThreadContext(@NotNull final CoroutineContext p0);
    
    void restoreThreadContext(@NotNull final CoroutineContext p0, final S p1);
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        public static <S, R> R fold(@NotNull final ThreadContextElement<S> $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
            return Element.DefaultImpls.fold((Element)$this, initial, operation);
        }
        
        @Nullable
        public static <S, E extends Element> E get(@NotNull final ThreadContextElement<S> $this, @NotNull final Key<E> key) {
            return Element.DefaultImpls.get((Element)$this, key);
        }
        
        @NotNull
        public static <S> CoroutineContext minusKey(@NotNull final ThreadContextElement<S> $this, @NotNull final Key<?> key) {
            return Element.DefaultImpls.minusKey((Element)$this, key);
        }
        
        @NotNull
        public static <S> CoroutineContext plus(@NotNull final ThreadContextElement<S> $this, @NotNull final CoroutineContext context) {
            return Element.DefaultImpls.plus((Element)$this, context);
        }
    }
}
