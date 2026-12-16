// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

public class BasicTypeRegistration
{
    private final BasicType<?> basicType;
    private final String[] registrationKeys;
    
    public BasicTypeRegistration(final BasicType<?> basicType) {
        this(basicType, basicType.getRegistrationKeys());
    }
    
    public BasicTypeRegistration(final BasicType<?> basicType, final String[] registrationKeys) {
        this.basicType = basicType;
        this.registrationKeys = registrationKeys;
    }
    
    public BasicTypeRegistration(final UserType<?> type, final String[] keys, final TypeConfiguration typeConfiguration) {
        this(new CustomType<Object>(type, keys, typeConfiguration), keys);
    }
    
    public BasicType<?> getBasicType() {
        return this.basicType;
    }
    
    public String[] getRegistrationKeys() {
        return this.registrationKeys;
    }
}
