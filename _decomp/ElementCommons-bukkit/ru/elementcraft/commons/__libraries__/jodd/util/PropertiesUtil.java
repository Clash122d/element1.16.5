// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Map;
import java.util.Iterator;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;
import java.util.Properties;

public class PropertiesUtil
{
    public static Properties createFromFile(final String fileName) throws IOException {
        return createFromFile(new File(fileName));
    }
    
    public static Properties createFromFile(final File file) throws IOException {
        final Properties prop = new Properties();
        loadFromFile(prop, file);
        return prop;
    }
    
    public static void loadFromFile(final Properties p, final String fileName) throws IOException {
        loadFromFile(p, new File(fileName));
    }
    
    public static void loadFromFile(final Properties p, final File file) throws IOException {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(file);
            p.load(fis);
        }
        finally {
            IOUtil.close(fis);
        }
    }
    
    public static void writeToFile(final Properties p, final String fileName) throws IOException {
        writeToFile(p, new File(fileName), null);
    }
    
    public static void writeToFile(final Properties p, final String fileName, final String header) throws IOException {
        writeToFile(p, new File(fileName), header);
    }
    
    public static void writeToFile(final Properties p, final File file) throws IOException {
        writeToFile(p, file, null);
    }
    
    public static void writeToFile(final Properties p, final File file, final String header) throws IOException {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(file);
            p.store(fos, header);
        }
        finally {
            IOUtil.close(fos);
        }
    }
    
    public static Properties createFromString(final String data) throws IOException {
        final Properties p = new Properties();
        loadFromString(p, data);
        return p;
    }
    
    public static void loadFromString(final Properties p, final String data) throws IOException {
        try (final ByteArrayInputStream is = new ByteArrayInputStream(data.getBytes(StandardCharsets.ISO_8859_1))) {
            p.load(is);
        }
    }
    
    public static Properties subset(final Properties p, String prefix, final boolean stripPrefix) {
        if (StringUtil.isBlank(prefix)) {
            return p;
        }
        if (!prefix.endsWith(".")) {
            prefix += '.';
        }
        final Properties result = new Properties();
        final int baseLen = prefix.length();
        for (final Object o : p.keySet()) {
            final String key = (String)o;
            if (key.startsWith(prefix)) {
                result.setProperty(stripPrefix ? key.substring(baseLen) : key, p.getProperty(key));
            }
        }
        return result;
    }
    
    public static String getProperty(final Map map, final String key) {
        return getProperty(map, key, null);
    }
    
    public static String getProperty(final Map map, final String key, final String defaultValue) {
        final Object val = map.get(key);
        return (String)((val instanceof String) ? val : defaultValue);
    }
    
    public static void resolveAllVariables(final Properties prop) {
        for (final Object o : prop.keySet()) {
            final String key = (String)o;
            final String value = resolveProperty(prop, key);
            prop.setProperty(key, value);
        }
    }
    
    public static String resolveProperty(final Map map, final String key) {
        final String value = getProperty(map, key);
        if (value == null) {
            return null;
        }
        return StringTemplateParser.of(macroName -> getProperty(map, macroName)).setParseValues(true).apply(value);
    }
}
