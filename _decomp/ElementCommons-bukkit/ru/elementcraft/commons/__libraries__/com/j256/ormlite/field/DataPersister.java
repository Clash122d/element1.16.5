// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import java.sql.SQLException;
import java.lang.reflect.Field;

public interface DataPersister extends FieldConverter
{
    Class<?>[] getAssociatedClasses();
    
    String[] getAssociatedClassNames();
    
    Object convertIdNumber(final Number p0);
    
    boolean isValidGeneratedType();
    
    boolean isValidForField(final Field p0);
    
    Class<?> getPrimaryClass();
    
    boolean isEscapedDefaultValue();
    
    boolean isEscapedValue();
    
    boolean isPrimitive();
    
    boolean isComparable();
    
    boolean isAppropriateId();
    
    boolean isArgumentHolderRequired();
    
    boolean isSelfGeneratedId();
    
    Object generateId();
    
    int getDefaultWidth();
    
    boolean dataIsEqual(final Object p0, final Object p1);
    
    boolean isValidForVersion();
    
    Object moveToNextValue(final Object p0) throws SQLException;
    
    String getSqlOtherType();
}
