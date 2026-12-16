// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.classpath;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.classpath.jboss.JBossVFSv3ClassPathLocationScanner;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.classpath.jboss.JBossVFSv2UrlResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.FeatureDetector;
import java.util.Enumeration;
import java.net.URLDecoder;
import java.util.Collection;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.UrlUtils;
import java.net.URL;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.ClassUtils;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Resource;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class ClassPathScanner
{
    private static final Log LOG;
    private final ClassLoader classLoader;
    
    public ClassPathScanner(final ClassLoader classLoader) {
        this.classLoader = classLoader;
    }
    
    public Resource[] scanForResources(final String path, final String prefix, final String suffix) throws IOException {
        ClassPathScanner.LOG.debug("Scanning for classpath resources at '" + path + "' (Prefix: '" + prefix + "', Suffix: '" + suffix + "')");
        final Set<Resource> resources = new TreeSet<Resource>();
        final Set<String> resourceNames = this.findResourceNames(path, prefix, suffix);
        for (final String resourceName : resourceNames) {
            resources.add(new ClassPathResource(resourceName, this.classLoader));
            ClassPathScanner.LOG.debug("Found resource: " + resourceName);
        }
        return resources.toArray(new Resource[resources.size()]);
    }
    
    public Class<?>[] scanForClasses(final String location, final Class<?> implementedInterface) throws Exception {
        ClassPathScanner.LOG.debug("Scanning for classes at '" + location + "' (Implementing: '" + implementedInterface.getName() + "')");
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        final Set<String> resourceNames = this.findResourceNames(location, "", ".class");
        for (final String resourceName : resourceNames) {
            final String className = this.toClassName(resourceName);
            final Class<?> clazz = this.classLoader.loadClass(className);
            if (Modifier.isAbstract(clazz.getModifiers())) {
                ClassPathScanner.LOG.debug("Skipping abstract class: " + className);
            }
            else {
                if (!implementedInterface.isAssignableFrom(clazz)) {
                    continue;
                }
                try {
                    ClassUtils.instantiate(className, this.classLoader);
                }
                catch (final Exception e) {
                    throw new FlywayException("Unable to instantiate class: " + className);
                }
                classes.add(clazz);
                ClassPathScanner.LOG.debug("Found class: " + className);
            }
        }
        return classes.toArray(new Class[classes.size()]);
    }
    
    private String toClassName(final String resourceName) {
        final String nameWithDots = resourceName.replace("/", ".");
        return nameWithDots.substring(0, nameWithDots.length() - ".class".length());
    }
    
    private Set<String> findResourceNames(final String path, final String prefix, final String suffix) throws IOException {
        final Set<String> resourceNames = new TreeSet<String>();
        final List<URL> locationsUrls = this.getLocationUrlsForPath(path);
        for (final URL locationUrl : locationsUrls) {
            ClassPathScanner.LOG.debug("Scanning URL: " + locationUrl.toExternalForm());
            final UrlResolver urlResolver = this.createUrlResolver(locationUrl.getProtocol());
            final URL resolvedUrl = urlResolver.toStandardJavaUrl(locationUrl);
            final String protocol = resolvedUrl.getProtocol();
            final ClassPathLocationScanner classPathLocationScanner = this.createLocationScanner(protocol);
            if (classPathLocationScanner == null) {
                final String scanRoot = UrlUtils.toFilePath(resolvedUrl);
                ClassPathScanner.LOG.warn("Unable to scan location: " + scanRoot + " (unsupported protocol: " + protocol + ")");
            }
            else {
                resourceNames.addAll(classPathLocationScanner.findResourceNames(path, resolvedUrl));
            }
        }
        return this.filterResourceNames(resourceNames, prefix, suffix);
    }
    
    private List<URL> getLocationUrlsForPath(final String path) throws IOException {
        final List<URL> locationUrls = new ArrayList<URL>();
        if (this.classLoader.getClass().getName().startsWith("com.ibm")) {
            final Enumeration<URL> urls = this.classLoader.getResources(path + "/flyway.location");
            if (!urls.hasMoreElements()) {
                throw new FlywayException("Unable to determine URL for classpath location: " + path + " (ClassLoader: " + this.classLoader + ")" + " On WebSphere an empty file named flyway.location must be present on the classpath location for WebSphere to find it!");
            }
            while (urls.hasMoreElements()) {
                final URL url = urls.nextElement();
                locationUrls.add(new URL(URLDecoder.decode(url.toExternalForm(), "UTF-8").replace("/flyway.location", "")));
            }
        }
        else {
            final Enumeration<URL> urls = this.classLoader.getResources(path);
            if (!urls.hasMoreElements()) {
                throw new FlywayException("Unable to determine URL for classpath location: " + path + " (ClassLoader: " + this.classLoader + ")");
            }
            while (urls.hasMoreElements()) {
                locationUrls.add(urls.nextElement());
            }
        }
        return locationUrls;
    }
    
    private UrlResolver createUrlResolver(final String protocol) {
        if (new FeatureDetector(this.classLoader).isJBossVFSv2Available() && protocol.startsWith("vfs")) {
            return new JBossVFSv2UrlResolver();
        }
        return new DefaultUrlResolver();
    }
    
    private ClassPathLocationScanner createLocationScanner(final String protocol) {
        if ("file".equals(protocol)) {
            return new FileSystemClassPathLocationScanner();
        }
        if ("jar".equals(protocol) || "zip".equals(protocol) || "wsjar".equals(protocol)) {
            return new JarFileClassPathLocationScanner();
        }
        final FeatureDetector featureDetector = new FeatureDetector(this.classLoader);
        if (featureDetector.isJBossVFSv3Available() && "vfs".equals(protocol)) {
            return new JBossVFSv3ClassPathLocationScanner();
        }
        if (featureDetector.isOsgiFrameworkAvailable() && ("bundle".equals(protocol) || "bundleresource".equals(protocol))) {
            return new OsgiClassPathLocationScanner();
        }
        return null;
    }
    
    private Set<String> filterResourceNames(final Set<String> resourceNames, final String prefix, final String suffix) {
        final Set<String> filteredResourceNames = new TreeSet<String>();
        for (final String resourceName : resourceNames) {
            final String fileName = resourceName.substring(resourceName.lastIndexOf("/") + 1);
            if (fileName.startsWith(prefix) && fileName.endsWith(suffix) && fileName.length() > (prefix + suffix).length()) {
                filteredResourceNames.add(resourceName);
            }
            else {
                ClassPathScanner.LOG.debug("Filtering out resource: " + resourceName + " (filename: " + fileName + ")");
            }
        }
        return filteredResourceNames;
    }
    
    static {
        LOG = LogFactory.getLog(ClassPathScanner.class);
    }
}
