// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.loader;

import java.util.Iterator;
import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

final class ConfigurationFormats
{
    private static final boolean USE_OWN_CLASSLOADER;
    private static final String[] OWN_CLASSLOADER_SENTINEL_CLASSES;
    static final Map<String, Holder> BY_EXTENSION;
    static final Set<Holder> FORMATS;
    
    private ConfigurationFormats() {
    }
    
    static Set<ConfigurationFormat> unwrappedFormats() {
        return UnwrappedFormats.UNWRAPPED_FORMATS;
    }
    
    static {
        OWN_CLASSLOADER_SENTINEL_CLASSES = new String[] { "org.bukkit.Bukkit" };
        final String property = System.getProperty("configurate.services.discoverOnOwnClassloader");
        boolean useOwnLoader;
        if (property != null) {
            useOwnLoader = Boolean.parseBoolean(property);
        }
        else {
            useOwnLoader = false;
            final String[] own_CLASSLOADER_SENTINEL_CLASSES = ConfigurationFormats.OWN_CLASSLOADER_SENTINEL_CLASSES;
            final int length = own_CLASSLOADER_SENTINEL_CLASSES.length;
            int i = 0;
            while (i < length) {
                final String clazz = own_CLASSLOADER_SENTINEL_CLASSES[i];
                try {
                    Class.forName(clazz);
                    useOwnLoader = true;
                }
                catch (final ClassNotFoundException ex2) {
                    ++i;
                    continue;
                }
                break;
            }
        }
        USE_OWN_CLASSLOADER = useOwnLoader;
        final Map<String, Holder> byExtension = new HashMap<String, Holder>();
        final Set<Holder> formats = new HashSet<Holder>();
        ServiceLoader<ConfigurationFormat> loader;
        if (ConfigurationFormats.USE_OWN_CLASSLOADER) {
            loader = ServiceLoader.load(ConfigurationFormat.class, ConfigurationFormats.class.getClassLoader());
        }
        else {
            loader = ServiceLoader.load(ConfigurationFormat.class);
        }
        final Iterator<ConfigurationFormat> it = loader.iterator();
        while (it.hasNext()) {
            Holder holder;
            try {
                holder = new Holder(it.next());
            }
            catch (final ServiceConfigurationError ex) {
                holder = new Holder(ex);
            }
            formats.add(holder);
            if (holder.successful()) {
                final ConfigurationFormat format = holder.format;
                if (format == null) {
                    continue;
                }
                final Set<String> supportedExtensions = Objects.requireNonNull(format.supportedExtensions(), () -> "The supported extensions field was improperly null on " + format);
                for (final String ext : supportedExtensions) {
                    byExtension.put(ext, holder);
                }
            }
        }
        BY_EXTENSION = UnmodifiableCollections.copyOf(byExtension);
        FORMATS = UnmodifiableCollections.copyOf(formats);
    }
    
    static final class UnwrappedFormats
    {
        static final Set<ConfigurationFormat> UNWRAPPED_FORMATS;
        
        private UnwrappedFormats() {
        }
        
        static {
            final Set<ConfigurationFormat> formats = new HashSet<ConfigurationFormat>(ConfigurationFormats.FORMATS.size());
            for (final Holder format : ConfigurationFormats.FORMATS) {
                formats.add(format.get());
            }
            UNWRAPPED_FORMATS = UnmodifiableCollections.copyOf(formats);
        }
    }
    
    static final class Holder
    {
        private final ConfigurationFormat format;
        private final ServiceConfigurationError error;
        
        Holder(final ConfigurationFormat format) {
            this.format = format;
            this.error = null;
        }
        
        Holder(final ServiceConfigurationError error) {
            this.format = null;
            this.error = error;
        }
        
        ConfigurationFormat get() {
            if (this.error != null) {
                throw this.error;
            }
            assert this.format != null;
            return this.format;
        }
        
        boolean successful() {
            return this.format != null;
        }
    }
}
