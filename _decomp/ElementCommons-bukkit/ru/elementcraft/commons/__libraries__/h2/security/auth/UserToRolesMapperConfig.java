// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import java.util.ArrayList;
import java.util.List;

public class UserToRolesMapperConfig implements HasConfigProperties
{
    private String className;
    private List<PropertyConfig> properties;
    
    public String getClassName() {
        return this.className;
    }
    
    public void setClassName(final String className) {
        this.className = className;
    }
    
    @Override
    public List<PropertyConfig> getProperties() {
        if (this.properties == null) {
            this.properties = new ArrayList<PropertyConfig>();
        }
        return this.properties;
    }
}
