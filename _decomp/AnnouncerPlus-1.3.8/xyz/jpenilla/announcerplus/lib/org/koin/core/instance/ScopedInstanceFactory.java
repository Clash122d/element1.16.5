// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.instance;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import org.jetbrains.annotations.NotNull;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0017\u001a\u00020\u00102\n\u0010\u0018\u001a\u00060\bj\u0002`\t2\u0006\u0010\u0019\u001a\u00020\u001aR2\u0010\u0006\u001a&\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00028\u00000\u0007j\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00028\u0000`\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/ScopedInstanceFactory;", "T", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "beanDefinition", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;", "(Lorg/koin/core/definition/BeanDefinition;)V", "values", "Ljava/util/HashMap;", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeID;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashMap;", "create", "context", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "drop", "", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "dropAll", "get", "isCreated", "", "refreshInstance", "scopeID", "instance", "", "koin-core" })
public final class ScopedInstanceFactory<T> extends InstanceFactory<T>
{
    @NotNull
    private HashMap<String, T> values;
    
    public ScopedInstanceFactory(@NotNull final BeanDefinition<T> beanDefinition) {
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        super(beanDefinition);
        this.values = new HashMap<String, T>();
    }
    
    @Override
    public boolean isCreated(@Nullable final InstanceContext context) {
        final Map map = this.values;
        if (context != null) {
            final Scope scope = context.getScope();
            if (scope != null) {
                final String id = scope.getId();
                return map.get(id) != null;
            }
        }
        final String id = null;
        return map.get(id) != null;
    }
    
    @Override
    public void drop(@Nullable final Scope scope) {
        if (scope != null) {
            final Scope it = scope;
            final int n = 0;
            final Function1<T, Unit> onClose = this.getBeanDefinition().getCallbacks().getOnClose();
            if (onClose != null) {
                onClose.invoke(this.values.get(it.getId()));
            }
            this.values.remove(it.getId());
        }
    }
    
    @Override
    public T create(@NotNull final InstanceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        T t;
        if (this.values.get(context.getScope().getId()) == null) {
            t = super.create(context);
        }
        else if ((t = this.values.get(context.getScope().getId())) == null) {
            throw new IllegalStateException(("Scoped instance not found for " + context.getScope().getId() + " in " + this.getBeanDefinition()).toString());
        }
        return t;
    }
    
    @Override
    public T get(@NotNull final InstanceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(context.getScope().getScopeQualifier(), this.getBeanDefinition().getScopeQualifier())) {
            throw new IllegalStateException(("Wrong Scope: trying to open instance for " + context.getScope().getId() + " in " + this.getBeanDefinition()).toString());
        }
        KoinPlatformTools.INSTANCE.synchronized((Object)this, (Function0<?>)new ScopedInstanceFactory$get.ScopedInstanceFactory$get$1(this, context));
        final T value = this.values.get(context.getScope().getId());
        if (value == null) {
            throw new IllegalStateException(("Scoped instance not found for " + context.getScope().getId() + " in " + this.getBeanDefinition()).toString());
        }
        return value;
    }
    
    @Override
    public void dropAll() {
        this.values.clear();
    }
    
    public final void refreshInstance(@NotNull final String scopeID, @NotNull final Object instance) {
        Intrinsics.checkNotNullParameter(scopeID, "scopeID");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.values.put(scopeID, instance);
    }
}
