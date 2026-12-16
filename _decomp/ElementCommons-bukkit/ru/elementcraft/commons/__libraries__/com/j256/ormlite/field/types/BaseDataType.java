// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.sql.SQLException;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.BaseFieldConverter;

public abstract class BaseDataType extends BaseFieldConverter implements DataPersister
{
    private static final Class<?>[] NO_CLASSES;
    private final SqlType sqlType;
    private final Class<?>[] classes;
    
    public BaseDataType(final SqlType sqlType, final Class<?>[] classes) {
        this.sqlType = sqlType;
        this.classes = classes;
    }
    
    public BaseDataType(final SqlType sqlType) {
        this.sqlType = sqlType;
        this.classes = BaseDataType.NO_CLASSES;
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        if (this.classes.length == 0) {
            return true;
        }
        for (final Class<?> clazz : this.classes) {
            if (clazz.isAssignableFrom(field.getType())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        if (this.classes.length == 0) {
            return null;
        }
        return this.classes[0];
    }
    
    @Override
    public SqlType getSqlType() {
        return this.sqlType;
    }
    
    @Override
    public Class<?>[] getAssociatedClasses() {
        return this.classes;
    }
    
    @Override
    public String[] getAssociatedClassNames() {
        return null;
    }
    
    @Override
    public Object convertIdNumber(final Number number) {
        return null;
    }
    
    @Override
    public boolean isValidGeneratedType() {
        return false;
    }
    
    @Override
    public boolean isEscapedDefaultValue() {
        return this.isEscapedValue();
    }
    
    @Override
    public boolean isEscapedValue() {
        return true;
    }
    
    @Override
    public boolean isPrimitive() {
        return false;
    }
    
    @Override
    public boolean isComparable() {
        return true;
    }
    
    @Override
    public boolean isAppropriateId() {
        return true;
    }
    
    @Override
    public boolean isArgumentHolderRequired() {
        return false;
    }
    
    @Override
    public boolean isSelfGeneratedId() {
        return false;
    }
    
    @Override
    public Object generateId() {
        throw new IllegalStateException("Should not have tried to generate this type");
    }
    
    @Override
    public int getDefaultWidth() {
        return 0;
    }
    
    @Override
    public boolean dataIsEqual(final Object fieldObj1, final Object fieldObj2) {
        if (fieldObj1 == null) {
            return fieldObj2 == null;
        }
        return fieldObj2 != null && fieldObj1.equals(fieldObj2);
    }
    
    @Override
    public boolean isValidForVersion() {
        return false;
    }
    
    @Override
    public Object moveToNextValue(final Object currentValue) throws SQLException {
        return null;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) throws SQLException {
        return this.sqlArgToJava(fieldType, this.parseDefaultString(fieldType, stringValue), columnPos);
    }
    
    @Override
    public String getSqlOtherType() {
        return null;
    }
    
    static {
        NO_CLASSES = new Class[0];
    }
}
