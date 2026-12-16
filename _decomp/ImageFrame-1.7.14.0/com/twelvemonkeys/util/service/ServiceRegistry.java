// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.service;

import java.util.Locale;
import javax.imageio.spi.ImageReaderWriterSpi;
import java.util.Arrays;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.spi.ImageReaderSpi;
import java.nio.channels.spi.SelectorProvider;
import java.nio.charset.spi.CharsetProvider;
import com.twelvemonkeys.util.FilterIterator;
import java.util.Properties;
import java.util.Enumeration;
import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import com.twelvemonkeys.lang.Validate;
import java.util.Iterator;
import java.util.Map;

public class ServiceRegistry
{
    public static final String SERVICES = "META-INF/services/";
    private final Map<Class<?>, CategoryRegistry> categoryMap;
    
    public ServiceRegistry(final Iterator<? extends Class<?>> iterator) {
        Validate.notNull(iterator, "categories");
        final LinkedHashMap m = new LinkedHashMap();
        while (iterator.hasNext()) {
            this.putCategory(m, iterator.next());
        }
        this.categoryMap = (Map<Class<?>, CategoryRegistry>)Collections.unmodifiableMap((Map<?, ?>)m);
    }
    
    private <T> void putCategory(final Map<Class<?>, CategoryRegistry> map, final Class<T> clazz) {
        map.put(clazz, new CategoryRegistry(clazz));
    }
    
    public void registerApplicationClasspathSPIs() {
        final ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        final Iterator<Class<?>> categories = this.categories();
        while (categories.hasNext()) {
            final Class clazz = categories.next();
            try {
                final Enumeration<URL> resources = contextClassLoader.getResources("META-INF/services/" + clazz.getName());
                while (resources.hasMoreElements()) {
                    this.registerSPIs(resources.nextElement(), (Class<Object>)clazz, contextClassLoader);
                }
            }
            catch (final IOException ex) {
                throw new ServiceConfigurationError(ex);
            }
        }
    }
    
     <T> void registerSPIs(final URL url, final Class<T> clazz, final ClassLoader loader) {
        final Properties properties = new Properties();
        try {
            properties.load(url.openStream());
        }
        catch (final IOException ex) {
            throw new ServiceConfigurationError(ex);
        }
        if (!properties.isEmpty()) {
            final CategoryRegistry categoryRegistry = this.categoryMap.get(clazz);
            for (final String name : properties.keySet()) {
                try {
                    categoryRegistry.register(Class.forName(name, true, loader).newInstance());
                }
                catch (final ClassNotFoundException ex2) {
                    throw new ServiceConfigurationError(ex2);
                }
                catch (final IllegalAccessException ex3) {
                    throw new ServiceConfigurationError(ex3);
                }
                catch (final InstantiationException ex4) {
                    throw new ServiceConfigurationError(ex4);
                }
                catch (final IllegalArgumentException ex5) {
                    throw new ServiceConfigurationError(ex5);
                }
            }
        }
    }
    
    protected <T> Iterator<T> providers(final Class<T> clazz) {
        return this.getRegistry(clazz).providers();
    }
    
    protected Iterator<Class<?>> categories() {
        return this.categoryMap.keySet().iterator();
    }
    
    protected Iterator<Class<?>> compatibleCategories(final Object o) {
        return new FilterIterator<Class<?>>(this.categories(), new FilterIterator.Filter<Class<?>>() {
            @Override
            public boolean accept(final Class<?> clazz) {
                return clazz.isInstance(o);
            }
        });
    }
    
    protected Iterator<Class<?>> containingCategories(final Object o) {
        return new FilterIterator<Class<?>>(this.categories(), new FilterIterator.Filter<Class<?>>() {
            @Override
            public boolean accept(final Class<?> clazz) {
                return ServiceRegistry.this.getRegistry(clazz).contains(o);
            }
        }) {
            Class<?> current;
            
            @Override
            public Class next() {
                return this.current = super.next();
            }
            
            @Override
            public void remove() {
                if (this.current == null) {
                    throw new IllegalStateException("No current element");
                }
                ServiceRegistry.this.getRegistry(this.current).deregister(o);
                this.current = null;
            }
        };
    }
    
    private <T> CategoryRegistry<T> getRegistry(final Class<T> clazz) {
        final CategoryRegistry categoryRegistry = this.categoryMap.get(clazz);
        if (categoryRegistry == null) {
            throw new IllegalArgumentException("No such category: " + clazz.getName());
        }
        return categoryRegistry;
    }
    
    public boolean register(final Object o) {
        final Iterator<Class<?>> compatibleCategories = this.compatibleCategories(o);
        boolean b = false;
        while (compatibleCategories.hasNext()) {
            if (this.registerImpl(o, compatibleCategories.next()) && !b) {
                b = true;
            }
        }
        return b;
    }
    
    private <T> boolean registerImpl(final Object obj, final Class<T> clazz) {
        return this.getRegistry(clazz).register(clazz.cast(obj));
    }
    
    public <T> boolean register(final T t, final Class<? super T> clazz) {
        return this.registerImpl(t, clazz);
    }
    
    public boolean deregister(final Object o) {
        final Iterator<Class<?>> containingCategories = this.containingCategories(o);
        boolean b = false;
        while (containingCategories.hasNext()) {
            if (this.deregister(o, containingCategories.next()) && !b) {
                b = true;
            }
        }
        return b;
    }
    
    public boolean deregister(final Object o, final Class<?> clazz) {
        return this.getRegistry(clazz).deregister(o);
    }
    
    public static void main(final String[] array) {
        abstract class Spi
        {
        }
        final ServiceRegistry serviceRegistry = new ServiceRegistry(Arrays.asList(CharsetProvider.class, SelectorProvider.class, ImageReaderSpi.class, ImageWriterSpi.class, Spi.class).iterator());
        serviceRegistry.registerApplicationClasspathSPIs();
        class One extends Spi
        {
        }
        final One one = new One();
        class Two extends Spi
        {
        }
        final Two two = new Two();
        serviceRegistry.register(one, Spi.class);
        serviceRegistry.register(two, Spi.class);
        serviceRegistry.deregister(one);
        serviceRegistry.deregister(one, Spi.class);
        serviceRegistry.deregister(two, Spi.class);
        serviceRegistry.deregister(two);
        final Iterator<Class<?>> categories = serviceRegistry.categories();
        System.out.println("Categories: ");
        while (categories.hasNext()) {
            final Class clazz = categories.next();
            System.out.println("  " + clazz.getName() + ":");
            final Iterator<Object> providers = (Iterator<Object>)serviceRegistry.providers((Class<ImageReaderWriterSpi>)clazz);
            ImageReaderWriterSpi next = null;
            while (providers.hasNext()) {
                next = providers.next();
                System.out.println("    " + next);
                if (next instanceof ImageReaderWriterSpi) {
                    System.out.println("    - " + next.getDescription(null));
                }
                if (providers.hasNext()) {
                    providers.remove();
                }
            }
            if (next != null) {
                final Iterator<Class<?>> containingCategories = serviceRegistry.containingCategories(next);
                int i = 0;
                while (containingCategories.hasNext()) {
                    if (clazz == containingCategories.next()) {
                        containingCategories.remove();
                        ++i;
                    }
                }
                if (i != 1) {
                    System.err.println("Removed " + next + " from " + i + " categories");
                }
            }
            final Iterator<Object> providers2 = serviceRegistry.providers((Class<Object>)clazz);
            if (!providers2.hasNext()) {
                System.out.println("All providers successfully deregistered");
            }
            while (providers2.hasNext()) {
                System.err.println("Not removed: " + providers2.next());
            }
        }
    }
    
    class CategoryRegistry<T>
    {
        private final Class<T> category;
        private final Map<Class, T> providers;
        
        CategoryRegistry(final Class<T> category) {
            this.providers = new LinkedHashMap<Class, T>();
            Validate.notNull(category, "category");
            this.category = category;
        }
        
        private void checkCategory(final Object obj) {
            if (!this.category.isInstance(obj)) {
                throw new IllegalArgumentException(obj + " not instance of category " + this.category.getName());
            }
        }
        
        public boolean register(final T t) {
            this.checkCategory(t);
            if (!this.contains(t)) {
                this.providers.put(t.getClass(), t);
                this.processRegistration(t);
                return true;
            }
            return false;
        }
        
        void processRegistration(final T t) {
            if (t instanceof RegisterableService) {
                ((RegisterableService)t).onRegistration(ServiceRegistry.this, this.category);
            }
        }
        
        public boolean deregister(final Object o) {
            this.checkCategory(o);
            final T remove = this.providers.remove(o.getClass());
            if (remove != null) {
                this.processDeregistration(remove);
                return true;
            }
            return false;
        }
        
        void processDeregistration(final T t) {
            if (t instanceof RegisterableService) {
                ((RegisterableService)t).onDeregistration(ServiceRegistry.this, this.category);
            }
        }
        
        public boolean contains(final Object o) {
            return this.providers.containsKey((o != null) ? o.getClass() : null);
        }
        
        public Iterator<T> providers() {
            return new Iterator<T>() {
                T current;
                final /* synthetic */ Iterator val$iterator = CategoryRegistry.this.providers.values().iterator();
                
                @Override
                public boolean hasNext() {
                    return this.val$iterator.hasNext();
                }
                
                @Override
                public T next() {
                    return this.current = this.val$iterator.next();
                }
                
                @Override
                public void remove() {
                    this.val$iterator.remove();
                    CategoryRegistry.this.processDeregistration(this.current);
                }
            };
        }
    }
}
