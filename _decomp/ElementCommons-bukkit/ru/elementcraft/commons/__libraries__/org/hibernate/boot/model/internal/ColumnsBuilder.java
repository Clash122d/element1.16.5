// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapsId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinColumnsOrFormulas;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinColumnOrFormula;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinFormula;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Any;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Columns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FractionalSeconds;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;

class ColumnsBuilder
{
    private final PropertyHolder propertyHolder;
    private final Nullability nullability;
    private final XProperty property;
    private final PropertyData inferredData;
    private final EntityBinder entityBinder;
    private final MetadataBuildingContext buildingContext;
    private AnnotatedColumns columns;
    private AnnotatedJoinColumns joinColumns;
    
    public ColumnsBuilder(final PropertyHolder propertyHolder, final Nullability nullability, final XProperty property, final PropertyData inferredData, final EntityBinder entityBinder, final MetadataBuildingContext buildingContext) {
        this.propertyHolder = propertyHolder;
        this.nullability = nullability;
        this.property = property;
        this.inferredData = inferredData;
        this.entityBinder = entityBinder;
        this.buildingContext = buildingContext;
    }
    
    public AnnotatedColumns getColumns() {
        return this.columns;
    }
    
    public AnnotatedJoinColumns getJoinColumns() {
        return this.joinColumns;
    }
    
    public ColumnsBuilder extractMetadata() {
        this.columns = null;
        this.joinColumns = this.buildExplicitJoinColumns(this.property, this.inferredData);
        if (this.property.isAnnotationPresent(Column.class)) {
            this.columns = AnnotatedColumn.buildColumnFromAnnotation(this.property.getAnnotation(Column.class), this.property.getAnnotation(FractionalSeconds.class), this.nullability, this.propertyHolder, this.inferredData, this.entityBinder.getSecondaryTables(), this.buildingContext);
        }
        else if (this.property.isAnnotationPresent(Formula.class)) {
            this.columns = AnnotatedColumn.buildFormulaFromAnnotation(BinderHelper.getOverridableAnnotation(this.property, Formula.class, this.buildingContext), this.nullability, this.propertyHolder, this.inferredData, this.entityBinder.getSecondaryTables(), this.buildingContext);
        }
        else if (this.property.isAnnotationPresent(Columns.class)) {
            this.columns = AnnotatedColumn.buildColumnsFromAnnotations(this.property.getAnnotation(Columns.class).columns(), null, this.nullability, this.propertyHolder, this.inferredData, this.entityBinder.getSecondaryTables(), this.buildingContext);
        }
        if (this.joinColumns == null && (this.property.isAnnotationPresent(ManyToOne.class) || this.property.isAnnotationPresent(OneToOne.class))) {
            this.joinColumns = this.buildDefaultJoinColumnsForToOne(this.property, this.inferredData);
        }
        else if (this.joinColumns == null && (this.property.isAnnotationPresent(OneToMany.class) || this.property.isAnnotationPresent(ElementCollection.class))) {
            final OneToMany oneToMany = this.property.getAnnotation(OneToMany.class);
            this.joinColumns = AnnotatedJoinColumns.buildJoinColumns(null, (oneToMany == null) ? null : StringHelper.nullIfEmpty(oneToMany.mappedBy()), this.entityBinder.getSecondaryTables(), this.propertyHolder, this.inferredData, this.buildingContext);
        }
        else if (this.joinColumns == null && this.property.isAnnotationPresent(Any.class)) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(this.propertyHolder, this.inferredData) + "' is annotated '@Any' and must declare at least one '@JoinColumn'");
        }
        if (this.columns == null && !this.property.isAnnotationPresent(ManyToMany.class)) {
            this.columns = AnnotatedColumn.buildColumnFromNoAnnotation(this.property.getAnnotation(FractionalSeconds.class), this.nullability, this.propertyHolder, this.inferredData, this.entityBinder.getSecondaryTables(), this.buildingContext);
        }
        if (this.nullability == Nullability.FORCED_NOT_NULL) {
            for (final AnnotatedColumn column : this.columns.getColumns()) {
                column.forceNotNull();
            }
        }
        return this;
    }
    
    private AnnotatedJoinColumns buildDefaultJoinColumnsForToOne(final XProperty property, final PropertyData inferredData) {
        final JoinTable joinTableAnn = this.propertyHolder.getJoinTable(property);
        if (joinTableAnn != null) {
            return AnnotatedJoinColumns.buildJoinColumns(joinTableAnn.inverseJoinColumns(), null, this.entityBinder.getSecondaryTables(), this.propertyHolder, inferredData, this.buildingContext);
        }
        final OneToOne oneToOneAnn = property.getAnnotation(OneToOne.class);
        return AnnotatedJoinColumns.buildJoinColumns(null, (oneToOneAnn == null) ? null : StringHelper.nullIfEmpty(oneToOneAnn.mappedBy()), this.entityBinder.getSecondaryTables(), this.propertyHolder, inferredData, this.buildingContext);
    }
    
    private AnnotatedJoinColumns buildExplicitJoinColumns(final XProperty property, final PropertyData inferredData) {
        final JoinColumn[] joinColumnAnnotations = this.getJoinColumnAnnotations(property, inferredData);
        if (joinColumnAnnotations != null) {
            return AnnotatedJoinColumns.buildJoinColumns(joinColumnAnnotations, null, this.entityBinder.getSecondaryTables(), this.propertyHolder, inferredData, this.buildingContext);
        }
        final JoinColumnOrFormula[] joinColumnOrFormulaAnnotations = this.joinColumnOrFormulaAnnotations(property, inferredData);
        if (joinColumnOrFormulaAnnotations != null) {
            return AnnotatedJoinColumns.buildJoinColumnsOrFormulas(joinColumnOrFormulaAnnotations, null, this.entityBinder.getSecondaryTables(), this.propertyHolder, inferredData, this.buildingContext);
        }
        if (property.isAnnotationPresent(JoinFormula.class)) {
            final JoinFormula joinFormula = BinderHelper.getOverridableAnnotation(property, JoinFormula.class, this.buildingContext);
            return AnnotatedJoinColumns.buildJoinColumnsWithFormula(joinFormula, this.entityBinder.getSecondaryTables(), this.propertyHolder, inferredData, this.buildingContext);
        }
        return null;
    }
    
    private JoinColumnOrFormula[] joinColumnOrFormulaAnnotations(final XProperty property, final PropertyData inferredData) {
        if (property.isAnnotationPresent(JoinColumnOrFormula.class)) {
            return new JoinColumnOrFormula[] { property.getAnnotation(JoinColumnOrFormula.class) };
        }
        if (!property.isAnnotationPresent(JoinColumnsOrFormulas.class)) {
            return null;
        }
        final JoinColumnsOrFormulas joinColumnsOrFormulas = property.getAnnotation(JoinColumnsOrFormulas.class);
        final JoinColumnOrFormula[] joinColumnOrFormula = joinColumnsOrFormulas.value();
        if (joinColumnOrFormula.length == 0) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(this.propertyHolder, inferredData) + "' has an empty '@JoinColumnsOrFormulas' annotation");
        }
        return joinColumnOrFormula;
    }
    
    private JoinColumn[] getJoinColumnAnnotations(final XProperty property, final PropertyData inferredData) {
        if (property.isAnnotationPresent(JoinColumn.class)) {
            return new JoinColumn[] { property.getAnnotation(JoinColumn.class) };
        }
        if (property.isAnnotationPresent(JoinColumns.class)) {
            final JoinColumns joinColumns = property.getAnnotation(JoinColumns.class);
            final JoinColumn[] joinColumn = joinColumns.value();
            if (joinColumn.length == 0) {
                throw new AnnotationException("Property '" + BinderHelper.getPath(this.propertyHolder, inferredData) + "' has an empty '@JoinColumns' annotation");
            }
            return joinColumn;
        }
        else {
            if (!property.isAnnotationPresent(MapsId.class)) {
                return null;
            }
            if (property.isAnnotationPresent(PrimaryKeyJoinColumn.class)) {
                final PrimaryKeyJoinColumn column = property.getAnnotation(PrimaryKeyJoinColumn.class);
                return new JoinColumn[] { new JoinColumnAdapter(column) };
            }
            if (!property.isAnnotationPresent(PrimaryKeyJoinColumns.class)) {
                return null;
            }
            final PrimaryKeyJoinColumns primaryKeyJoinColumns = property.getAnnotation(PrimaryKeyJoinColumns.class);
            final JoinColumn[] joinColumns2 = new JoinColumn[primaryKeyJoinColumns.value().length];
            final PrimaryKeyJoinColumn[] columns = primaryKeyJoinColumns.value();
            if (columns.length == 0) {
                throw new AnnotationException("Property '" + BinderHelper.getPath(this.propertyHolder, inferredData) + "' has an empty '@PrimaryKeyJoinColumns' annotation");
            }
            for (int i = 0; i < columns.length; ++i) {
                joinColumns2[i] = new JoinColumnAdapter(columns[i]);
            }
            return joinColumns2;
        }
    }
    
    AnnotatedColumns overrideColumnFromMapperOrMapsIdProperty(final boolean isId) {
        final PropertyData override = BinderHelper.getPropertyOverriddenByMapperOrMapsId(isId, this.propertyHolder, this.property.getName(), this.buildingContext);
        if (override != null) {
            final AnnotatedJoinColumns joinColumns = this.buildExplicitJoinColumns(override.getProperty(), override);
            return (joinColumns == null) ? this.buildDefaultJoinColumnsForToOne(override.getProperty(), override) : joinColumns;
        }
        return this.columns;
    }
    
    private static final class JoinColumnAdapter implements JoinColumn
    {
        private final PrimaryKeyJoinColumn column;
        
        public JoinColumnAdapter(final PrimaryKeyJoinColumn column) {
            this.column = column;
        }
        
        @Override
        public String name() {
            return this.column.name();
        }
        
        @Override
        public String referencedColumnName() {
            return this.column.referencedColumnName();
        }
        
        @Override
        public boolean unique() {
            return false;
        }
        
        @Override
        public boolean nullable() {
            return false;
        }
        
        @Override
        public boolean insertable() {
            return false;
        }
        
        @Override
        public boolean updatable() {
            return false;
        }
        
        @Override
        public String columnDefinition() {
            return this.column.columnDefinition();
        }
        
        @Override
        public String table() {
            return "";
        }
        
        @Override
        public ForeignKey foreignKey() {
            return this.column.foreignKey();
        }
        
        @Override
        public Class<? extends Annotation> annotationType() {
            return JoinColumn.class;
        }
    }
}
