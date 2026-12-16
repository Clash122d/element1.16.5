// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "InjectionRequest", generator = "Immutables")
@Immutable
final class InjectionRequestImpl<C> implements InjectionRequest<C>
{
    private final CommandContext<C> commandContext;
    private final TypeToken<?> injectedType;
    private final transient Class<?> injectedClass;
    private final AnnotationAccessor annotationAccessor;
    
    private InjectionRequestImpl(final CommandContext<C> commandContext, final TypeToken<?> injectedType, final AnnotationAccessor annotationAccessor) {
        this.commandContext = Objects.requireNonNull(commandContext, "commandContext");
        this.injectedType = Objects.requireNonNull(injectedType, "injectedType");
        this.annotationAccessor = Objects.requireNonNull(annotationAccessor, "annotationAccessor");
        this.injectedClass = Objects.requireNonNull(super.injectedClass(), "injectedClass");
    }
    
    private InjectionRequestImpl(final InjectionRequestImpl<C> original, final CommandContext<C> commandContext, final TypeToken<?> injectedType, final AnnotationAccessor annotationAccessor) {
        this.commandContext = commandContext;
        this.injectedType = injectedType;
        this.annotationAccessor = annotationAccessor;
        this.injectedClass = Objects.requireNonNull(super.injectedClass(), "injectedClass");
    }
    
    @Override
    public CommandContext<C> commandContext() {
        return this.commandContext;
    }
    
    @Override
    public TypeToken<?> injectedType() {
        return this.injectedType;
    }
    
    @Override
    public Class<?> injectedClass() {
        return this.injectedClass;
    }
    
    @Override
    public AnnotationAccessor annotationAccessor() {
        return this.annotationAccessor;
    }
    
    public final InjectionRequestImpl<C> withCommandContext(final CommandContext<C> value) {
        if (this.commandContext == value) {
            return this;
        }
        final CommandContext<C> newValue = Objects.requireNonNull(value, "commandContext");
        return new InjectionRequestImpl<C>(this, newValue, this.injectedType, this.annotationAccessor);
    }
    
    public final InjectionRequestImpl<C> withInjectedType(final TypeToken<?> value) {
        if (this.injectedType == value) {
            return this;
        }
        final TypeToken<?> newValue = Objects.requireNonNull(value, "injectedType");
        return new InjectionRequestImpl<C>(this, this.commandContext, newValue, this.annotationAccessor);
    }
    
    public final InjectionRequestImpl<C> withAnnotationAccessor(final AnnotationAccessor value) {
        if (this.annotationAccessor == value) {
            return this;
        }
        final AnnotationAccessor newValue = Objects.requireNonNull(value, "annotationAccessor");
        return new InjectionRequestImpl<C>(this, this.commandContext, this.injectedType, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof InjectionRequestImpl && this.equalTo(0, (InjectionRequestImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final InjectionRequestImpl<?> another) {
        return this.commandContext.equals(another.commandContext) && this.injectedType.equals(another.injectedType) && this.injectedClass.equals(another.injectedClass) && this.annotationAccessor.equals(another.annotationAccessor);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.commandContext.hashCode();
        h += (h << 5) + this.injectedType.hashCode();
        h += (h << 5) + this.injectedClass.hashCode();
        h += (h << 5) + this.annotationAccessor.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "InjectionRequest{commandContext=" + this.commandContext + ", injectedType=" + this.injectedType + ", injectedClass=" + this.injectedClass + ", annotationAccessor=" + this.annotationAccessor + "}";
    }
    
    public static <C> InjectionRequestImpl<C> of(final CommandContext<C> commandContext, final TypeToken<?> injectedType, final AnnotationAccessor annotationAccessor) {
        return new InjectionRequestImpl<C>(commandContext, injectedType, annotationAccessor);
    }
    
    public static <C> InjectionRequestImpl<C> copyOf(final InjectionRequest<C> instance) {
        if (instance instanceof InjectionRequestImpl) {
            return (InjectionRequestImpl)instance;
        }
        return of(instance.commandContext(), instance.injectedType(), instance.annotationAccessor());
    }
}
