// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.dependency;

import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shadow.injector.handlers.instantiation.SimpleResolution;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import net.skinsrestorer.shadow.injector.utils.ReflectionUtils;
import net.skinsrestorer.shadow.injector.factory.Factory;
import net.skinsrestorer.shadow.injector.handlers.instantiation.Resolution;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import net.skinsrestorer.shadow.injector.handlers.Handler;

public class FactoryDependencyHandler implements Handler
{
    @Override
    public Resolution<?> resolve(final ResolutionContext context) {
        final Class<?> clazz = context.getIdentifier().getTypeAsClass();
        if (!Factory.class.equals(clazz)) {
            return null;
        }
        final Class<?> genericType = ReflectionUtils.getGenericType(context.getIdentifier().getType());
        if (genericType == null) {
            throw new InjectorException("Factory fields must have concrete generic type. Cannot get generic type for field in '" + context.getIdentifier().getTypeAsClass() + "'");
        }
        return new SimpleResolution<Object>(new FactoryImpl((Class<P>)genericType, context.getInjector()));
    }
    
    private static final class FactoryImpl<P> implements Factory<P>
    {
        private final Injector injector;
        private final Class<P> parentClass;
        
        FactoryImpl(final Class<P> parentClass, final Injector injector) {
            this.parentClass = parentClass;
            this.injector = injector;
        }
        
        @Override
        public <C extends P> C newInstance(final Class<C> clazz) {
            if (this.parentClass.isAssignableFrom(clazz)) {
                return this.injector.newInstance(clazz);
            }
            throw new InjectorException(clazz + " not child of " + this.parentClass);
        }
    }
}
