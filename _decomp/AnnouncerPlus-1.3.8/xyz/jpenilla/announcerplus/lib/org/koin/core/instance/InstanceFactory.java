// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.instance;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.InstanceCreationException;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0019B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\b\u0010\u0011\u001a\u00020\u000eH&J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0015\u0010\u0015\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000bH&¢\u0006\u0002\u0010\fJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0014\u0010\u0018\u001a\u00020\u00132\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "T", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/Lockable;", "beanDefinition", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;", "(Lorg/koin/core/definition/BeanDefinition;)V", "getBeanDefinition", "()Lorg/koin/core/definition/BeanDefinition;", "create", "context", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "drop", "", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "dropAll", "equals", "", "other", "get", "hashCode", "", "isCreated", "Companion", "koin-core" })
public abstract class InstanceFactory<T>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final BeanDefinition<T> beanDefinition;
    @NotNull
    public static final String ERROR_SEPARATOR = "\n\t";
    
    public InstanceFactory(@NotNull final BeanDefinition<T> beanDefinition) {
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        this.beanDefinition = beanDefinition;
    }
    
    @NotNull
    public final BeanDefinition<T> getBeanDefinition() {
        return this.beanDefinition;
    }
    
    public abstract T get(@NotNull final InstanceContext p0);
    
    public T create(@NotNull final InstanceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getLogger().debug("| (+) '" + this.beanDefinition + '\'');
        try {
            ParametersHolder parametersHolder;
            if ((parametersHolder = context.getParameters()) == null) {
                parametersHolder = ParametersHolderKt.emptyParametersHolder();
            }
            final ParametersHolder parameters = parametersHolder;
            return this.beanDefinition.getDefinition().invoke(context.getScope(), parameters);
        }
        catch (final Exception e) {
            final String stack = KoinPlatformTools.INSTANCE.getStackTrace(e);
            context.getLogger().error("* Instance creation error : could not create instance for '" + this.beanDefinition + "': " + stack);
            throw new InstanceCreationException("Could not create instance for '" + this.beanDefinition + '\'', e);
        }
    }
    
    public abstract boolean isCreated(@Nullable final InstanceContext p0);
    
    public abstract void drop(@Nullable final Scope p0);
    
    public abstract void dropAll();
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final InstanceFactory instanceFactory = (other instanceof InstanceFactory) ? ((InstanceFactory)other) : null;
        final BeanDefinition other2 = (instanceFactory != null) ? instanceFactory.beanDefinition : null;
        return Intrinsics.areEqual(this.beanDefinition, other2);
    }
    
    @Override
    public int hashCode() {
        return this.beanDefinition.hashCode();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory$Companion;", "", "()V", "ERROR_SEPARATOR", "", "koin-core" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
