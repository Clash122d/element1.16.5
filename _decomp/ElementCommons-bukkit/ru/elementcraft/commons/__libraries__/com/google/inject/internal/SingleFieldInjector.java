// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.lang.reflect.Field;

final class SingleFieldInjector implements SingleMemberInjector
{
    final Field field;
    final InjectionPoint injectionPoint;
    final Dependency<?> dependency;
    final BindingImpl<?> binding;
    
    public SingleFieldInjector(final InjectorImpl injector, final InjectionPoint injectionPoint, final Errors errors) throws ErrorsException {
        this.injectionPoint = injectionPoint;
        this.field = (Field)injectionPoint.getMember();
        this.dependency = injectionPoint.getDependencies().get(0);
        this.field.setAccessible(true);
        this.binding = injector.getBindingOrThrow(this.dependency.getKey(), errors, InjectorImpl.JitLimitation.NO_JIT);
    }
    
    @Override
    public InjectionPoint getInjectionPoint() {
        return this.injectionPoint;
    }
    
    @Override
    public void inject(final InternalContext context, final Object o) throws InternalProvisionException {
        try {
            final Object value = this.binding.getInternalFactory().get(context, this.dependency, false);
            this.field.set(o, value);
        }
        catch (final InternalProvisionException e) {
            throw e.addSource(this.dependency);
        }
        catch (final IllegalAccessException e2) {
            throw new AssertionError((Object)e2);
        }
    }
}
