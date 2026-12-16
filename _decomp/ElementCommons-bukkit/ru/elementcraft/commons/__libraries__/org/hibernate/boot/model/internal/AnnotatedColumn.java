// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnTransformers;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Check;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Checks;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GeneratedColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnDefault;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FractionalSeconds;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitBasicColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class AnnotatedColumn
{
    private static final CoreMessageLogger LOG;
    private Column mappingColumn;
    private boolean insertable;
    private boolean updatable;
    private String explicitTableName;
    private boolean isImplicit;
    public String sqlType;
    private Long length;
    private Integer precision;
    private Integer scale;
    private Integer temporalPrecision;
    private Integer arrayLength;
    private String logicalColumnName;
    private boolean unique;
    private boolean nullable;
    private String formulaString;
    private Formula formula;
    private String readExpression;
    private String writeExpression;
    private String defaultValue;
    private String generatedAs;
    private final List<CheckConstraint> checkConstraints;
    private AnnotatedColumns parent;
    
    public AnnotatedColumns getParent() {
        return this.parent;
    }
    
    public void setParent(final AnnotatedColumns parent) {
        parent.addColumn(this);
        this.parent = parent;
    }
    
    public String getLogicalColumnName() {
        return this.logicalColumnName;
    }
    
    public String getSqlType() {
        return this.sqlType;
    }
    
    public Long getLength() {
        return this.length;
    }
    
    public Integer getPrecision() {
        return this.precision;
    }
    
    public Integer getScale() {
        return this.scale;
    }
    
    public Integer getArrayLength() {
        return this.arrayLength;
    }
    
    public void setArrayLength(final Integer arrayLength) {
        this.arrayLength = arrayLength;
    }
    
    public boolean isUnique() {
        return this.unique;
    }
    
    public boolean isFormula() {
        return StringHelper.isNotEmpty(this.formulaString);
    }
    
    public String getExplicitTableName() {
        return this.explicitTableName;
    }
    
    public void setExplicitTableName(final String explicitTableName) {
        this.explicitTableName = ("``".equals(explicitTableName) ? "" : explicitTableName);
    }
    
    public void setFormula(final String formula) {
        this.formulaString = formula;
    }
    
    public boolean isImplicit() {
        return this.isImplicit;
    }
    
    public void setInsertable(final boolean insertable) {
        this.insertable = insertable;
    }
    
    public void setUpdatable(final boolean updatable) {
        this.updatable = updatable;
    }
    
    public void setImplicit(final boolean implicit) {
        this.isImplicit = implicit;
    }
    
    public void setSqlType(final String sqlType) {
        this.sqlType = sqlType;
    }
    
    public void setLength(final Long length) {
        this.length = length;
    }
    
    public void setPrecision(final Integer precision) {
        this.precision = precision;
    }
    
    public void setScale(final Integer scale) {
        this.scale = scale;
    }
    
    public void setTemporalPrecision(final Integer temporalPrecision) {
        this.temporalPrecision = temporalPrecision;
    }
    
    public void setLogicalColumnName(final String logicalColumnName) {
        this.logicalColumnName = logicalColumnName;
    }
    
    public void setUnique(final boolean unique) {
        this.unique = unique;
    }
    
    public boolean isNullable() {
        return this.isFormula() || this.mappingColumn.isNullable();
    }
    
    public String getDefaultValue() {
        return this.defaultValue;
    }
    
    public void setDefaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    public void addCheckConstraint(final String name, final String constraint) {
        this.checkConstraints.add(new CheckConstraint(name, constraint));
    }
    
    public String getGeneratedAs() {
        return this.generatedAs;
    }
    
    private void setGeneratedAs(final String as) {
        this.generatedAs = as;
    }
    
    public AnnotatedColumn() {
        this.insertable = true;
        this.updatable = true;
        this.nullable = true;
        this.checkConstraints = new ArrayList<CheckConstraint>();
    }
    
    public void bind() {
        if (StringHelper.isNotEmpty(this.formulaString)) {
            AnnotatedColumn.LOG.debugf("Binding formula %s", this.formulaString);
            (this.formula = new Formula()).setFormula(this.formulaString);
        }
        else {
            this.initMappingColumn(this.logicalColumnName, this.getParent().getPropertyName(), this.length, this.precision, this.scale, this.temporalPrecision, this.arrayLength, this.nullable, this.sqlType, this.unique, true);
            if (this.defaultValue != null) {
                this.mappingColumn.setDefaultValue(this.defaultValue);
            }
            for (final CheckConstraint constraint : this.checkConstraints) {
                this.mappingColumn.addCheckConstraint(constraint);
            }
            if (this.generatedAs != null) {
                this.mappingColumn.setGeneratedAs(this.generatedAs);
            }
            if (AnnotatedColumn.LOG.isDebugEnabled()) {
                AnnotatedColumn.LOG.debugf("Binding column: %s", this.toString());
            }
        }
    }
    
    protected void initMappingColumn(final String columnName, final String propertyName, final Long length, final Integer precision, final Integer scale, final Integer temporalPrecision, final Integer arrayLength, final boolean nullable, final String sqlType, final boolean unique, final boolean applyNamingStrategy) {
        if (StringHelper.isNotEmpty(this.formulaString)) {
            (this.formula = new Formula()).setFormula(this.formulaString);
        }
        else {
            (this.mappingColumn = new Column()).setExplicit(!this.isImplicit);
            this.redefineColumnName(columnName, propertyName, applyNamingStrategy);
            this.mappingColumn.setLength(length);
            if (precision != null && precision > 0) {
                this.mappingColumn.setPrecision(precision);
                this.mappingColumn.setScale(scale);
            }
            if (temporalPrecision != null) {
                this.mappingColumn.setTemporalPrecision(temporalPrecision);
            }
            this.mappingColumn.setArrayLength(arrayLength);
            this.mappingColumn.setNullable(nullable);
            this.mappingColumn.setSqlType(sqlType);
            if (unique) {
                this.getParent().getTable().createUniqueKey(this.mappingColumn, this.getBuildingContext());
            }
            for (final CheckConstraint constraint : this.checkConstraints) {
                this.mappingColumn.addCheckConstraint(constraint);
            }
            this.mappingColumn.setDefaultValue(this.defaultValue);
            if (this.writeExpression != null) {
                final int numberOfJdbcParams = StringHelper.count(this.writeExpression, '?');
                if (numberOfJdbcParams != 1) {
                    throw new AnnotationException("Write expression in '@ColumnTransformer' for property '" + propertyName + "' and column '" + this.logicalColumnName + "' must contain exactly one placeholder character ('?')");
                }
            }
            this.mappingColumn.setResolvedCustomRead(this.readExpression);
            this.mappingColumn.setCustomWrite(this.writeExpression);
        }
    }
    
    public boolean isNameDeferred() {
        return this.mappingColumn == null || StringHelper.isEmpty(this.mappingColumn.getName());
    }
    
    public void redefineColumnName(final String columnName, final String propertyName, final boolean applyNamingStrategy) {
        if (StringHelper.isNotEmpty(columnName)) {
            this.mappingColumn.setName(this.processColumnName(columnName, applyNamingStrategy));
        }
        else if (propertyName != null && applyNamingStrategy) {
            this.mappingColumn.setName(this.inferColumnName(propertyName));
        }
    }
    
    private String processColumnName(final String columnName, final boolean applyNamingStrategy) {
        if (applyNamingStrategy) {
            final Database database = this.getBuildingContext().getMetadataCollector().getDatabase();
            return this.getBuildingContext().getBuildingOptions().getPhysicalNamingStrategy().toPhysicalColumnName(database.toIdentifier(columnName), database.getJdbcEnvironment()).render(database.getDialect());
        }
        return this.getBuildingContext().getObjectNameNormalizer().toDatabaseIdentifierText(columnName);
    }
    
    private String inferColumnName(final String propertyName) {
        final Database database = this.getBuildingContext().getMetadataCollector().getDatabase();
        final ObjectNameNormalizer normalizer = this.getBuildingContext().getObjectNameNormalizer();
        final ImplicitNamingStrategy implicitNamingStrategy = this.getBuildingContext().getBuildingOptions().getImplicitNamingStrategy();
        Identifier implicitName = normalizer.normalizeIdentifierQuoting(implicitNamingStrategy.determineBasicColumnName(new ImplicitBasicColumnNameSource() {
            final AttributePath attributePath = AttributePath.parse(propertyName);
            
            @Override
            public AttributePath getAttributePath() {
                return this.attributePath;
            }
            
            @Override
            public boolean isCollectionElement() {
                final PropertyHolder propertyHolder = AnnotatedColumn.this.getParent().getPropertyHolder();
                return !propertyHolder.isComponent() && !propertyHolder.isEntity();
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return AnnotatedColumn.this.getBuildingContext();
            }
        }));
        if (implicitName.getText().contains("_collection&&element_")) {
            implicitName = Identifier.toIdentifier(implicitName.getText().replace("_collection&&element_", "_"), implicitName.isQuoted());
        }
        return this.getBuildingContext().getBuildingOptions().getPhysicalNamingStrategy().toPhysicalColumnName(implicitName, database.getJdbcEnvironment()).render(database.getDialect());
    }
    
    public String getName() {
        return this.mappingColumn.getName();
    }
    
    public Column getMappingColumn() {
        return this.mappingColumn;
    }
    
    public boolean isInsertable() {
        return this.insertable;
    }
    
    public boolean isUpdatable() {
        return this.updatable;
    }
    
    public void setNullable(final boolean nullable) {
        this.nullable = nullable;
        if (this.mappingColumn != null) {
            this.mappingColumn.setNullable(nullable);
        }
    }
    
    protected void setMappingColumn(final Column mappingColumn) {
        this.mappingColumn = mappingColumn;
    }
    
    public void linkWithAggregateValue(final SimpleValue value, final Component component) {
        this.mappingColumn = new AggregateColumn(this.mappingColumn, component);
        this.linkWithValue(value);
    }
    
    public void linkWithValue(final SimpleValue value) {
        if (this.formula != null) {
            value.addFormula(this.formula);
        }
        else {
            final Table table = value.getTable();
            this.getParent().setTable(table);
            this.getMappingColumn().setValue(value);
            value.addColumn(this.getMappingColumn(), this.insertable, this.updatable);
            table.addColumn(this.getMappingColumn());
            this.addColumnBinding(value);
        }
    }
    
    protected void addColumnBinding(final SimpleValue value) {
        final MetadataBuildingContext context = this.getBuildingContext();
        final InFlightMetadataCollector collector = context.getMetadataCollector();
        String logicalColumnName;
        if (StringHelper.isNotEmpty(this.logicalColumnName)) {
            logicalColumnName = this.logicalColumnName;
        }
        else {
            final Identifier implicitName = context.getObjectNameNormalizer().normalizeIdentifierQuoting(context.getBuildingOptions().getImplicitNamingStrategy().determineBasicColumnName(new ImplicitBasicColumnNameSource() {
                @Override
                public AttributePath getAttributePath() {
                    return AttributePath.parse(AnnotatedColumn.this.getParent().getPropertyName());
                }
                
                @Override
                public boolean isCollectionElement() {
                    return false;
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return context;
                }
            }));
            logicalColumnName = implicitName.render(collector.getDatabase().getDialect());
        }
        collector.addColumnNameBinding(value.getTable(), logicalColumnName, this.getMappingColumn());
    }
    
    public void forceNotNull() {
        if (this.mappingColumn == null) {
            throw new CannotForceNonNullableException("Cannot perform #forceNotNull because internal org.hibernate.mapping.Column reference is null: likely a formula");
        }
        this.nullable = false;
        this.mappingColumn.setNullable(false);
    }
    
    public static AnnotatedColumns buildFormulaFromAnnotation(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula formulaAnn, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        return buildColumnOrFormulaFromAnnotation(null, formulaAnn, null, nullability, propertyHolder, inferredData, secondaryTables, context);
    }
    
    public static AnnotatedColumns buildColumnFromNoAnnotation(final FractionalSeconds fractionalSeconds, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        return buildColumnsFromAnnotations(null, fractionalSeconds, nullability, propertyHolder, inferredData, secondaryTables, context);
    }
    
    public static AnnotatedColumns buildColumnFromAnnotation(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column, final FractionalSeconds fractionalSeconds, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        return buildColumnOrFormulaFromAnnotation(column, null, fractionalSeconds, nullability, propertyHolder, inferredData, secondaryTables, context);
    }
    
    public static AnnotatedColumns buildColumnsFromAnnotations(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] columns, final FractionalSeconds fractionalSeconds, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        return buildColumnsOrFormulaFromAnnotation(columns, null, fractionalSeconds, nullability, propertyHolder, inferredData, null, secondaryTables, context);
    }
    
    public static AnnotatedColumns buildColumnsFromAnnotations(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] columns, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final String suffixForDefaultColumnName, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        return buildColumnsOrFormulaFromAnnotation(columns, null, null, nullability, propertyHolder, inferredData, suffixForDefaultColumnName, secondaryTables, context);
    }
    
    public static AnnotatedColumns buildColumnOrFormulaFromAnnotation(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column, final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula formulaAnn, final FractionalSeconds fractionalSeconds, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        return buildColumnsOrFormulaFromAnnotation((ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[])((column == null) ? null : new ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] { column }), formulaAnn, fractionalSeconds, nullability, propertyHolder, inferredData, null, secondaryTables, context);
    }
    
    public static AnnotatedColumns buildColumnsOrFormulaFromAnnotation(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] columns, final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula formulaAnn, final FractionalSeconds fractionalSeconds, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final String suffixForDefaultColumnName, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        if (formulaAnn != null) {
            final AnnotatedColumns parent = new AnnotatedColumns();
            parent.setPropertyHolder(propertyHolder);
            parent.setPropertyName(BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()));
            parent.setBuildingContext(context);
            parent.setJoins(secondaryTables);
            final AnnotatedColumn formulaColumn = new AnnotatedColumn();
            formulaColumn.setFormula(formulaAnn.value());
            formulaColumn.setImplicit(false);
            formulaColumn.setParent(parent);
            formulaColumn.bind();
            return parent;
        }
        final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] actualColumns = overrideColumns(columns, propertyHolder, inferredData);
        if (actualColumns == null) {
            return buildImplicitColumn(fractionalSeconds, inferredData, suffixForDefaultColumnName, secondaryTables, propertyHolder, nullability, context);
        }
        return buildExplicitColumns(propertyHolder, inferredData, suffixForDefaultColumnName, secondaryTables, context, actualColumns, fractionalSeconds);
    }
    
    private static ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] overrideColumns(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] columns, final PropertyHolder propertyHolder, final PropertyData inferredData) {
        final String path = BinderHelper.getPath(propertyHolder, inferredData);
        final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] overriddenCols = propertyHolder.getOverriddenColumn(path);
        if (overriddenCols == null) {
            return columns;
        }
        if (columns != null && overriddenCols.length != columns.length) {
            throw new AnnotationException("Property '" + path + "' specifies " + columns.length + " '@AttributeOverride's but the overridden property has " + overriddenCols.length + " columns (every column must have exactly one '@AttributeOverride')");
        }
        AnnotatedColumn.LOG.debugf("Column(s) overridden for property %s", inferredData.getPropertyName());
        return (ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[])((overriddenCols.length == 0) ? null : overriddenCols);
    }
    
    private static AnnotatedColumns buildExplicitColumns(final PropertyHolder propertyHolder, final PropertyData inferredData, final String suffixForDefaultColumnName, final Map<String, Join> secondaryTables, final MetadataBuildingContext context, final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column[] actualCols, final FractionalSeconds fractionalSeconds) {
        final AnnotatedColumns parent = new AnnotatedColumns();
        parent.setPropertyHolder(propertyHolder);
        parent.setPropertyName(BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()));
        parent.setJoins(secondaryTables);
        parent.setBuildingContext(context);
        for (final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column : actualCols) {
            final Database database = context.getMetadataCollector().getDatabase();
            final String sqlType = getSqlType(context, column);
            final String tableName = getTableName(column, database);
            buildColumn(propertyHolder, inferredData, suffixForDefaultColumnName, parent, actualCols.length, database, column, fractionalSeconds, sqlType, tableName);
        }
        return parent;
    }
    
    private static String getTableName(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column, final Database database) {
        return column.table().isEmpty() ? "" : database.getJdbcEnvironment().getIdentifierHelper().toIdentifier(column.table()).render();
    }
    
    private static String getSqlType(final MetadataBuildingContext context, final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column) {
        return column.columnDefinition().isEmpty() ? null : context.getObjectNameNormalizer().applyGlobalQuoting(column.columnDefinition());
    }
    
    private static AnnotatedColumn buildColumn(final PropertyHolder propertyHolder, final PropertyData inferredData, final String suffixForDefaultColumnName, final AnnotatedColumns parent, final int numberOfColumns, final Database database, final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column, final FractionalSeconds fractionalSeconds, final String sqlType, final String tableName) {
        final String columnName = logicalColumnName(inferredData, suffixForDefaultColumnName, database, column);
        final AnnotatedColumn annotatedColumn = new AnnotatedColumn();
        annotatedColumn.setLogicalColumnName(columnName);
        annotatedColumn.setImplicit(false);
        annotatedColumn.setSqlType(sqlType);
        annotatedColumn.setLength((long)column.length());
        if (fractionalSeconds != null) {
            annotatedColumn.setTemporalPrecision(fractionalSeconds.value());
        }
        else {
            annotatedColumn.setPrecision(column.precision());
        }
        annotatedColumn.setScale(column.scale());
        annotatedColumn.handleArrayLength(inferredData);
        annotatedColumn.setNullable(column.nullable());
        annotatedColumn.setUnique(column.unique());
        annotatedColumn.setInsertable(column.insertable());
        annotatedColumn.setUpdatable(column.updatable());
        annotatedColumn.setExplicitTableName(tableName);
        annotatedColumn.setParent(parent);
        annotatedColumn.applyColumnDefault(inferredData, numberOfColumns);
        annotatedColumn.applyGeneratedAs(inferredData, numberOfColumns);
        annotatedColumn.applyCheckConstraint(inferredData, numberOfColumns);
        annotatedColumn.extractDataFromPropertyData(propertyHolder, inferredData);
        annotatedColumn.bind();
        return annotatedColumn;
    }
    
    private void handleArrayLength(final PropertyData inferredData) {
        if (inferredData.getProperty().isAnnotationPresent(Array.class)) {
            this.setArrayLength(inferredData.getProperty().getAnnotation(Array.class).length());
        }
    }
    
    private static String logicalColumnName(final PropertyData inferredData, final String suffixForDefaultColumnName, final Database database, final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column) {
        final String columnName = getColumnName(database, column);
        return (StringHelper.isEmpty(columnName) && StringHelper.isNotEmpty(suffixForDefaultColumnName)) ? (inferredData.getPropertyName() + suffixForDefaultColumnName) : columnName;
    }
    
    private static String getColumnName(final Database database, final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column column) {
        return column.name().isEmpty() ? null : database.getJdbcEnvironment().getIdentifierHelper().toIdentifier(column.name()).render();
    }
    
    void applyColumnDefault(final PropertyData inferredData, final int length) {
        final XProperty property = inferredData.getProperty();
        if (property != null) {
            final ColumnDefault columnDefault = BinderHelper.getOverridableAnnotation(property, ColumnDefault.class, this.getBuildingContext());
            if (columnDefault != null) {
                if (length != 1) {
                    throw new AnnotationException("'@ColumnDefault' may only be applied to single-column mappings but '" + property.getName() + "' maps to " + length + " columns");
                }
                this.setDefaultValue(columnDefault.value());
            }
        }
        else {
            AnnotatedColumn.LOG.trace("Could not perform @ColumnDefault lookup as 'PropertyData' did not give access to XProperty");
        }
    }
    
    void applyGeneratedAs(final PropertyData inferredData, final int length) {
        final XProperty property = inferredData.getProperty();
        if (property != null) {
            final GeneratedColumn generatedColumn = BinderHelper.getOverridableAnnotation(property, GeneratedColumn.class, this.getBuildingContext());
            if (generatedColumn != null) {
                if (length != 1) {
                    throw new AnnotationException("'@GeneratedColumn' may only be applied to single-column mappings but '" + property.getName() + "' maps to " + length + " columns");
                }
                this.setGeneratedAs(generatedColumn.value());
            }
        }
        else {
            AnnotatedColumn.LOG.trace("Could not perform @GeneratedColumn lookup as 'PropertyData' did not give access to XProperty");
        }
    }
    
    private void applyCheckConstraint(final PropertyData inferredData, final int length) {
        final XProperty property = inferredData.getProperty();
        if (property != null) {
            if (property.isAnnotationPresent(Checks.class)) {
                for (final Check check : property.getAnnotation(Checks.class).value()) {
                    this.addCheckConstraint(check.name().isEmpty() ? null : check.name(), check.constraints());
                }
            }
            else {
                final Check check2 = BinderHelper.getOverridableAnnotation(property, Check.class, this.getBuildingContext());
                if (check2 != null) {
                    if (length != 1) {
                        throw new AnnotationException("'@Check' may only be applied to single-column mappings but '" + property.getName() + "' maps to " + length + " columns (use a table-level '@Check')");
                    }
                    this.addCheckConstraint(check2.name().isEmpty() ? null : check2.name(), check2.constraints());
                }
            }
        }
        else {
            AnnotatedColumn.LOG.trace("Could not perform @Check lookup as 'PropertyData' did not give access to XProperty");
        }
    }
    
    private void extractDataFromPropertyData(final PropertyHolder propertyHolder, final PropertyData inferredData) {
        if (inferredData != null) {
            final XProperty property = inferredData.getProperty();
            if (property != null) {
                if (propertyHolder.isComponent()) {
                    this.processColumnTransformerExpressions(propertyHolder.getOverriddenColumnTransformer(this.logicalColumnName));
                }
                this.processColumnTransformerExpressions(property.getAnnotation(ColumnTransformer.class));
                final ColumnTransformers annotations = property.getAnnotation(ColumnTransformers.class);
                if (annotations != null) {
                    for (final ColumnTransformer annotation : annotations.value()) {
                        this.processColumnTransformerExpressions(annotation);
                    }
                }
            }
        }
    }
    
    private void processColumnTransformerExpressions(final ColumnTransformer annotation) {
        if (annotation != null && (StringHelper.isEmpty(annotation.forColumn()) || annotation.forColumn().equals((this.logicalColumnName != null) ? this.logicalColumnName : ""))) {
            this.readExpression = StringHelper.nullIfEmpty(annotation.read());
            this.writeExpression = StringHelper.nullIfEmpty(annotation.write());
        }
    }
    
    private static AnnotatedColumns buildImplicitColumn(final FractionalSeconds fractionalSeconds, final PropertyData inferredData, final String suffixForDefaultColumnName, final Map<String, Join> secondaryTables, final PropertyHolder propertyHolder, final Nullability nullability, final MetadataBuildingContext context) {
        final AnnotatedColumns columns = new AnnotatedColumns();
        columns.setPropertyHolder(propertyHolder);
        columns.setPropertyName(BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()));
        columns.setBuildingContext(context);
        columns.setJoins(secondaryTables);
        columns.setPropertyHolder(propertyHolder);
        final AnnotatedColumn column = new AnnotatedColumn();
        if (nullability != Nullability.FORCED_NULL && !PropertyBinder.isOptional(inferredData.getProperty(), propertyHolder)) {
            column.setNullable(false);
        }
        final String propertyName = inferredData.getPropertyName();
        final boolean implicit = StringHelper.isEmpty(suffixForDefaultColumnName);
        if (!implicit) {
            column.setLogicalColumnName(propertyName + suffixForDefaultColumnName);
        }
        column.setImplicit(implicit);
        column.setParent(columns);
        column.applyColumnDefault(inferredData, 1);
        column.applyGeneratedAs(inferredData, 1);
        column.applyCheckConstraint(inferredData, 1);
        column.extractDataFromPropertyData(propertyHolder, inferredData);
        column.handleArrayLength(inferredData);
        if (fractionalSeconds != null) {
            column.setTemporalPrecision(fractionalSeconds.value());
        }
        column.bind();
        return columns;
    }
    
    public void addIndex(final Index index, final boolean inSecondPass) {
        if (index != null) {
            this.addIndex(index.name(), inSecondPass);
        }
    }
    
    void addIndex(final String indexName, final boolean inSecondPass) {
        final IndexOrUniqueKeySecondPass secondPass = new IndexOrUniqueKeySecondPass(indexName, this, this.getBuildingContext(), false);
        if (inSecondPass) {
            secondPass.doSecondPass(this.getBuildingContext().getMetadataCollector().getEntityBindingMap());
        }
        else {
            this.getBuildingContext().getMetadataCollector().addSecondPass(secondPass);
        }
    }
    
    void addUniqueKey(final String uniqueKeyName, final boolean inSecondPass) {
        final IndexOrUniqueKeySecondPass secondPass = new IndexOrUniqueKeySecondPass(uniqueKeyName, this, this.getBuildingContext(), true);
        if (inSecondPass) {
            secondPass.doSecondPass(this.getBuildingContext().getMetadataCollector().getEntityBindingMap());
        }
        else {
            this.getBuildingContext().getMetadataCollector().addSecondPass(secondPass);
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder string = new StringBuilder();
        string.append(this.getClass().getSimpleName()).append("(");
        if (StringHelper.isNotEmpty(this.logicalColumnName)) {
            string.append("column='").append(this.logicalColumnName).append("',");
        }
        if (StringHelper.isNotEmpty(this.formulaString)) {
            string.append("formula='").append(this.formulaString).append("',");
        }
        if (string.charAt() == ',') {
            string.setLength();
        }
        string.append(")");
        return string.toString();
    }
    
    MetadataBuildingContext getBuildingContext() {
        return this.getParent().getBuildingContext();
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, AnnotatedColumn.class.getName());
    }
}
