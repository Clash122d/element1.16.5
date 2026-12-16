// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.classpath.ClassPathScanner;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.android.AndroidScanner;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.FeatureDetector;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.filesystem.FileSystemScanner;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Location;

public class Scanner
{
    private final ClassLoader classLoader;
    
    public Scanner(final ClassLoader classLoader) {
        this.classLoader = classLoader;
    }
    
    public Resource[] scanForResources(final Location location, final String prefix, final String suffix) throws Exception {
        if (location.isFileSystem()) {
            return new FileSystemScanner().scanForResources(location.getPath(), prefix, suffix);
        }
        if (new FeatureDetector(this.classLoader).isAndroidAvailable()) {
            return new AndroidScanner(this.classLoader).scanForResources(location.getPath(), prefix, suffix);
        }
        return new ClassPathScanner(this.classLoader).scanForResources(location.getPath(), prefix, suffix);
    }
    
    public Class<?>[] scanForClasses(final Location location, final Class<?> implementedInterface) throws Exception {
        if (new FeatureDetector(this.classLoader).isAndroidAvailable()) {
            return new AndroidScanner(this.classLoader).scanForClasses(location.getPath(), implementedInterface);
        }
        return new ClassPathScanner(this.classLoader).scanForClasses(location.getPath(), implementedInterface);
    }
}
