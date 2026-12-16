// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Enumeration;
import java.util.Properties;
import java.util.Iterator;
import java.util.List;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.PersistenceUnitDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;

public final class LogHelper
{
    private static final EntityManagerMessageLogger log;
    
    private LogHelper() {
    }
    
    public static void logPersistenceUnitInformation(final PersistenceUnitDescriptor descriptor) {
        if (!LogHelper.log.isDebugEnabled()) {
            LogHelper.log.processingPersistenceUnitInfoName(descriptor.getName());
            return;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("PersistenceUnitInfo [\n\t").append("name: ").append(descriptor.getName()).append("\n\t").append("persistence provider classname: ").append(descriptor.getProviderClassName()).append("\n\t").append("classloader: ").append(descriptor.getClassLoader()).append("\n\t").append("excludeUnlistedClasses: ").append(descriptor.isExcludeUnlistedClasses()).append("\n\t").append("JTA datasource: ").append(descriptor.getJtaDataSource()).append("\n\t").append("Non JTA datasource: ").append(descriptor.getNonJtaDataSource()).append("\n\t").append("Transaction type: ").append(descriptor.getTransactionType()).append("\n\t").append("PU root URL: ").append(descriptor.getPersistenceUnitRootUrl()).append("\n\t").append("Shared Cache Mode: ").append(descriptor.getSharedCacheMode()).append("\n\t").append("Validation Mode: ").append(descriptor.getValidationMode()).append("\n\t");
        sb.append("Jar files URLs [");
        final List<URL> jarFileUrls = descriptor.getJarFileUrls();
        if (jarFileUrls != null) {
            for (final URL url : jarFileUrls) {
                sb.append("\n\t\t").append(url);
            }
        }
        sb.append("]\n\t");
        sb.append("Managed classes names [");
        final List<String> classNames = descriptor.getManagedClassNames();
        if (classNames != null) {
            for (final String className : classNames) {
                sb.append("\n\t\t").append(className);
            }
        }
        sb.append("]\n\t");
        sb.append("Mapping files names [");
        final List<String> mappingFiles = descriptor.getMappingFileNames();
        if (mappingFiles != null) {
            for (final String file : mappingFiles) {
                sb.append("\n\t\t").append(file);
            }
        }
        sb.append("]\n\t");
        sb.append("Properties [");
        final Properties properties = descriptor.getProperties();
        if (properties != null) {
            final Enumeration names = properties.propertyNames();
            while (names.hasMoreElements()) {
                final String name = names.nextElement();
                sb.append("\n\t\t").append(name).append(": ").append(properties.getProperty(name));
            }
        }
        sb.append("]");
        LogHelper.log.debug(sb.toString());
    }
    
    static {
        log = Logger.getMessageLogger(EntityManagerMessageLogger.class, LogHelper.class.getName());
    }
}
