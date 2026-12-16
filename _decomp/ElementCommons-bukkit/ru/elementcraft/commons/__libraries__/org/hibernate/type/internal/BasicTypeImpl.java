// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AdjustableBasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AbstractSingleColumnStandardBasicType;

public class BasicTypeImpl<J> extends AbstractSingleColumnStandardBasicType<J> implements AdjustableBasicType<J>
{
    public static final String EXTERNALIZED_PREFIX = "basicType";
    public static final String[] NO_REG_KEYS;
    private static int count;
    private final String name;
    
    public BasicTypeImpl(final JavaType<J> jtd, final JdbcType std) {
        super(std, jtd);
        this.name = String.format(Locale.ROOT, "%s@%s(%s,%s)", "basicType", ++BasicTypeImpl.count, jtd.getJavaTypeClass().getName(), std.getDefaultSqlTypeCode());
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return BasicTypeImpl.NO_REG_KEYS;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    static {
        NO_REG_KEYS = ArrayHelper.EMPTY_STRING_ARRAY;
    }
}
