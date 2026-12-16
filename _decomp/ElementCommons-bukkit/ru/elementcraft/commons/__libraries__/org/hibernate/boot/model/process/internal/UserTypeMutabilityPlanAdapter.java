// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;

public class UserTypeMutabilityPlanAdapter<T> implements MutabilityPlan<T>
{
    private final UserType<T> userType;
    
    public UserTypeMutabilityPlanAdapter(final UserType<T> userType) {
        this.userType = userType;
    }
    
    @Override
    public boolean isMutable() {
        return this.userType.isMutable();
    }
    
    @Override
    public T deepCopy(final T value) {
        return this.userType.deepCopy(value);
    }
    
    @Override
    public Serializable disassemble(final T value, final SharedSessionContract session) {
        return this.userType.disassemble(value);
    }
    
    @Override
    public T assemble(final Serializable cached, final SharedSessionContract session) {
        return this.userType.assemble(cached, null);
    }
}
