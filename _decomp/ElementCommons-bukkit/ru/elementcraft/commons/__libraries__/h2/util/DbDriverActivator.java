// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.Driver;
import ru.elementcraft.commons.__libraries__.org.osgi.framework.BundleContext;
import ru.elementcraft.commons.__libraries__.org.osgi.framework.BundleActivator;

public class DbDriverActivator implements BundleActivator
{
    private static final String DATASOURCE_FACTORY_CLASS = "ru.elementcraft.commons.__libraries__.org.osgi.service.jdbc.DataSourceFactory";
    
    public void start(final BundleContext bundleContext) {
        final Driver load = Driver.load();
        try {
            JdbcUtils.loadUserClass("ru.elementcraft.commons.__libraries__.org.osgi.service.jdbc.DataSourceFactory");
        }
        catch (final Exception ex) {
            return;
        }
        OsgiDataSourceFactory.registerService(bundleContext, load);
    }
    
    public void stop(final BundleContext bundleContext) {
        Driver.unload();
    }
}
