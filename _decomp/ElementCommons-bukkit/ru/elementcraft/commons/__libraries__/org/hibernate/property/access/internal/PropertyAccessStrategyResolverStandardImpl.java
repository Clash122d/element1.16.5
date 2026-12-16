// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.BuiltInPropertyAccessStrategies;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategyResolver;

public class PropertyAccessStrategyResolverStandardImpl implements PropertyAccessStrategyResolver
{
    private final ServiceRegistry serviceRegistry;
    private StrategySelector strategySelectorService;
    
    public PropertyAccessStrategyResolverStandardImpl(final ServiceRegistry serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public PropertyAccessStrategy resolvePropertyAccessStrategy(final Class<?> containerClass, final String explicitAccessStrategyName, final RepresentationMode representationMode) {
        if ((BuiltInPropertyAccessStrategies.BASIC.getExternalName().equals(explicitAccessStrategyName) || BuiltInPropertyAccessStrategies.FIELD.getExternalName().equals(explicitAccessStrategyName) || BuiltInPropertyAccessStrategies.MIXED.getExternalName().equals(explicitAccessStrategyName)) && ManagedTypeHelper.isManagedType(containerClass)) {
            if (AccessType.FIELD.getType().equals(explicitAccessStrategyName)) {
                return PropertyAccessStrategyEnhancedImpl.FIELD;
            }
            if (AccessType.PROPERTY.getType().equals(explicitAccessStrategyName)) {
                return PropertyAccessStrategyEnhancedImpl.PROPERTY;
            }
            return PropertyAccessStrategyEnhancedImpl.STANDARD;
        }
        else {
            if (StringHelper.isNotEmpty(explicitAccessStrategyName)) {
                return this.resolveExplicitlyNamedPropertyAccessStrategy(explicitAccessStrategyName);
            }
            if (representationMode == RepresentationMode.MAP) {
                return BuiltInPropertyAccessStrategies.MAP.getStrategy();
            }
            return BuiltInPropertyAccessStrategies.BASIC.getStrategy();
        }
    }
    
    protected PropertyAccessStrategy resolveExplicitlyNamedPropertyAccessStrategy(final String explicitAccessStrategyName) {
        final BuiltInPropertyAccessStrategies builtInStrategyEnum = BuiltInPropertyAccessStrategies.interpret(explicitAccessStrategyName);
        if (builtInStrategyEnum != null) {
            return builtInStrategyEnum.getStrategy();
        }
        return this.strategySelectorService().resolveStrategy(PropertyAccessStrategy.class, explicitAccessStrategyName);
    }
    
    protected StrategySelector strategySelectorService() {
        if (this.strategySelectorService == null) {
            if (this.serviceRegistry == null) {
                throw new HibernateException("ServiceRegistry not yet injected; PropertyAccessStrategyResolver not ready for use.");
            }
            this.strategySelectorService = this.serviceRegistry.requireService(StrategySelector.class);
        }
        return this.strategySelectorService;
    }
}
