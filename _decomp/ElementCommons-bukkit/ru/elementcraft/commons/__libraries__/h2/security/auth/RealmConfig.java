// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import java.util.ArrayList;
import java.util.List;

public class RealmConfig implements HasConfigProperties
{
    private String name;
    private String validatorClass;
    private List<PropertyConfig> properties;
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getValidatorClass() {
        return this.validatorClass;
    }
    
    public void setValidatorClass(final String validatorClass) {
        this.validatorClass = validatorClass;
    }
    
    @Override
    public List<PropertyConfig> getProperties() {
        if (this.properties == null) {
            this.properties = new ArrayList<PropertyConfig>();
        }
        return this.properties;
    }
}
