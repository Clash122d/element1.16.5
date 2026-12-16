// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.VoidType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface DatabaseField {
    public static final String DEFAULT_STRING = "__ormlite__ no default value string was specified";
    public static final int DEFAULT_MAX_FOREIGN_AUTO_REFRESH_LEVEL = 2;
    
    String columnName() default "";
    
    DataType dataType() default DataType.UNKNOWN;
    
    String defaultValue() default "__ormlite__ no default value string was specified";
    
    int width() default 0;
    
    boolean canBeNull() default true;
    
    boolean id() default false;
    
    boolean generatedId() default false;
    
    String generatedIdSequence() default "";
    
    boolean foreign() default false;
    
    boolean useGetSet() default false;
    
    String unknownEnumName() default "";
    
    boolean throwIfNull() default false;
    
    boolean persisted() default true;
    
    String format() default "";
    
    boolean unique() default false;
    
    boolean uniqueCombo() default false;
    
    boolean index() default false;
    
    boolean uniqueIndex() default false;
    
    String indexName() default "";
    
    String uniqueIndexName() default "";
    
    boolean foreignAutoRefresh() default false;
    
    int maxForeignAutoRefreshLevel() default 2;
    
    Class<? extends DataPersister> persisterClass() default VoidType.class;
    
    boolean allowGeneratedIdInsert() default false;
    
    String columnDefinition() default "";
    
    boolean foreignAutoCreate() default false;
    
    boolean version() default false;
    
    String foreignColumnName() default "";
    
    boolean readOnly() default false;
    
    String fullColumnDefinition() default "";
}
