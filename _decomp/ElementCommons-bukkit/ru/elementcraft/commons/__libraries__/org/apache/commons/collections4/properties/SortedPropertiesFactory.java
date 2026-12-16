// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.properties;

import java.util.Properties;

public class SortedPropertiesFactory extends AbstractPropertiesFactory<SortedProperties>
{
    public static final SortedPropertiesFactory INSTANCE;
    
    private SortedPropertiesFactory() {
    }
    
    @Override
    protected SortedProperties createProperties() {
        return new SortedProperties();
    }
    
    static {
        INSTANCE = new SortedPropertiesFactory();
    }
}
