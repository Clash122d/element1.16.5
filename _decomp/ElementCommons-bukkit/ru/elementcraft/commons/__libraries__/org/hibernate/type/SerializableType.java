// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.SerializableJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarbinaryJdbcType;
import java.io.Serializable;

public class SerializableType<T extends Serializable> extends AbstractSingleColumnStandardBasicType<T>
{
    public static final SerializableType<Serializable> INSTANCE;
    private final Class<T> serializableClass;
    
    public SerializableType(final Class<T> serializableClass) {
        super(VarbinaryJdbcType.INSTANCE, new SerializableJavaType(serializableClass));
        this.serializableClass = serializableClass;
    }
    
    public SerializableType(final JavaType<T> jtd) {
        super(VarbinaryJdbcType.INSTANCE, jtd);
        this.serializableClass = jtd.getJavaTypeClass();
    }
    
    @Override
    public String getName() {
        return (this.serializableClass == Serializable.class) ? "serializable" : this.serializableClass.getName();
    }
    
    static {
        INSTANCE = new SerializableType<Serializable>(Serializable.class);
    }
}
