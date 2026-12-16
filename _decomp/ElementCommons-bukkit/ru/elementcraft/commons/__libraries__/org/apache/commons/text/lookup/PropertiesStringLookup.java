// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import java.nio.file.Path;

final class PropertiesStringLookup extends AbstractPathFencedLookup
{
    static final PropertiesStringLookup INSTANCE;
    static final String SEPARATOR = "::";
    
    static String toPropertyKey(final String file, final String key) {
        return AbstractStringLookup.toLookupKey(file, "::", key);
    }
    
    PropertiesStringLookup(final Path... fences) {
        super(fences);
    }
    
    @Override
    public String lookup(final String key) {
        if (key == null) {
            return null;
        }
        final String[] keys = key.split("::");
        final int keyLen = keys.length;
        if (keyLen < 2) {
            throw IllegalArgumentExceptions.format("Bad properties key format [%s]; expected format is %s.", key, toPropertyKey("DocumentPath", "Key"));
        }
        final String documentPath = keys[0];
        final String propertyKey = StringUtils.substringAfter(key, "::");
        try {
            final Properties properties = new Properties();
            try (final InputStream inputStream = Files.newInputStream(this.getPath(documentPath), new OpenOption[0])) {
                properties.load(inputStream);
            }
            return properties.getProperty(propertyKey);
        }
        catch (final Exception e) {
            throw IllegalArgumentExceptions.format(e, "Error looking up properties [%s] and key [%s].", documentPath, propertyKey);
        }
    }
    
    static {
        INSTANCE = new PropertiesStringLookup((Path[])null);
    }
}
