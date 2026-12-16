// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SoftDeleteMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeletableModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SoftDeletable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SoftDelete;

public class SoftDeleteHelper
{
    public static void bindSoftDeleteIndicator(final SoftDelete softDeleteConfig, final SoftDeletable target, final Table table, final MetadataBuildingContext context) {
        assert softDeleteConfig != null;
        final BasicValue softDeleteIndicatorValue = createSoftDeleteIndicatorValue(softDeleteConfig, table, context);
        final Column softDeleteIndicatorColumn = createSoftDeleteIndicatorColumn(softDeleteConfig, softDeleteIndicatorValue, context);
        table.addColumn(softDeleteIndicatorColumn);
        target.enableSoftDelete(softDeleteIndicatorColumn);
    }
    
    private static BasicValue createSoftDeleteIndicatorValue(final SoftDelete softDeleteConfig, final Table table, final MetadataBuildingContext context) {
        final ClassBasedConverterDescriptor converterDescriptor = new ClassBasedConverterDescriptor(softDeleteConfig.converter(), context.getBootstrapContext().getClassmateContext());
        final BasicValue softDeleteIndicatorValue = new BasicValue(context, table);
        softDeleteIndicatorValue.makeSoftDelete(softDeleteConfig.strategy());
        softDeleteIndicatorValue.setJpaAttributeConverterDescriptor(converterDescriptor);
        softDeleteIndicatorValue.setImplicitJavaTypeAccess(typeConfiguration -> converterDescriptor.getRelationalValueResolvedType().getErasedType());
        return softDeleteIndicatorValue;
    }
    
    private static Column createSoftDeleteIndicatorColumn(final SoftDelete softDeleteConfig, final BasicValue softDeleteIndicatorValue, final MetadataBuildingContext context) {
        final Column softDeleteColumn = new Column();
        applyColumnName(softDeleteColumn, softDeleteConfig, context);
        softDeleteColumn.setLength(1);
        softDeleteColumn.setNullable(false);
        softDeleteColumn.setUnique(false);
        softDeleteColumn.setComment("Soft-delete indicator");
        softDeleteColumn.setValue(softDeleteIndicatorValue);
        softDeleteIndicatorValue.addColumn(softDeleteColumn);
        return softDeleteColumn;
    }
    
    private static void applyColumnName(final Column softDeleteColumn, final SoftDelete softDeleteConfig, final MetadataBuildingContext context) {
        final Database database = context.getMetadataCollector().getDatabase();
        final PhysicalNamingStrategy namingStrategy = context.getBuildingOptions().getPhysicalNamingStrategy();
        final String logicalColumnName = StringHelper.coalesce(softDeleteConfig.strategy().getDefaultColumnName(), softDeleteConfig.columnName());
        final Identifier physicalColumnName = namingStrategy.toPhysicalColumnName(database.toIdentifier(logicalColumnName), database.getJdbcEnvironment());
        softDeleteColumn.setName(physicalColumnName.render(database.getDialect()));
    }
    
    public static SoftDeleteMappingImpl resolveSoftDeleteMapping(final SoftDeletableModelPart softDeletableModelPart, final SoftDeletable bootMapping, final String tableName, final MappingModelCreationProcess creationProcess) {
        return resolveSoftDeleteMapping(softDeletableModelPart, bootMapping, tableName, creationProcess.getCreationContext().getDialect());
    }
    
    public static SoftDeleteMappingImpl resolveSoftDeleteMapping(final SoftDeletableModelPart softDeletableModelPart, final SoftDeletable bootMapping, final String tableName, final Dialect dialect) {
        final Column softDeleteColumn = bootMapping.getSoftDeleteColumn();
        if (softDeleteColumn == null) {
            return null;
        }
        final BasicValue columnValue = (BasicValue)softDeleteColumn.getValue();
        final BasicValue.Resolution<?> resolution = columnValue.resolve();
        final BasicValueConverter<Boolean, Object> converter = (BasicValueConverter<Boolean, Object>)resolution.getValueConverter();
        final JdbcLiteralFormatter<Object> literalFormatter = resolution.getJdbcMapping().getJdbcLiteralFormatter();
        Object deletedLiteralValue;
        Object nonDeletedLiteralValue;
        if (converter == null) {
            deletedLiteralValue = true;
            nonDeletedLiteralValue = false;
        }
        else {
            deletedLiteralValue = converter.toRelationalValue(true);
            nonDeletedLiteralValue = converter.toRelationalValue(false);
        }
        return new SoftDeleteMappingImpl(softDeletableModelPart, softDeleteColumn.getName(), tableName, deletedLiteralValue, literalFormatter.toJdbcLiteral(deletedLiteralValue, dialect, null), nonDeletedLiteralValue, literalFormatter.toJdbcLiteral(nonDeletedLiteralValue, dialect, null), resolution.getJdbcMapping());
    }
    
    public static Predicate createNonSoftDeletedRestriction(final TableReference tableReference, final SoftDeleteMapping softDeleteMapping) {
        final ColumnReference softDeleteColumn = new ColumnReference(tableReference, softDeleteMapping);
        final JdbcLiteral<?> notDeletedLiteral = new JdbcLiteral<Object>(softDeleteMapping.getNonDeletedLiteralValue(), softDeleteMapping.getJdbcMapping());
        return new ComparisonPredicate(softDeleteColumn, ComparisonOperator.EQUAL, notDeletedLiteral);
    }
    
    public static Predicate createNonSoftDeletedRestriction(final TableReference tableReference, final SoftDeleteMapping softDeleteMapping, final SqlExpressionResolver expressionResolver) {
        final Expression softDeleteColumn = expressionResolver.resolveSqlExpression(tableReference, softDeleteMapping);
        final JdbcLiteral<?> notDeletedLiteral = new JdbcLiteral<Object>(softDeleteMapping.getNonDeletedLiteralValue(), softDeleteMapping.getJdbcMapping());
        return new ComparisonPredicate(softDeleteColumn, ComparisonOperator.EQUAL, notDeletedLiteral);
    }
    
    public static Assignment createSoftDeleteAssignment(final TableReference tableReference, final SoftDeleteMapping softDeleteMapping) {
        final ColumnReference softDeleteColumn = new ColumnReference(tableReference, softDeleteMapping);
        final JdbcLiteral<?> softDeleteIndicator = new JdbcLiteral<Object>(softDeleteMapping.getDeletedLiteralValue(), softDeleteMapping.getJdbcMapping());
        return new Assignment(softDeleteColumn, softDeleteIndicator);
    }
}
