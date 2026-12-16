// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformResolver;

public class StandardJtaPlatformResolver implements JtaPlatformResolver
{
    public static final StandardJtaPlatformResolver INSTANCE;
    private static final Logger log;
    
    @Override
    public JtaPlatform resolveJtaPlatform(final Map configurationValues, final ServiceRegistryImplementor registry) {
        final ClassLoaderService classLoaderService = registry.requireService(ClassLoaderService.class);
        for (final JtaPlatformProvider provider : classLoaderService.loadJavaServices(JtaPlatformProvider.class)) {
            final JtaPlatform providedPlatform = provider.getProvidedJtaPlatform();
            StandardJtaPlatformResolver.log.tracef("Located JtaPlatformProvider [%s] provided JtaPlaform : %s", provider, providedPlatform);
            if (providedPlatform != null) {
                return providedPlatform;
            }
        }
        try {
            classLoaderService.classForName("org.wildfly.transaction.client.ContextTransactionManager");
            classLoaderService.classForName("org.wildfly.transaction.client.LocalUserTransaction");
            return new WildFlyStandAloneJtaPlatform();
        }
        catch (final ClassLoadingException ex) {
            try {
                classLoaderService.classForName("com.arjuna.ats.jta.TransactionManager");
                classLoaderService.classForName("com.arjuna.ats.jta.UserTransaction");
                return new JBossStandAloneJtaPlatform();
            }
            catch (final ClassLoadingException ex2) {
                try {
                    classLoaderService.classForName("com.atomikos.icatch.jta.UserTransactionManager");
                    return new AtomikosJtaPlatform();
                }
                catch (final ClassLoadingException ex3) {
                    try {
                        classLoaderService.classForName("bitronix.tm.TransactionManagerServices");
                        return new BitronixJtaPlatform();
                    }
                    catch (final ClassLoadingException ex4) {
                        try {
                            classLoaderService.classForName("org.objectweb.jonas_tm.Current");
                            return new JOnASJtaPlatform();
                        }
                        catch (final ClassLoadingException ex5) {
                            try {
                                classLoaderService.classForName("org.objectweb.jotm.Current");
                                return new JOTMJtaPlatform();
                            }
                            catch (final ClassLoadingException ex6) {
                                try {
                                    classLoaderService.classForName("com.ibm.tx.jta.TransactionManagerFactory");
                                    return new WebSphereLibertyJtaPlatform();
                                }
                                catch (final ClassLoadingException ex7) {
                                    final WebSphereJtaPlatform.WebSphereEnvironment[] values = WebSphereJtaPlatform.WebSphereEnvironment.values();
                                    final int length = values.length;
                                    int i = 0;
                                    while (i < length) {
                                        final WebSphereJtaPlatform.WebSphereEnvironment webSphereEnvironment = values[i];
                                        try {
                                            final Class accessClass = classLoaderService.classForName(webSphereEnvironment.getTmAccessClassName());
                                            return new WebSphereJtaPlatform(accessClass, webSphereEnvironment);
                                        }
                                        catch (final ClassLoadingException ex8) {
                                            ++i;
                                            continue;
                                        }
                                        break;
                                    }
                                    StandardJtaPlatformResolver.log.debugf("Could not resolve JtaPlatform, using default [%s]", NoJtaPlatform.class.getName());
                                    return NoJtaPlatform.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    static {
        INSTANCE = new StandardJtaPlatformResolver();
        log = Logger.getLogger(StandardJtaPlatformResolver.class);
    }
}
