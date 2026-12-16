// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.instance;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0015\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/FactoryInstanceFactory;", "T", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "beanDefinition", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;", "(Lorg/koin/core/definition/BeanDefinition;)V", "drop", "", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "dropAll", "get", "context", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "isCreated", "", "koin-core" })
public final class FactoryInstanceFactory<T> extends InstanceFactory<T>
{
    public FactoryInstanceFactory(@NotNull final BeanDefinition<T> beanDefinition) {
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        super(beanDefinition);
    }
    
    @Override
    public boolean isCreated(@Nullable final InstanceContext context) {
        return false;
    }
    
    @Override
    public void drop(@Nullable final Scope scope) {
        final Function1<T, Unit> onClose = this.getBeanDefinition().getCallbacks().getOnClose();
        if (onClose != null) {
            onClose.invoke(null);
        }
    }
    
    @Override
    public void dropAll() {
    }
    
    @Override
    public T get(@NotNull final InstanceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.create(context);
    }
}
