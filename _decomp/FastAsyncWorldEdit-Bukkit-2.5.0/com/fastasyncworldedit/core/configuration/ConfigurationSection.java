// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ConfigurationSection
{
    Set<String> getKeys(final boolean deep);
    
    Map<String, Object> getValues(final boolean deep);
    
    boolean contains(final String path);
    
    boolean isSet(final String path);
    
    String getCurrentPath();
    
    String getName();
    
    Configuration getRoot();
    
    ConfigurationSection getParent();
    
    Object get(final String path);
    
    Object get(final String path, final Object def);
    
    void set(final String path, final Object value);
    
    ConfigurationSection createSection(final String path);
    
    ConfigurationSection createSection(final String path, final Map<?, ?> map);
    
    String getString(final String path);
    
    String getString(final String path, final String def);
    
    boolean isString(final String path);
    
    int getInt(final String path);
    
    int getInt(final String path, final int def);
    
    boolean isInt(final String path);
    
    boolean getBoolean(final String path);
    
    boolean getBoolean(final String path, final boolean def);
    
    boolean isBoolean(final String path);
    
    double getDouble(final String path);
    
    double getDouble(final String path, final double def);
    
    boolean isDouble(final String path);
    
    long getLong(final String path);
    
    long getLong(final String path, final long def);
    
    boolean isLong(final String path);
    
    List<?> getList(final String path);
    
    List<?> getList(final String path, final List<?> def);
    
    boolean isList(final String path);
    
    List<String> getStringList(final String path);
    
    List<Integer> getIntegerList(final String path);
    
    List<Boolean> getBooleanList(final String path);
    
    List<Double> getDoubleList(final String path);
    
    List<Float> getFloatList(final String path);
    
    List<Long> getLongList(final String path);
    
    List<Byte> getByteList(final String path);
    
    List<Character> getCharacterList(final String path);
    
    List<Short> getShortList(final String path);
    
    List<Map<?, ?>> getMapList(final String path);
    
    ConfigurationSection getConfigurationSection(final String path);
    
    boolean isConfigurationSection(final String path);
    
    ConfigurationSection getDefaultSection();
    
    void addDefault(final String path, final Object value);
}
