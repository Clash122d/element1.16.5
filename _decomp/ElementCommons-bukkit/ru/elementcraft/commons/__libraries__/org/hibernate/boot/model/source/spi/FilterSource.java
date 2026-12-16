// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.Map;

public interface FilterSource
{
    String getName();
    
    String getCondition();
    
    boolean shouldAutoInjectAliases();
    
    Map<String, String> getAliasToTableMap();
    
    Map<String, String> getAliasToEntityMap();
}
