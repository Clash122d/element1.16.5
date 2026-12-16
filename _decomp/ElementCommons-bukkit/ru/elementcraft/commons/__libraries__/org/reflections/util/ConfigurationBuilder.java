// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections.util;

import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanners;
import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.reflections.ReflectionsException;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.HashSet;
import java.net.URL;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanner;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.reflections.Configuration;

public class ConfigurationBuilder implements Configuration
{
    public static final Set<Scanner> DEFAULT_SCANNERS;
    public static final Predicate<String> DEFAULT_INPUTS_FILTER;
    private Set<Scanner> scanners;
    private Set<URL> urls;
    private Predicate<String> inputsFilter;
    private boolean isParallel;
    private ClassLoader[] classLoaders;
    private boolean expandSuperTypes;
    
    public ConfigurationBuilder() {
        this.isParallel = true;
        this.expandSuperTypes = true;
        this.urls = new HashSet<URL>();
    }
    
    public static ConfigurationBuilder build(final Object... params) {
        final ConfigurationBuilder builder = new ConfigurationBuilder();
        final List<Object> parameters = new ArrayList<Object>();
        Object p = null;
        for (final Object param : params) {
            if (param.getClass().isArray()) {
                final Object[] array = (Object[])param;
                for (int length2 = array.length, j = 0; j < length2; ++j) {
                    p = array[j];
                    parameters.add(p);
                }
            }
            else if (param instanceof Iterable) {
                for (final Object p2 : (Iterable)param) {
                    parameters.add(p2);
                }
            }
            else {
                parameters.add(param);
            }
        }
        final ClassLoader[] loaders = Stream.of(params).filter(p -> p instanceof ClassLoader).distinct().toArray(ClassLoader[]::new);
        if (loaders.length != 0) {
            builder.addClassLoaders(loaders);
        }
        final FilterBuilder inputsFilter = new FilterBuilder();
        builder.filterInputsBy(inputsFilter);
        for (final Object param : parameters) {
            if (param instanceof String && !((String)param).isEmpty()) {
                builder.forPackage((String)param, loaders);
                inputsFilter.includePackage((String)param);
            }
            else if (param instanceof Class && !Scanner.class.isAssignableFrom((Class<?>)param)) {
                builder.addUrls(ClasspathHelper.forClass((Class<?>)param, loaders));
                inputsFilter.includePackage(((Class)param).getPackage().getName());
            }
            else if (param instanceof URL) {
                builder.addUrls((URL)param);
            }
            else if (param instanceof Scanner) {
                builder.addScanners((Scanner)param);
            }
            else {
                if (param instanceof Class && Scanner.class.isAssignableFrom((Class<?>)param)) {
                    try {
                        builder.addScanners(((Class)param).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
                        continue;
                    }
                    catch (final Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                if (!(param instanceof Predicate)) {
                    throw new ReflectionsException("could not use param '" + param + "'");
                }
                builder.filterInputsBy((Predicate<String>)param);
            }
        }
        if (builder.getUrls().isEmpty()) {
            builder.addUrls(ClasspathHelper.forClassLoader(loaders));
        }
        return builder;
    }
    
    public ConfigurationBuilder forPackage(final String pkg, final ClassLoader... classLoaders) {
        return this.addUrls(ClasspathHelper.forPackage(pkg, classLoaders));
    }
    
    public ConfigurationBuilder forPackages(final String... packages) {
        for (final String pkg : packages) {
            this.forPackage(pkg, new ClassLoader[0]);
        }
        return this;
    }
    
    @Override
    public Set<Scanner> getScanners() {
        return (this.scanners != null) ? this.scanners : ConfigurationBuilder.DEFAULT_SCANNERS;
    }
    
    public ConfigurationBuilder setScanners(final Scanner... scanners) {
        this.scanners = new HashSet<Scanner>(Arrays.asList(scanners));
        return this;
    }
    
    public ConfigurationBuilder addScanners(final Scanner... scanners) {
        if (this.scanners == null) {
            this.setScanners(scanners);
        }
        else {
            this.scanners.addAll(Arrays.asList(scanners));
        }
        return this;
    }
    
    @Override
    public Set<URL> getUrls() {
        return this.urls;
    }
    
    public ConfigurationBuilder setUrls(final Collection<URL> urls) {
        this.urls = new HashSet<URL>(urls);
        return this;
    }
    
    public ConfigurationBuilder setUrls(final URL... urls) {
        return this.setUrls(Arrays.asList(urls));
    }
    
    public ConfigurationBuilder addUrls(final Collection<URL> urls) {
        this.urls.addAll(urls);
        return this;
    }
    
    public ConfigurationBuilder addUrls(final URL... urls) {
        return this.addUrls(Arrays.asList(urls));
    }
    
    @Override
    public Predicate<String> getInputsFilter() {
        return (this.inputsFilter != null) ? this.inputsFilter : ConfigurationBuilder.DEFAULT_INPUTS_FILTER;
    }
    
    public ConfigurationBuilder setInputsFilter(final Predicate<String> inputsFilter) {
        this.inputsFilter = inputsFilter;
        return this;
    }
    
    public ConfigurationBuilder filterInputsBy(final Predicate<String> inputsFilter) {
        return this.setInputsFilter(inputsFilter);
    }
    
    @Override
    public boolean isParallel() {
        return this.isParallel;
    }
    
    public ConfigurationBuilder setParallel(final boolean parallel) {
        this.isParallel = parallel;
        return this;
    }
    
    @Override
    public ClassLoader[] getClassLoaders() {
        return this.classLoaders;
    }
    
    public ConfigurationBuilder setClassLoaders(final ClassLoader[] classLoaders) {
        this.classLoaders = classLoaders;
        return this;
    }
    
    public ConfigurationBuilder addClassLoaders(final ClassLoader... classLoaders) {
        this.classLoaders = ((this.classLoaders == null) ? classLoaders : Stream.concat((Stream<?>)Arrays.stream(this.classLoaders), (Stream<?>)Arrays.stream(classLoaders)).distinct().toArray(ClassLoader[]::new));
        return this;
    }
    
    @Override
    public boolean shouldExpandSuperTypes() {
        return this.expandSuperTypes;
    }
    
    public ConfigurationBuilder setExpandSuperTypes(final boolean expandSuperTypes) {
        this.expandSuperTypes = expandSuperTypes;
        return this;
    }
    
    static {
        DEFAULT_SCANNERS = new HashSet<Scanner>(Arrays.asList(Scanners.TypesAnnotated, Scanners.SubTypes));
        DEFAULT_INPUTS_FILTER = (t -> true);
    }
}
