// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;

public class BeansMessageLogger_$logger implements BeansMessageLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    protected final Logger log;
    private static final Locale LOCALE;
    
    public BeansMessageLogger_$logger(final Logger log) {
        this.log = log;
    }
    
    protected Locale getLoggingLocale() {
        return BeansMessageLogger_$logger.LOCALE;
    }
    
    @Override
    public final void beanManagerButCdiNotAvailable(final Object cdiBeanManagerReference) {
        this.log.logf(BeansMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.beanManagerButCdiNotAvailable$str(), cdiBeanManagerReference);
    }
    
    protected String beanManagerButCdiNotAvailable$str() {
        return "HHH10005001: An explicit CDI BeanManager reference [%s] was passed to Hibernate, but CDI is not available on the Hibernate ClassLoader.  This is likely going to lead to exceptions later on in bootstrap";
    }
    
    @Override
    public final void noBeanManagerButCdiAvailable() {
        this.log.logf(BeansMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.noBeanManagerButCdiAvailable$str(), new Object[0]);
    }
    
    protected String noBeanManagerButCdiAvailable$str() {
        return "HHH10005002: No explicit CDI BeanManager reference was passed to Hibernate, but CDI is available on the Hibernate ClassLoader.";
    }
    
    @Override
    public final void stoppingBeanContainer(final BeanContainer beanContainer) {
        this.log.logf(BeansMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.stoppingBeanContainer$str(), beanContainer);
    }
    
    protected String stoppingBeanContainer$str() {
        return "HHH10005004: Stopping BeanContainer: %s";
    }
    
    static {
        FQCN = BeansMessageLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
