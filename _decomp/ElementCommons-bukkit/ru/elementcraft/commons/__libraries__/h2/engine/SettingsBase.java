// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.util.Arrays;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.HashMap;

public class SettingsBase
{
    private final HashMap<String, String> settings;
    
    protected SettingsBase(final HashMap<String, String> settings) {
        this.settings = settings;
    }
    
    protected boolean get(final String str, final boolean b) {
        final String value = this.get(str, Boolean.toString(b));
        try {
            return Utils.parseBoolean(value, b, true);
        }
        catch (final IllegalArgumentException ex) {
            throw DbException.get(22018, ex, "key:" + str + " value:" + value);
        }
    }
    
    void set(final String key, final boolean b) {
        this.settings.put(key, Boolean.toString(b));
    }
    
    protected int get(final String str, final int i) {
        final String value = this.get(str, Integer.toString(i));
        try {
            return Integer.decode(value);
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, "key:" + str + " value:" + value);
        }
    }
    
    protected String get(final String s, final String s2) {
        final String s3 = this.settings.get(s);
        if (s3 != null) {
            return s3;
        }
        final StringBuilder sb = new StringBuilder("h2.");
        int n = 0;
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 == '_') {
                n = 1;
            }
            else {
                sb.append((n != 0) ? Character.toUpperCase(char1) : Character.toLowerCase(char1));
                n = 0;
            }
        }
        final String property = Utils.getProperty(sb.toString(), s2);
        this.settings.put(s, property);
        return property;
    }
    
    protected boolean containsKey(final String key) {
        return this.settings.containsKey(key);
    }
    
    public HashMap<String, String> getSettings() {
        return this.settings;
    }
    
    public Map.Entry<String, String>[] getSortedSettings() {
        final Map.Entry[] a = this.settings.entrySet().toArray(new Map.Entry[0]);
        Arrays.sort(a, Comparator.comparing((Function<? super Map.Entry, ? extends Comparable>)Map.Entry::getKey));
        return a;
    }
}
