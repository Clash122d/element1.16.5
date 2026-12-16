// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import java.io.Serializable;

@Deprecated
@Remove
public class TypeDef implements Serializable
{
    private String typeClass;
    private Properties parameters;
    
    public TypeDef(final String typeClass, final Properties parameters) {
        this.typeClass = typeClass;
        this.parameters = parameters;
    }
    
    public Properties getParameters() {
        return this.parameters;
    }
    
    public String getTypeClass() {
        return this.typeClass;
    }
}
