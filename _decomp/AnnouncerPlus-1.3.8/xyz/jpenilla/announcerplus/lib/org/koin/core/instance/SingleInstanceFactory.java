// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.instance;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ\r\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0012\u0010\u0006\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;", "T", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "beanDefinition", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;", "(Lorg/koin/core/definition/BeanDefinition;)V", "value", "Ljava/lang/Object;", "create", "context", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "drop", "", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "dropAll", "get", "getValue", "()Ljava/lang/Object;", "isCreated", "", "koin-core" })
public final class SingleInstanceFactory<T> extends InstanceFactory<T>
{
    @Nullable
    private T value;
    
    public SingleInstanceFactory(@NotNull final BeanDefinition<T> beanDefinition) {
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        super(beanDefinition);
    }
    
    private final T getValue() {
        final T value = this.value;
        if (value == null) {
            throw new IllegalStateException("Single instance created couldn't return value".toString());
        }
        return value;
    }
    
    @Override
    public boolean isCreated(@Nullable final InstanceContext context) {
        return this.value != null;
    }
    
    @Override
    public void drop(@Nullable final Scope scope) {
        final Function1<T, Unit> onClose = this.getBeanDefinition().getCallbacks().getOnClose();
        if (onClose != null) {
            onClose.invoke(this.value);
        }
        this.value = null;
    }
    
    @Override
    public void dropAll() {
        InstanceFactory.drop$default((InstanceFactory<Object>)this, null, 1, null);
    }
    
    @Override
    public T create(@NotNull final InstanceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (this.value == null) ? super.create(context) : this.getValue();
    }
    
    @Override
    public T get(@NotNull final InstanceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        KoinPlatformTools.INSTANCE.synchronized((Object)this, (Function0<?>)new SingleInstanceFactory$get.SingleInstanceFactory$get$1(this, context));
        return this.getValue();
    }
}
