// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractClassJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NullJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class BottomType extends AbstractSingleColumnStandardBasicType<Void>
{
    public static final BottomType INSTANCE;
    
    private BottomType() {
        super(NullJdbcType.INSTANCE, new AbstractClassJavaType<Void>(Void.class) {
            @Override
            public <X> X unwrap(final Void value, final Class<X> type, final WrapperOptions options) {
                return null;
            }
            
            @Override
            public <X> Void wrap(final X value, final WrapperOptions options) {
                return null;
            }
        });
    }
    
    @Override
    public String getName() {
        return "NULL";
    }
    
    static {
        INSTANCE = new BottomType();
    }
}
