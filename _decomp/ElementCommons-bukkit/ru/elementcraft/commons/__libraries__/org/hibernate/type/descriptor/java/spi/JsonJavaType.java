// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class JsonJavaType<T> extends FormatMapperBasedJavaType<T>
{
    public JsonJavaType(final Type type, final MutabilityPlan<T> mutabilityPlan, final TypeConfiguration typeConfiguration) {
        super(type, mutabilityPlan, typeConfiguration);
    }
    
    @Override
    protected FormatMapper getFormatMapper(final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getSessionFactory().getFastSessionServices().getJsonFormatMapper();
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(3001);
    }
    
    @Override
    public String toString() {
        return "JsonJavaType(" + this.getTypeName();
    }
}
