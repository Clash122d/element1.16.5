// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.android;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import java.util.Enumeration;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.ClassUtils;
import java.lang.reflect.Modifier;
import dalvik.system.DexFile;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Resource;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.api.android.ContextHolder;
import dalvik.system.PathClassLoader;
import android.content.Context;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class AndroidScanner
{
    private static final Log LOG;
    private final Context context;
    private final PathClassLoader classLoader;
    
    public AndroidScanner(final ClassLoader classLoader) {
        this.classLoader = (PathClassLoader)classLoader;
        this.context = ContextHolder.getContext();
        if (this.context == null) {
            throw new FlywayException("Unable to scan for Migrations! Context not set. Within an activity you can fix this with org.flywaydb.core.api.android.ContextHolder.setContext(this);");
        }
    }
    
    public Resource[] scanForResources(final String path, final String prefix, final String suffix) throws Exception {
        final List<Resource> resources = new ArrayList<Resource>();
        for (final String asset : this.context.getAssets().list(path)) {
            if (asset.startsWith(prefix) && asset.endsWith(suffix) && asset.length() > (prefix + suffix).length()) {
                resources.add(new AndroidResource(this.context.getAssets(), path, asset));
            }
            else {
                AndroidScanner.LOG.debug("Filtering out asset: " + asset);
            }
        }
        return resources.toArray(new Resource[resources.size()]);
    }
    
    public Class<?>[] scanForClasses(final String path, final Class<?> implementedInterface) throws Exception {
        final String pkg = path.replace("/", ".");
        final List<Class> classes = new ArrayList<Class>();
        final DexFile dex = new DexFile(this.context.getApplicationInfo().sourceDir);
        final Enumeration<String> entries = dex.entries();
        while (entries.hasMoreElements()) {
            final String className = entries.nextElement();
            if (className.startsWith(pkg)) {
                final Class<?> clazz = this.classLoader.loadClass(className);
                if (Modifier.isAbstract(clazz.getModifiers())) {
                    AndroidScanner.LOG.debug("Skipping abstract class: " + className);
                }
                else {
                    if (!implementedInterface.isAssignableFrom(clazz)) {
                        continue;
                    }
                    try {
                        ClassUtils.instantiate(className, (ClassLoader)this.classLoader);
                    }
                    catch (final Exception e) {
                        throw new FlywayException("Unable to instantiate class: " + className);
                    }
                    classes.add(clazz);
                    AndroidScanner.LOG.debug("Found class: " + className);
                }
            }
        }
        return classes.toArray(new Class[classes.size()]);
    }
    
    static {
        LOG = LogFactory.getLog(AndroidScanner.class);
    }
}
