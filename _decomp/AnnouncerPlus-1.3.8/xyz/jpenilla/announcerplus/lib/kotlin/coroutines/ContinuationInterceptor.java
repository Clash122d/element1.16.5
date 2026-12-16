// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ(\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\bH&J\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/ContinuationInterceptor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;", "get", "E", "key", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "interceptContinuation", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "T", "continuation", "minusKey", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "releaseInterceptedContinuation", "", "Key", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SinceKotlin(version = "1.3")
public interface ContinuationInterceptor extends CoroutineContext.Element
{
    @NotNull
    public static final Key Key = ContinuationInterceptor.Key.$$INSTANCE;
    
    @NotNull
     <T> Continuation<T> interceptContinuation(@NotNull final Continuation<? super T> p0);
    
    void releaseInterceptedContinuation(@NotNull final Continuation<?> p0);
    
    @Nullable
     <E extends CoroutineContext.Element> E get(@NotNull final CoroutineContext.Key<E> p0);
    
    @NotNull
    CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> p0);
    
    @Metadata(mv = { 1, 9, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        public static void releaseInterceptedContinuation(@NotNull final ContinuationInterceptor $this, @NotNull final Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
        }
        
        @Nullable
        public static <E extends CoroutineContext.Element> E get(@NotNull final ContinuationInterceptor $this, @NotNull final CoroutineContext.Key<E> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (key instanceof AbstractCoroutineContextKey) {
                CoroutineContext.Element element;
                if (((AbstractCoroutineContextKey)key).isSubKey$kotlin_stdlib($this.getKey())) {
                    final CoroutineContext.Element tryCast$kotlin_stdlib = ((AbstractCoroutineContextKey)key).tryCast$kotlin_stdlib($this);
                    element = ((tryCast$kotlin_stdlib instanceof CoroutineContext.Element) ? tryCast$kotlin_stdlib : null);
                }
                else {
                    element = null;
                }
                return (E)element;
            }
            CoroutineContext.Element element2;
            if (ContinuationInterceptor.Key == key) {
                Intrinsics.checkNotNull($this, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                element2 = $this;
            }
            else {
                element2 = null;
            }
            return (E)element2;
        }
        
        @NotNull
        public static CoroutineContext minusKey(@NotNull final ContinuationInterceptor $this, @NotNull final CoroutineContext.Key<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (key instanceof AbstractCoroutineContextKey) {
                return (((AbstractCoroutineContextKey)key).isSubKey$kotlin_stdlib($this.getKey()) && ((AbstractCoroutineContextKey)key).tryCast$kotlin_stdlib($this) != null) ? EmptyCoroutineContext.INSTANCE : ((CoroutineContext)$this);
            }
            return (ContinuationInterceptor.Key == key) ? EmptyCoroutineContext.INSTANCE : ((CoroutineContext)$this);
        }
        
        public static <R> R fold(@NotNull final ContinuationInterceptor $this, final R initial, @NotNull final Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return Element.DefaultImpls.fold($this, initial, operation);
        }
        
        @NotNull
        public static CoroutineContext plus(@NotNull final ContinuationInterceptor $this, @NotNull final CoroutineContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Element.DefaultImpls.plus($this, context);
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/ContinuationInterceptor$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/ContinuationInterceptor;", "()V", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class Key implements CoroutineContext.Key<ContinuationInterceptor>
    {
        static final /* synthetic */ Key $$INSTANCE;
        
        private Key() {
        }
        
        static {
            $$INSTANCE = new Key();
        }
    }
}
