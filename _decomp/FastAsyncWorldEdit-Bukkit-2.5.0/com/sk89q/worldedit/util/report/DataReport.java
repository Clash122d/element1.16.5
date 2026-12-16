// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.report;

import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import java.util.Arrays;
import java.util.Set;
import com.google.common.collect.Sets;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.List;

public class DataReport implements Report
{
    private final String title;
    private final List<Line> lines;
    
    public DataReport(final String title) {
        this.lines = Lists.newArrayList();
        Preconditions.checkNotNull((Object)title, (Object)"title");
        this.title = title;
    }
    
    public void append(final String key, final String message) {
        Preconditions.checkNotNull((Object)key, (Object)"key");
        this.lines.add(new Line(key, message));
    }
    
    public void append(final String key, final String message, final Object... values) {
        Preconditions.checkNotNull((Object)message, (Object)"values");
        Preconditions.checkNotNull((Object)values, (Object)"values");
        this.append(key, String.format(message, values));
    }
    
    public void append(final String key, final byte value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final short value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final int value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final long value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final float value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final double value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final boolean value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final char value) {
        this.append(key, String.valueOf(value));
    }
    
    public void append(final String key, final Object value) {
        this.append(key, getStringValue(value, Sets.newHashSet()));
    }
    
    private static String getStringValue(Object value, final Set<Object> seen) {
        if (seen.contains(value)) {
            return "<Recursive>";
        }
        seen.add(value);
        if (value instanceof Object[]) {
            value = Arrays.asList(value);
        }
        if (value instanceof Collection) {
            final StringBuilder builder = new StringBuilder();
            boolean first = true;
            for (final Object entry : (Collection)value) {
                if (first) {
                    first = false;
                }
                else {
                    builder.append("\n");
                }
                builder.append(getStringValue(entry, Sets.newHashSet((Iterable)seen)));
            }
            return builder.toString();
        }
        if (value instanceof Map) {
            final StringBuilder builder = new StringBuilder();
            boolean first = true;
            for (Map.Entry<?, ?> entry2 : ((Map)value).entrySet()) {
                if (first) {
                    first = false;
                }
                else {
                    builder.append("\n");
                }
                String key = getStringValue(entry2.getKey(), Sets.newHashSet((Iterable)seen)).replaceAll("[\r\n]", "");
                if (key.length() > 60) {
                    key = key.substring(0, 60) + "...";
                }
                builder.append(key).append(": ").append(getStringValue(entry2.getValue(), Sets.newHashSet((Iterable)seen)));
            }
            return builder.toString();
        }
        return String.valueOf(value);
    }
    
    @Override
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public String toString() {
        if (!this.lines.isEmpty()) {
            final StringBuilder builder = new StringBuilder();
            boolean first = true;
            for (final Line line : this.lines) {
                if (first) {
                    first = false;
                }
                else {
                    builder.append("\n");
                }
                builder.append(line.key).append(": ");
                if (line.value == null) {
                    builder.append("null");
                }
                else if (line.value.contains("\n")) {
                    builder.append("\n");
                    builder.append(line.value.replaceAll("(?m)^", "\t"));
                }
                else {
                    builder.append(line.value);
                }
            }
            return builder.toString();
        }
        return "No data.";
    }
    
    private static class Line
    {
        private final String key;
        private final String value;
        
        public Line(final String key, final String value) {
            this.key = key;
            this.value = value;
        }
    }
}
