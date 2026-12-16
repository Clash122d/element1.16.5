// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.lang.reflect.Type;

public interface DynamicParameterizedType extends ParameterizedType
{
    public static final String PARAMETER_TYPE = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType";
    public static final String IS_DYNAMIC = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.dynamic";
    public static final String RETURNED_CLASS = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.returnedClass";
    public static final String IS_PRIMARY_KEY = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.primaryKey";
    public static final String ENTITY = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.entityClass";
    public static final String PROPERTY = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.propertyName";
    public static final String ACCESS_TYPE = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.accessType";
    public static final String XPROPERTY = "ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.xproperty";
    
    public interface ParameterType
    {
        Class<?> getReturnedClass();
        
        @Incubating
        default Type getReturnedJavaType() {
            return this.getReturnedClass();
        }
        
        Annotation[] getAnnotationsMethod();
        
        String getCatalog();
        
        String getSchema();
        
        String getTable();
        
        boolean isPrimaryKey();
        
        String[] getColumns();
        
        Long[] getColumnLengths();
    }
}
