// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Map;
import java.util.TreeMap;
import java.io.PrintWriter;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.LineNumberReader;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Properties;

public class SortedProperties extends Properties
{
    private static final long serialVersionUID = 1L;
    
    @Override
    public synchronized Enumeration<Object> keys() {
        final ArrayList c = new ArrayList();
        final Iterator<Object> iterator = this.keySet().iterator();
        while (iterator.hasNext()) {
            c.add(iterator.next().toString());
        }
        c.sort(null);
        return Collections.enumeration((Collection<Object>)c);
    }
    
    public static boolean getBooleanProperty(final Properties properties, final String key, final boolean b) {
        try {
            return Utils.parseBoolean(properties.getProperty(key, null), b, true);
        }
        catch (final IllegalArgumentException ex) {
            ex.printStackTrace();
            return b;
        }
    }
    
    public static int getIntProperty(final Properties properties, final String key, final int i) {
        final String property = properties.getProperty(key, Integer.toString(i));
        try {
            return Integer.decode(property);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return i;
        }
    }
    
    public static String getStringProperty(final Properties properties, final String key, final String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    public static synchronized SortedProperties loadProperties(final String s) throws IOException {
        final SortedProperties sortedProperties = new SortedProperties();
        if (FileUtils.exists(s)) {
            try (final InputStream inputStream = FileUtils.newInputStream(s)) {
                sortedProperties.load(new InputStreamReader(inputStream, StandardCharsets.ISO_8859_1));
            }
        }
        return sortedProperties;
    }
    
    public synchronized void store(final String s) throws IOException {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        this.store(out, null);
        final LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(new ByteArrayInputStream(out.toByteArray()), StandardCharsets.ISO_8859_1));
        OutputStreamWriter out2;
        try {
            out2 = new OutputStreamWriter(FileUtils.newOutputStream(s, false), StandardCharsets.ISO_8859_1);
        }
        catch (final Exception cause) {
            throw new IOException(cause.toString(), cause);
        }
        try (final PrintWriter printWriter = new PrintWriter(new BufferedWriter(out2))) {
            while (true) {
                final String line = lineNumberReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.startsWith("#")) {
                    continue;
                }
                printWriter.print(line + "\n");
            }
        }
    }
    
    public synchronized String toLines() {
        final StringBuilder sb = new StringBuilder();
        for (final Map.Entry entry : new TreeMap(this).entrySet()) {
            sb.append(entry.getKey()).append('=').append(entry.getValue()).append('\n');
        }
        return sb.toString();
    }
    
    public static SortedProperties fromLines(final String s) {
        final SortedProperties sortedProperties = new SortedProperties();
        for (final String s2 : StringUtils.arraySplit(s, '\n', true)) {
            final int index = s2.indexOf(61);
            if (index > 0) {
                sortedProperties.put(s2.substring(0, index), s2.substring(index + 1));
            }
        }
        return sortedProperties;
    }
}
