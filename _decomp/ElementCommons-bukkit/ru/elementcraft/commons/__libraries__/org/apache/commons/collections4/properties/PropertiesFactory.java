// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.properties;

import java.util.Properties;

public class PropertiesFactory extends AbstractPropertiesFactory<Properties>
{
    public static final PropertiesFactory INSTANCE;
    
    private PropertiesFactory() {
    }
    
    @Override
    protected Properties createProperties() {
        return new Properties();
    }
    
    static {
        INSTANCE = new PropertiesFactory();
    }
}
