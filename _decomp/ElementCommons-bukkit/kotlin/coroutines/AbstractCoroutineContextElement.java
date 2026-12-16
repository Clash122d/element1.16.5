// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/CoroutineContext$Element;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "<init>", "(Lkotlin/coroutines/CoroutineContext$Key;)V", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "kotlin-stdlib" })
@SinceKotlin(version = "1.3")
public abstract class AbstractCoroutineContextElement implements CoroutineContext.Element
{
    @NotNull
    private final CoroutineContext.Key<?> key;
    
    public AbstractCoroutineContextElement(@NotNull final CoroutineContext.Key<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }
    
    @NotNull
    @Override
    public CoroutineContext.Key<?> getKey() {
        return this.key;
    }
    
    @Nullable
    @Override
    public <E extends CoroutineContext.Element> E get(@NotNull final CoroutineContext.Key<E> key) {
        return DefaultImpls.get(this, key);
    }
    
    @Override
    public <R> R fold(final R initial, @NotNull final Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        return DefaultImpls.fold(this, initial, operation);
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> key) {
        return DefaultImpls.minusKey(this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext plus(@NotNull final CoroutineContext context) {
        return DefaultImpls.plus(this, context);
    }
}
