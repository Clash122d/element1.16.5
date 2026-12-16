// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0002\u0011\u0012J(\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H¦\u0002¢\u0006\u0002\u0010\u0007J5\u0010\b\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u0002H\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\t0\fH&¢\u0006\u0002\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002J\u0014\u0010\u0010\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H&¨\u0006\u0013" }, d2 = { "Lkotlin/coroutines/CoroutineContext;", "", "get", "E", "Lkotlin/coroutines/CoroutineContext$Element;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "plus", "context", "minusKey", "Key", "Element", "kotlin-stdlib" })
@SinceKotlin(version = "1.3")
public interface CoroutineContext
{
    @Nullable
     <E extends Element> E get(@NotNull final Key<E> p0);
    
     <R> R fold(final R p0, @NotNull final Function2<? super R, ? super Element, ? extends R> p1);
    
    @NotNull
    CoroutineContext plus(@NotNull final CoroutineContext p0);
    
    @NotNull
    CoroutineContext minusKey(@NotNull final Key<?> p0);
    
    @Metadata(mv = { 2, 1, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @NotNull
        public static CoroutineContext plus(@NotNull final CoroutineContext $this, @NotNull final CoroutineContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (context == EmptyCoroutineContext.INSTANCE) ? $this : context.fold($this, DefaultImpls::plus$lambda$0);
        }
        
        private static CoroutineContext plus$lambda$0(final CoroutineContext acc, final Element element) {
            Intrinsics.checkNotNullParameter(acc, "acc");
            Intrinsics.checkNotNullParameter(element, "element");
            final CoroutineContext removed = acc.minusKey(element.getKey());
            CoroutineContext coroutineContext;
            if (removed == EmptyCoroutineContext.INSTANCE) {
                coroutineContext = element;
            }
            else {
                final ContinuationInterceptor interceptor = removed.get((Key<ContinuationInterceptor>)ContinuationInterceptor.Key);
                CombinedContext combinedContext;
                if (interceptor == null) {
                    combinedContext = new CombinedContext(removed, element);
                }
                else {
                    final CoroutineContext left = removed.minusKey(ContinuationInterceptor.Key);
                    combinedContext = ((left == EmptyCoroutineContext.INSTANCE) ? new CombinedContext(element, interceptor) : new CombinedContext(new CombinedContext(left, element), interceptor));
                }
                coroutineContext = combinedContext;
            }
            return coroutineContext;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\b\b\u0000\u0010\u0007*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0003H\u0096\u0002¢\u0006\u0002\u0010\bJ5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\n0\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016R\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010" }, d2 = { "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "get", "E", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "minusKey", "kotlin-stdlib" })
    public interface Element extends CoroutineContext
    {
        @NotNull
        Key<?> getKey();
        
        @Nullable
         <E extends Element> E get(@NotNull final Key<E> p0);
        
         <R> R fold(final R p0, @NotNull final Function2<? super R, ? super Element, ? extends R> p1);
        
        @NotNull
        CoroutineContext minusKey(@NotNull final Key<?> p0);
        
        @Metadata(mv = { 2, 1, 0 }, k = 3, xi = 48)
        public static final class DefaultImpls
        {
            @Nullable
            public static <E extends Element> E get(@NotNull final Element $this, @NotNull final Key<E> key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Element element;
                if (Intrinsics.areEqual($this.getKey(), key)) {
                    Intrinsics.checkNotNull($this, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                    element = $this;
                }
                else {
                    element = null;
                }
                return (E)element;
            }
            
            public static <R> R fold(@NotNull final Element $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                return (R)operation.invoke(initial, $this);
            }
            
            @NotNull
            public static CoroutineContext minusKey(@NotNull final Element $this, @NotNull final Key<?> key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Intrinsics.areEqual($this.getKey(), key) ? EmptyCoroutineContext.INSTANCE : ((CoroutineContext)$this);
            }
            
            @NotNull
            public static CoroutineContext plus(@NotNull final Element $this, @NotNull final CoroutineContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return CoroutineContext.DefaultImpls.plus($this, context);
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003¨\u0006\u0004" }, d2 = { "Lkotlin/coroutines/CoroutineContext$Key;", "E", "Lkotlin/coroutines/CoroutineContext$Element;", "", "kotlin-stdlib" })
    public interface Key<E extends Element>
    {
    }
}
