// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.org.slf4j.helpers;

import java.util.Map;
import me.jet315.antiafkpro.libs.org.slf4j.spi.MDCAdapter;

public class NOPMDCAdapter implements MDCAdapter
{
    @Override
    public void clear() {
    }
    
    @Override
    public String get(final String s) {
        return null;
    }
    
    @Override
    public void put(final String s, final String s2) {
    }
    
    @Override
    public void remove(final String s) {
    }
    
    @Override
    public Map<String, String> getCopyOfContextMap() {
        return null;
    }
    
    @Override
    public void setContextMap(final Map<String, String> map) {
    }
}
