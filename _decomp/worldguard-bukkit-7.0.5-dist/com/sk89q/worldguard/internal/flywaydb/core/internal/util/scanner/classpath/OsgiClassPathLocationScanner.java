// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.classpath;

import java.io.IOException;
import java.util.Enumeration;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import java.util.TreeSet;
import java.util.Set;
import java.net.URL;

public class OsgiClassPathLocationScanner implements ClassPathLocationScanner
{
    @Override
    public Set<String> findResourceNames(final String location, final URL locationUrl) throws IOException {
        final Set<String> resourceNames = new TreeSet<String>();
        final Bundle bundle = FrameworkUtil.getBundle((Class)this.getClass());
        final Enumeration<URL> entries = bundle.findEntries(locationUrl.getPath(), "*", true);
        if (entries != null) {
            while (entries.hasMoreElements()) {
                final URL entry = entries.nextElement();
                final String resourceName = this.getPathWithoutLeadingSlash(entry);
                resourceNames.add(resourceName);
            }
        }
        return resourceNames;
    }
    
    private String getPathWithoutLeadingSlash(final URL entry) {
        final String path = entry.getPath();
        return path.startsWith("/") ? path.substring(1) : path;
    }
}
