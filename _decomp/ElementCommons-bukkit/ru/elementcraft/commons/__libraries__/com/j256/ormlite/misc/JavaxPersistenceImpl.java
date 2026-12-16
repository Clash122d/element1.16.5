// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import javax.persistence.Table;
import javax.persistence.Entity;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersisterManager;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataType;
import javax.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ForeignCollection;
import java.util.Collection;
import javax.persistence.FetchType;
import javax.persistence.Version;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Basic;
import javax.persistence.Column;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseFieldConfig;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

public class JavaxPersistenceImpl implements JavaxPersistenceConfigurer
{
    @Override
    public DatabaseFieldConfig createFieldConfig(final DatabaseType databaseType, final Field field) {
        final Column columnAnnotation = field.getAnnotation(Column.class);
        final Basic basicAnnotation = field.getAnnotation(Basic.class);
        final Id idAnnotation = field.getAnnotation(Id.class);
        final GeneratedValue generatedValueAnnotation = field.getAnnotation(GeneratedValue.class);
        final OneToOne oneToOneAnnotation = field.getAnnotation(OneToOne.class);
        final OneToMany oneToManyAnnotation = field.getAnnotation(OneToMany.class);
        final ManyToOne manyToOneAnnotation = field.getAnnotation(ManyToOne.class);
        final JoinColumn joinColumnAnnotation = field.getAnnotation(JoinColumn.class);
        final Enumerated enumeratedAnnotation = field.getAnnotation(Enumerated.class);
        final Version versionAnnotation = field.getAnnotation(Version.class);
        if (columnAnnotation == null && basicAnnotation == null && idAnnotation == null && oneToOneAnnotation == null && oneToManyAnnotation == null && manyToOneAnnotation == null && enumeratedAnnotation == null && versionAnnotation == null) {
            return null;
        }
        final DatabaseFieldConfig config = new DatabaseFieldConfig();
        config.setJavaxEntity(true);
        String fieldName = field.getName();
        if (databaseType.isEntityNamesMustBeUpCase()) {
            fieldName = databaseType.upCaseEntityName(fieldName);
        }
        config.setFieldName(fieldName);
        if (columnAnnotation != null) {
            if (this.stringNotEmpty(columnAnnotation.name())) {
                config.setColumnName(columnAnnotation.name());
            }
            if (this.stringNotEmpty(columnAnnotation.columnDefinition())) {
                config.setColumnDefinition(columnAnnotation.columnDefinition());
            }
            config.setWidth(columnAnnotation.length());
            config.setCanBeNull(columnAnnotation.nullable());
            config.setUnique(columnAnnotation.unique());
        }
        if (basicAnnotation != null) {
            config.setCanBeNull(basicAnnotation.optional());
        }
        if (idAnnotation != null) {
            if (generatedValueAnnotation == null) {
                config.setId(true);
            }
            else {
                config.setGeneratedId(true);
            }
        }
        if (oneToManyAnnotation != null) {
            config.setForeignCollection(true);
            final String mappedBy = oneToManyAnnotation.mappedBy();
            if (this.stringNotEmpty(mappedBy)) {
                config.setForeignCollectionForeignFieldName(mappedBy);
            }
            final FetchType fetchType = oneToManyAnnotation.fetch();
            if (fetchType == FetchType.EAGER) {
                config.setForeignCollectionEager(true);
            }
        }
        else if (oneToOneAnnotation != null || manyToOneAnnotation != null) {
            if (Collection.class.isAssignableFrom(field.getType()) || ForeignCollection.class.isAssignableFrom(field.getType())) {
                config.setForeignCollection(true);
                if (joinColumnAnnotation != null && this.stringNotEmpty(joinColumnAnnotation.name())) {
                    config.setForeignCollectionColumnName(joinColumnAnnotation.name());
                }
                if (manyToOneAnnotation != null) {
                    final FetchType fetchType2 = manyToOneAnnotation.fetch();
                    if (fetchType2 != null && fetchType2 == FetchType.EAGER) {
                        config.setForeignCollectionEager(true);
                    }
                }
            }
            else {
                config.setForeign(true);
                if (joinColumnAnnotation != null) {
                    if (this.stringNotEmpty(joinColumnAnnotation.name())) {
                        config.setColumnName(joinColumnAnnotation.name());
                    }
                    config.setCanBeNull(joinColumnAnnotation.nullable());
                    config.setUnique(joinColumnAnnotation.unique());
                }
            }
        }
        if (enumeratedAnnotation != null) {
            final EnumType enumType = enumeratedAnnotation.value();
            if (enumType != null && enumType == EnumType.STRING) {
                config.setDataType(DataType.ENUM_STRING);
            }
            else {
                config.setDataType(DataType.ENUM_INTEGER);
            }
        }
        if (versionAnnotation != null) {
            config.setVersion(true);
        }
        if (config.getDataPersister() == null) {
            config.setDataPersister(DataPersisterManager.lookupForField(field));
        }
        config.setUseGetSet(DatabaseFieldConfig.findGetMethod(field, databaseType, false) != null && DatabaseFieldConfig.findSetMethod(field, databaseType, false) != null);
        return config;
    }
    
    @Override
    public String getEntityName(final Class<?> clazz) {
        final Entity entityAnnotation = clazz.getAnnotation(Entity.class);
        final Table tableAnnotation = clazz.getAnnotation(Table.class);
        if (entityAnnotation != null && this.stringNotEmpty(entityAnnotation.name())) {
            return entityAnnotation.name();
        }
        if (tableAnnotation != null && this.stringNotEmpty(tableAnnotation.name())) {
            return tableAnnotation.name();
        }
        return null;
    }
    
    private boolean stringNotEmpty(final String value) {
        return value != null && value.length() > 0;
    }
}
