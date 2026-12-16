// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import com.google.common.collect.UnmodifiableIterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import com.google.common.collect.ImmutableList;

public final class ConfigPath
{
    private final ImmutableList<String> parts;
    
    private ConfigPath(final ImmutableList<String> parts) {
        this.parts = parts;
    }
    
    public static ConfigPath dotDelimited(final String delimitedPath) {
        return delimitedBy(delimitedPath, ".");
    }
    
    public static ConfigPath delimitedBy(final String delimitedPath, final String delimiter) {
        Preconditions.notEmpty(delimitedPath, "delimitedPath");
        return literal(Strings.split(delimitedPath, delimiter));
    }
    
    public static ConfigPath literal(final String path) {
        Preconditions.notEmpty(path, "path");
        return new ConfigPath((ImmutableList<String>)ImmutableList.of((Object)path));
    }
    
    public static ConfigPath literal(final String... parts) {
        Preconditions.notEmpty(parts, "parts");
        for (final String part : parts) {
            Preconditions.notEmpty(part, "parts element");
        }
        return new ConfigPath((ImmutableList<String>)ImmutableList.copyOf((Object[])parts));
    }
    
    public int getPartsLength() {
        return this.parts.size();
    }
    
    public String getPart(final int index) {
        return (String)this.parts.get(index);
    }
    
    public String getLastPart() {
        return (String)this.parts.get(this.parts.size() - 1);
    }
    
    public String asRawKey() {
        Preconditions.checkState(this.getPartsLength() == 1, "must contain a single part");
        return this.getPart(0);
    }
    
    public ConfigPath replace(final String target, final String replacement) {
        final ImmutableList.Builder<String> pathPartsBuilder = (ImmutableList.Builder<String>)ImmutableList.builder();
        for (final String pathPart : this.parts) {
            pathPartsBuilder.add((Object)pathPart.replace(target, replacement));
        }
        return new ConfigPath((ImmutableList<String>)pathPartsBuilder.build());
    }
    
    public String format(final String delimiter) {
        return String.join(delimiter, (Iterable<? extends CharSequence>)this.parts);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final ConfigPath other = (ConfigPath)obj;
        return this.parts.equals((Object)other.parts);
    }
    
    @Override
    public int hashCode() {
        return this.parts.hashCode();
    }
    
    @Override
    public String toString() {
        return this.format(" > ");
    }
}
