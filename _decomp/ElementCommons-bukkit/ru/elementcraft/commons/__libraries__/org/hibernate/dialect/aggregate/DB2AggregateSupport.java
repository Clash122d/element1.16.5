// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DB2StructJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.LinkedHashMap;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.NamedAuxiliaryDatabaseObject;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DB2Dialect;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;

public class DB2AggregateSupport extends AggregateSupportImpl
{
    public static final AggregateSupport INSTANCE;
    
    @Override
    public String aggregateComponentCustomReadExpression(final String template, final String placeholder, final String aggregateParentReadExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        switch (aggregateColumn.getTypeCode()) {
            case 2002: {
                return template.replace((CharSequence)placeholder, aggregateParentReadExpression + ".." + columnExpression);
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateColumn.getTypeCode());
            }
        }
    }
    
    @Override
    public String aggregateComponentAssignmentExpression(final String aggregateParentAssignmentExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        switch (aggregateColumn.getTypeCode()) {
            case 2002: {
                return aggregateParentAssignmentExpression + ".." + columnExpression;
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateColumn.getTypeCode());
            }
        }
    }
    
    @Override
    public String aggregateCustomWriteExpression(final AggregateColumn aggregateColumn, final List<Column> aggregatedColumns) {
        switch (aggregateColumn.getTypeCode()) {
            case 2002: {
                final StringBuilder sb = new StringBuilder();
                appendStructCustomWriteExpression(aggregateColumn, aggregatedColumns, sb);
                return sb.toString();
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateColumn.getTypeCode());
            }
        }
    }
    
    private static void appendStructCustomWriteExpression(final ColumnTypeInformation aggregateColumnType, final List<Column> aggregatedColumns, final StringBuilder sb) {
        sb.append(aggregateColumnType.getTypeName()).append("()");
        for (final Column udtColumn : aggregatedColumns) {
            sb.append("..").append(udtColumn.getName()).append('(');
            if (udtColumn.getSqlTypeCode() == 2002) {
                final AggregateColumn aggregateColumn = (AggregateColumn)udtColumn;
                appendStructCustomWriteExpression(aggregateColumn, aggregateColumn.getComponent().getAggregatedColumns(), sb);
            }
            else {
                sb.append("cast(? as ").append(udtColumn.getSqlType()).append(')');
            }
            sb.append(')');
        }
    }
    
    @Override
    public int aggregateComponentSqlTypeCode(final int aggregateColumnSqlTypeCode, final int columnSqlTypeCode) {
        if (aggregateColumnSqlTypeCode == 2002 && columnSqlTypeCode == 16) {
            return 5;
        }
        return columnSqlTypeCode;
    }
    
    @Override
    public boolean requiresAggregateCustomWriteExpressionRenderer(final int aggregateSqlTypeCode) {
        return aggregateSqlTypeCode == 2002;
    }
    
    @Override
    public AggregateSupport.WriteExpressionRenderer aggregateCustomWriteExpressionRenderer(final SelectableMapping aggregateColumn, final SelectableMapping[] columnsToUpdate, final TypeConfiguration typeConfiguration) {
        final int aggregateSqlTypeCode = aggregateColumn.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode();
        switch (aggregateSqlTypeCode) {
            case 2002: {
                return this.structAggregateColumnWriter(aggregateColumn, columnsToUpdate, typeConfiguration);
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateSqlTypeCode);
            }
        }
    }
    
    private AggregateSupport.WriteExpressionRenderer structAggregateColumnWriter(final SelectableMapping aggregateColumn, final SelectableMapping[] columns, final TypeConfiguration typeConfiguration) {
        return new RootStructWriteExpression(aggregateColumn, columns, typeConfiguration);
    }
    
    private static String determineTypeName(final SelectableMapping column, final TypeConfiguration typeConfiguration) {
        if (column.getColumnDefinition() == null) {
            final DdlType ddlType = typeConfiguration.getDdlTypeRegistry().getDescriptor(column.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode());
            final Size size = new Size();
            size.setLength(column.getLength());
            size.setPrecision(column.getPrecision());
            size.setScale(column.getScale());
            return ddlType.getCastTypeName(size, (SqlExpressible)column.getJdbcMapping(), typeConfiguration.getDdlTypeRegistry());
        }
        final String typeName = column.getColumnDefinition();
        return typeName;
    }
    
    @Override
    public boolean preferSelectAggregateMapping(final int aggregateSqlTypeCode) {
        return aggregateSqlTypeCode != 2002;
    }
    
    @Override
    public boolean preferBindAggregateMapping(final int aggregateSqlTypeCode) {
        return aggregateSqlTypeCode != 2002;
    }
    
    @Override
    public List<AuxiliaryDatabaseObject> aggregateAuxiliaryDatabaseObjects(final Namespace namespace, final String aggregatePath, final AggregateColumn aggregateColumn, final List<Column> aggregatedColumns) {
        if (aggregateColumn.getTypeCode() != 2002) {
            return Collections.emptyList();
        }
        final String columnType = aggregateColumn.getTypeName();
        final ArrayList<AuxiliaryDatabaseObject> list = new ArrayList<AuxiliaryDatabaseObject>(3);
        final StringBuilder serializerSb = new StringBuilder();
        final StringBuilder deserializerSb = new StringBuilder();
        serializerSb.append("create function ").append(columnType).append("_serializer(v ").append(columnType).append(") returns xml language sql ").append("return xmlelement(name \"").append("e").append("\"");
        appendSerializer(aggregatedColumns, serializerSb, "v..");
        serializerSb.append(')');
        deserializerSb.append("create function ").append(columnType).append("_deserializer(v xml) returns ").append(columnType).append(" language sql ").append("return select ").append(columnType).append("()");
        appendDeserializerConstructor(aggregatedColumns, deserializerSb, "");
        deserializerSb.append(" from xmltable('$").append("e").append("' passing v as \"").append("e").append("\" columns");
        appendDeserializerColumns(aggregatedColumns, deserializerSb, ' ', "");
        deserializerSb.append(") as t");
        list.add(new NamedAuxiliaryDatabaseObject("DB2 " + columnType + " serializer", namespace, serializerSb.toString(), "drop function " + columnType + "_serializer", Set.of(DB2Dialect.class.getName())));
        list.add(new NamedAuxiliaryDatabaseObject("DB2 " + columnType + " deserializer", namespace, deserializerSb.toString(), "drop function " + columnType + "_deserializer", Set.of(DB2Dialect.class.getName())));
        list.add(new NamedAuxiliaryDatabaseObject("DB2 " + columnType + " transform", namespace, "create transform for " + columnType + " db2_program (from sql with function " + columnType + "_serializer, to sql with function " + columnType + "_deserializer)", "drop transform db2_program for " + columnType, Set.of(DB2Dialect.class.getName())));
        return list;
    }
    
    private static void appendSerializer(final List<Column> aggregatedColumns, final StringBuilder serializerSb, final String prefix) {
        char sep;
        if (aggregatedColumns.size() > 1) {
            serializerSb.append(",xmlconcat");
            sep = '(';
        }
        else {
            sep = ',';
        }
        for (Column udtColumn : aggregatedColumns) {
            serializerSb.append(sep);
            serializerSb.append("xmlelement(name \"").append(udtColumn.getName()).append("\"");
            if (udtColumn.getSqlTypeCode() == 2002) {
                final AggregateColumn aggregateColumn = (AggregateColumn)udtColumn;
                appendSerializer(aggregateColumn.getComponent().getAggregatedColumns(), serializerSb, prefix + udtColumn.getName() + "..");
            }
            else if (needsVarcharForBitDataCast(udtColumn.getSqlType())) {
                serializerSb.append(",cast(").append(prefix).append(udtColumn.getName()).append(" as varchar(").append(udtColumn.getColumnSize(null, null).getLength()).append(") for bit data)");
            }
            else {
                serializerSb.append(',').append(prefix).append(udtColumn.getName());
            }
            serializerSb.append(')');
            sep = ',';
        }
        if (aggregatedColumns.size() > 1) {
            serializerSb.append(')');
        }
    }
    
    private static void appendDeserializerConstructor(final List<Column> aggregatedColumns, final StringBuilder deserializerSb, final String prefix) {
        for (Column udtColumn : aggregatedColumns) {
            deserializerSb.append("..").append(udtColumn.getName()).append('(');
            if (udtColumn.getSqlTypeCode() == 2002) {
                final AggregateColumn aggregateColumn = (AggregateColumn)udtColumn;
                deserializerSb.append(udtColumn.getSqlType()).append("()");
                appendDeserializerConstructor(aggregateColumn.getComponent().getAggregatedColumns(), deserializerSb, udtColumn.getName());
                deserializerSb.append(')');
            }
            else if (needsVarcharForBitDataCast(udtColumn.getSqlType())) {
                deserializerSb.append("cast(t.").append(prefix).append(udtColumn.getName()).append(" as ").append(udtColumn.getSqlType()).append("))");
            }
            else {
                deserializerSb.append("t.").append(prefix).append(udtColumn.getName()).append(')');
            }
        }
    }
    
    private static void appendDeserializerColumns(final List<Column> aggregatedColumns, final StringBuilder deserializerSb, char sep, final String prefix) {
        for (Column udtColumn : aggregatedColumns) {
            if (udtColumn.getSqlTypeCode() == 2002) {
                final AggregateColumn aggregateColumn = (AggregateColumn)udtColumn;
                appendDeserializerColumns(aggregateColumn.getComponent().getAggregatedColumns(), deserializerSb, sep, udtColumn.getName());
            }
            else {
                deserializerSb.append(sep);
                deserializerSb.append(prefix).append(udtColumn.getName()).append(' ');
                if (needsVarcharForBitDataCast(udtColumn.getSqlType())) {
                    deserializerSb.append("varchar(").append(udtColumn.getColumnSize(null, null).getLength()).append(") for bit data");
                }
                else {
                    deserializerSb.append(udtColumn.getSqlType());
                }
                deserializerSb.append(" path '/").append("e").append('/').append(udtColumn.getName()).append('\'');
            }
            sep = ',';
        }
    }
    
    private static boolean needsVarcharForBitDataCast(final String columnType) {
        final String columTypeLC = columnType.toLowerCase(Locale.ROOT).trim();
        return columTypeLC.contains("binary") || (columTypeLC.startsWith("char") && columTypeLC.endsWith(" bit data"));
    }
    
    static {
        INSTANCE = new DB2AggregateSupport();
    }
    
    private static class AggregateStructWriteExpression implements AggregateWriteExpression
    {
        private final LinkedHashMap<String, AggregateWriteExpression> subExpressions;
        protected final EmbeddableMappingType embeddableMappingType;
        protected final String structTypeName;
        protected final boolean nullable;
        
        public AggregateStructWriteExpression(final SelectableMapping selectableMapping) {
            this.subExpressions = new LinkedHashMap<String, AggregateWriteExpression>();
            final DB2StructJdbcType structJdbcType = (DB2StructJdbcType)selectableMapping.getJdbcMapping().getJdbcType();
            this.embeddableMappingType = structJdbcType.getEmbeddableMappingType();
            this.structTypeName = structJdbcType.getStructTypeName();
            this.nullable = selectableMapping.isNullable();
        }
        
        protected void initializeSubExpressions(final SelectableMapping[] columns, final TypeConfiguration typeConfiguration) {
            for (final SelectableMapping column : columns) {
                final SelectablePath selectablePath = column.getSelectablePath();
                final SelectablePath[] parts = selectablePath.getParts();
                final String typeName = DB2AggregateSupport.determineTypeName(column, typeConfiguration);
                AggregateStructWriteExpression currentAggregate = this;
                EmbeddableMappingType currentMappingType = this.embeddableMappingType;
                for (int i = 1; i < parts.length - 1; ++i) {
                    final SelectableMapping selectableMapping = currentMappingType.getJdbcValueSelectable(currentMappingType.getSelectableIndex(parts[i].getSelectableName()));
                    currentAggregate = currentAggregate.subExpressions.computeIfAbsent(parts[i].getSelectableName(), k -> new AggregateStructWriteExpression(selectableMapping));
                    currentMappingType = currentAggregate.embeddableMappingType;
                }
                final String customWriteExpression = column.getWriteExpression();
                currentAggregate.subExpressions.put(parts[parts.length - 1].getSelectableName(), new BasicStructWriteExpression(column, typeName, customWriteExpression));
            }
        }
        
        @Override
        public void append(final SqlAppender sb, final String path, final SqlAstTranslator<?> translator, final AggregateSupport.AggregateColumnWriteExpression expression) {
            if (this.nullable) {
                sb.append("coalesce(");
                sb.append(path);
                sb.append(",");
                sb.append(this.structTypeName);
                sb.append("())");
            }
            else {
                sb.append(path);
            }
            for (Map.Entry<String, AggregateWriteExpression> entry : this.subExpressions.entrySet()) {
                final String column = entry.getKey();
                final AggregateWriteExpression value = entry.getValue();
                sb.append("..");
                sb.append(column);
                sb.append('(');
                value.append(sb, path + ".." + column, translator, expression);
                sb.append(')');
            }
        }
    }
    
    private static class RootStructWriteExpression extends AggregateStructWriteExpression implements AggregateSupport.WriteExpressionRenderer
    {
        private final String selectableName;
        
        RootStructWriteExpression(final SelectableMapping aggregateColumn, final SelectableMapping[] columns, final TypeConfiguration typeConfiguration) {
            super(aggregateColumn);
            this.selectableName = aggregateColumn.getSelectableName();
            this.initializeSubExpressions(columns, typeConfiguration);
        }
        
        @Override
        public void render(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final AggregateSupport.AggregateColumnWriteExpression aggregateColumnWriteExpression, final String qualifier) {
            String path;
            if (qualifier == null || qualifier.isBlank()) {
                path = this.selectableName;
            }
            else {
                path = qualifier + "." + this.selectableName;
            }
            this.append(sqlAppender, path, translator, aggregateColumnWriteExpression);
        }
    }
    
    private static class BasicStructWriteExpression implements AggregateWriteExpression
    {
        private final SelectableMapping selectableMapping;
        private final String typeName;
        private final String customWriteExpressionStart;
        private final String customWriteExpressionEnd;
        
        BasicStructWriteExpression(final SelectableMapping selectableMapping, final String typeName, final String customWriteExpression) {
            this.selectableMapping = selectableMapping;
            this.typeName = typeName;
            if (customWriteExpression.equals("?")) {
                this.customWriteExpressionStart = "";
                this.customWriteExpressionEnd = "";
            }
            else {
                final String[] parts = customWriteExpression.split("\\?");
                assert parts.length == 2;
                this.customWriteExpressionStart = parts[0];
                this.customWriteExpressionEnd = parts[1];
            }
        }
        
        @Override
        public void append(final SqlAppender sb, final String path, final SqlAstTranslator<?> translator, final AggregateSupport.AggregateColumnWriteExpression expression) {
            sb.append("cast(");
            sb.append(this.customWriteExpressionStart);
            translator.render(expression.getValueExpression(this.selectableMapping), SqlAstNodeRenderingMode.DEFAULT);
            sb.append(this.customWriteExpressionEnd);
            sb.append(" as ");
            sb.append(this.typeName);
            sb.append(')');
        }
    }
    
    interface AggregateWriteExpression
    {
        void append(final SqlAppender p0, final String p1, final SqlAstTranslator<?> p2, final AggregateSupport.AggregateColumnWriteExpression p3);
    }
}
