// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Properties;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class OptimizerFactory
{
    private static final CoreMessageLogger LOG;
    private static final Class<?>[] CTOR_SIG;
    
    @Deprecated(since = "6.3")
    public static boolean isPooledOptimizer(final String optimizerName) {
        return StandardOptimizerDescriptor.fromExternalName(optimizerName).isPooled();
    }
    
    private static Optimizer buildOptimizer(final OptimizerDescriptor descriptor, final Class<?> returnClass, final int incrementSize) {
        Class<? extends Optimizer> optimizerClass;
        try {
            optimizerClass = descriptor.getOptimizerClass();
        }
        catch (final Throwable ignore) {
            OptimizerFactory.LOG.unableToLocateCustomOptimizerClass(descriptor.getExternalName());
            return buildFallbackOptimizer(returnClass, incrementSize);
        }
        try {
            final Constructor<? extends Optimizer> ctor = optimizerClass.getConstructor(OptimizerFactory.CTOR_SIG);
            return (Optimizer)ctor.newInstance(returnClass, incrementSize);
        }
        catch (final Throwable ignore) {
            OptimizerFactory.LOG.unableToInstantiateOptimizer(descriptor.getExternalName());
            return buildFallbackOptimizer(returnClass, incrementSize);
        }
    }
    
    private static Optimizer buildFallbackOptimizer(final Class<?> returnClass, final int incrementSize) {
        return new NoopOptimizer(returnClass, incrementSize);
    }
    
    public static Optimizer buildOptimizer(final OptimizerDescriptor type, final Class<?> returnClass, final int incrementSize, final long explicitInitialValue) {
        final Optimizer optimizer = buildOptimizer(type, returnClass, incrementSize);
        if (optimizer instanceof InitialValueAwareOptimizer) {
            ((InitialValueAwareOptimizer)optimizer).injectInitialValue(explicitInitialValue);
        }
        return optimizer;
    }
    
    public static String determineImplicitOptimizerName(final int incrementSize, final Properties configSettings) {
        if (incrementSize <= 1) {
            return StandardOptimizerDescriptor.NONE.getExternalName();
        }
        final String preferredPooledOptimizerStrategy = configSettings.getProperty("hibernate.id.optimizer.pooled.preferred");
        if (StringHelper.isNotEmpty(preferredPooledOptimizerStrategy)) {
            return preferredPooledOptimizerStrategy;
        }
        return StandardOptimizerDescriptor.POOLED.getExternalName();
    }
    
    private OptimizerFactory() {
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, OptimizerFactory.class.getName());
        CTOR_SIG = new Class[] { Class.class, Integer.TYPE };
    }
}
