// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import java.io.Serializable;

@Deprecated(since = "6.2")
@Remove
public class IdGenerator implements Serializable
{
    private String name;
    private String identifierGeneratorStrategy;
    private Properties params;
    
    public IdGenerator() {
        this.params = new Properties();
    }
    
    public String getIdentifierGeneratorStrategy() {
        return this.identifierGeneratorStrategy;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Properties getParams() {
        return this.params;
    }
    
    public void setIdentifierGeneratorStrategy(final String string) {
        this.identifierGeneratorStrategy = string;
    }
    
    public void setName(final String string) {
        this.name = string;
    }
    
    public void addParam(final String key, final String value) {
        this.params.setProperty(key, value);
    }
}
