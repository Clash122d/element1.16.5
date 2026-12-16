// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.io.IOException;
import java.io.File;

public interface iConfig
{
    Object getConfig();
    
    boolean contains(final String p0);
    
    void createSection(final String p0);
    
    void set(final String p0, final Object p1);
    
    void save(final File p0) throws IOException;
    
    String getString(final String p0);
    
    Integer getInt(final String p0);
    
    boolean getBoolean(final String p0);
    
    double getDouble(final String p0);
    
    long getLong(final String p0);
    
    List<String> getStringList(final String p0);
    
    LinkedHashMap<BigDecimal, String> getConfigurationSectionSort(final String p0);
}
