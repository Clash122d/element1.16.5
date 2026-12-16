// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserVersionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.VersionJavaType;

public class UserTypeVersionJavaTypeWrapper<J> extends UserTypeJavaTypeWrapper<J> implements VersionJavaType<J>
{
    public UserTypeVersionJavaTypeWrapper(final UserVersionType<J> userType) {
        super(userType);
    }
    
    @Override
    public J seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return ((UserVersionType)this.userType).seed(session);
    }
    
    @Override
    public J next(final J current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return ((UserVersionType)this.userType).next(current, session);
    }
}
