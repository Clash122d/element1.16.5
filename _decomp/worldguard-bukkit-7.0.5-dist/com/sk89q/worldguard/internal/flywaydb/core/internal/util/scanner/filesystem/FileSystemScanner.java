// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.filesystem;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import java.util.Collection;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.io.File;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Resource;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class FileSystemScanner
{
    private static final Log LOG;
    
    public Resource[] scanForResources(final String path, final String prefix, final String suffix) throws IOException {
        FileSystemScanner.LOG.debug("Scanning for filesystem resources at '" + path + "' (Prefix: '" + prefix + "', Suffix: '" + suffix + "')");
        if (!new File(path).isDirectory()) {
            throw new FlywayException("Invalid filesystem path: " + path);
        }
        final Set<Resource> resources = new TreeSet<Resource>();
        final Set<String> resourceNames = this.findResourceNames(path, prefix, suffix);
        for (final String resourceName : resourceNames) {
            resources.add(new FileSystemResource(resourceName));
            FileSystemScanner.LOG.debug("Found filesystem resource: " + resourceName);
        }
        return resources.toArray(new Resource[resources.size()]);
    }
    
    private Set<String> findResourceNames(final String path, final String prefix, final String suffix) throws IOException {
        final Set<String> resourceNames = this.findResourceNamesFromFileSystem(path, new File(path));
        return this.filterResourceNames(resourceNames, prefix, suffix);
    }
    
    private Set<String> findResourceNamesFromFileSystem(final String scanRootLocation, final File folder) throws IOException {
        FileSystemScanner.LOG.debug("Scanning for resources in path: " + folder.getPath() + " (" + scanRootLocation + ")");
        final Set<String> resourceNames = new TreeSet<String>();
        final File[] arr$;
        final File[] files = arr$ = folder.listFiles();
        for (final File file : arr$) {
            if (file.canRead()) {
                if (file.isDirectory()) {
                    resourceNames.addAll(this.findResourceNamesFromFileSystem(scanRootLocation, file));
                }
                else {
                    resourceNames.add(file.getPath());
                }
            }
        }
        return resourceNames;
    }
    
    private Set<String> filterResourceNames(final Set<String> resourceNames, final String prefix, final String suffix) {
        final Set<String> filteredResourceNames = new TreeSet<String>();
        for (final String resourceName : resourceNames) {
            final String fileName = resourceName.substring(resourceName.lastIndexOf(File.separator) + 1);
            if (fileName.startsWith(prefix) && fileName.endsWith(suffix) && fileName.length() > (prefix + suffix).length()) {
                filteredResourceNames.add(resourceName);
            }
            else {
                FileSystemScanner.LOG.debug("Filtering out resource: " + resourceName + " (filename: " + fileName + ")");
            }
        }
        return filteredResourceNames;
    }
    
    static {
        LOG = LogFactory.getLog(FileSystemScanner.class);
    }
}
