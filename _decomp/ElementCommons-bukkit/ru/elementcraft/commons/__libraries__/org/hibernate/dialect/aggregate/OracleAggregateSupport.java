// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.StructJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.OracleArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class OracleAggregateSupport extends AggregateSupportImpl
{
    private static final AggregateSupport V23_INSTANCE;
    private static final AggregateSupport V21_INSTANCE;
    private static final AggregateSupport V19_INSTANCE;
    private static final AggregateSupport V18_INSTANCE;
    private static final AggregateSupport V12_INSTANCE;
    private static final AggregateSupport LEGACY_INSTANCE;
    private static final String JSON_QUERY_START = "json_query(";
    private static final String JSON_QUERY_JSON_END = "' returning json)";
    private static final String JSON_QUERY_BLOB_END = "' returning blob)";
    private final boolean checkConstraintSupport;
    private final JsonSupport jsonSupport;
    
    private OracleAggregateSupport(final boolean checkConstraintSupport, final JsonSupport jsonSupport) {
        this.checkConstraintSupport = checkConstraintSupport;
        this.jsonSupport = jsonSupport;
    }
    
    public static AggregateSupport valueOf(final Dialect dialect) {
        final DatabaseVersion version = dialect.getVersion();
        switch (version.getMajor()) {
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17: {
                return OracleAggregateSupport.V12_INSTANCE;
            }
            case 18: {
                return OracleAggregateSupport.V18_INSTANCE;
            }
            case 19:
            case 20: {
                return OracleAggregateSupport.V19_INSTANCE;
            }
            case 21:
            case 22: {
                return OracleAggregateSupport.V21_INSTANCE;
            }
            default: {
                return version.isSameOrAfter(23) ? OracleAggregateSupport.V23_INSTANCE : OracleAggregateSupport.LEGACY_INSTANCE;
            }
        }
    }
    
    @Override
    public String aggregateComponentCustomReadExpression(final String template, final String placeholder, final String aggregateParentReadExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        switch (aggregateColumn.getTypeCode()) {
            case 3001: {
                String jsonTypeName = "json";
                switch (this.jsonSupport) {
                    case MERGEPATCH:
                    case QUERY_AND_PATH:
                    case QUERY: {
                        jsonTypeName = "blob";
                    }
                    case OSON: {
                        String parentPartExpression;
                        if (aggregateParentReadExpression.startsWith("json_query(") && (aggregateParentReadExpression.endsWith("' returning json)") || aggregateParentReadExpression.endsWith("' returning blob)"))) {
                            parentPartExpression = aggregateParentReadExpression.substring("json_query(".length(), aggregateParentReadExpression.length() - "' returning json)".length());
                        }
                        else {
                            parentPartExpression = aggregateParentReadExpression + ",'$.";
                        }
                        switch (column.getTypeCode()) {
                            case 16: {
                                if (column.getTypeName().toLowerCase(Locale.ROOT).trim().startsWith("number")) {
                                    return template.replace((CharSequence)placeholder, "decode(json_value(" + parentPartExpression + columnExpression + "'),'true',1,'false',0,null)");
                                }
                                return template.replace((CharSequence)placeholder, "json_value(" + parentPartExpression + columnExpression + "' returning " + column.getTypeName());
                            }
                            case -6:
                            case -5:
                            case 4:
                            case 5: {
                                return template.replace((CharSequence)placeholder, "json_value(" + parentPartExpression + columnExpression + "' returning " + column.getTypeName());
                            }
                            case 91: {
                                return template.replace((CharSequence)placeholder, "to_date(json_value(" + parentPartExpression + columnExpression + "'),'YYYY-MM-DD')");
                            }
                            case 92: {
                                return template.replace((CharSequence)placeholder, "to_timestamp(json_value(" + parentPartExpression + columnExpression + "'),'hh24:mi:ss')");
                            }
                            case 93: {
                                return template.replace((CharSequence)placeholder, "to_timestamp(json_value(" + parentPartExpression + columnExpression + "'),'YYYY-MM-DD\"T\"hh24:mi:ss.FF9')");
                            }
                            case 2014:
                            case 3003: {
                                return template.replace((CharSequence)placeholder, "to_timestamp_tz(json_value(" + parentPartExpression + columnExpression + "'),'YYYY-MM-DD\"T\"hh24:mi:ss.FF9TZH:TZM')");
                            }
                            case -3:
                            case -2:
                            case 4003: {
                                return template.replace((CharSequence)placeholder, "hextoraw(json_value(" + parentPartExpression + columnExpression + "'))");
                            }
                            case 2004:
                            case 2005:
                            case 2011: {
                                return template.replace((CharSequence)placeholder, "(select * from json_table(" + aggregateParentReadExpression + ",'$' columns (" + columnExpression + " " + column.getTypeName() + " path '$." + columnExpression + "')))");
                            }
                            case 2003: {
                                final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)column.getValue().getType();
                                final OracleArrayJdbcType jdbcType = (OracleArrayJdbcType)pluralType.getJdbcType();
                                switch (jdbcType.getElementJdbcType().getDefaultSqlTypeCode()) {
                                    case -3:
                                    case -2:
                                    case 16:
                                    case 91:
                                    case 92:
                                    case 93:
                                    case 2014:
                                    case 3003:
                                    case 4003: {
                                        return template.replace((CharSequence)placeholder, jdbcType.getSqlTypeName() + "_from_json(json_query(" + parentPartExpression + columnExpression + "' returning " + jsonTypeName + "))");
                                    }
                                    default: {
                                        return template.replace((CharSequence)placeholder, "json_value(" + parentPartExpression + columnExpression + "' returning " + column.getTypeName());
                                    }
                                }
                                break;
                            }
                            case 3001: {
                                return template.replace((CharSequence)placeholder, "json_query(" + parentPartExpression + columnExpression + "' returning " + jsonTypeName);
                            }
                            default: {
                                return template.replace((CharSequence)placeholder, "cast(json_value(" + parentPartExpression + columnExpression + "') as " + column.getTypeName());
                            }
                        }
                        break;
                    }
                    case NONE: {
                        throw new UnsupportedOperationException("The Oracle version doesn't support JSON aggregates!");
                    }
                    default: {
                        return template.replace((CharSequence)placeholder, aggregateParentReadExpression + "." + columnExpression);
                    }
                }
                break;
            }
            case 2002:
            case 3016:
            case 3017: {
                return template.replace((CharSequence)placeholder, aggregateParentReadExpression + "." + columnExpression);
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateColumn.getTypeCode());
            }
        }
    }
    
    @Override
    public String aggregateComponentAssignmentExpression(final String aggregateParentAssignmentExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        switch (aggregateColumn.getTypeCode()) {
            case 3001: {
                return aggregateParentAssignmentExpression;
            }
            case 2002:
            case 3016:
            case 3017: {
                return aggregateParentAssignmentExpression + "." + columnExpression;
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateColumn.getTypeCode());
            }
        }
    }
    
    private String jsonCustomWriteExpression(final String customWriteExpression, final JdbcMapping jdbcMapping, final SelectableMapping column, final TypeConfiguration typeConfiguration) {
        final int sqlTypeCode = jdbcMapping.getJdbcType().getDefaultSqlTypeCode();
        switch (this.jsonSupport) {
            case MERGEPATCH:
            case OSON: {
                Label_0196: {
                    switch (sqlTypeCode) {
                        case 2005: {
                            return "to_clob(" + customWriteExpression;
                        }
                        case 2003: {
                            final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)jdbcMapping;
                            final OracleArrayJdbcType jdbcType = (OracleArrayJdbcType)pluralType.getJdbcType();
                            switch (jdbcType.getElementJdbcType().getDefaultSqlTypeCode()) {
                                case 2005: {
                                    return "(select json_arrayagg(to_clob(t.column_value)) from table(" + customWriteExpression + ") t)";
                                }
                                case 16: {
                                    final String elementTypeName = determineElementTypeName(column.toSize(), pluralType, typeConfiguration);
                                    if (elementTypeName.toLowerCase(Locale.ROOT).trim().startsWith("number")) {
                                        return "(select json_arrayagg(decode(t.column_value,1,'true',0,'false',null)) from table(" + customWriteExpression + ") t)";
                                    }
                                    break Label_0196;
                                }
                            }
                            break;
                        }
                        case 16: {
                            final String sqlTypeName = AbstractSqlAstTranslator.getSqlTypeName(column, typeConfiguration);
                            if (sqlTypeName.toLowerCase(Locale.ROOT).trim().startsWith("number")) {
                                return "decode(" + customWriteExpression + ",1,'true',0,'false',null)";
                            }
                            break;
                        }
                    }
                }
                return customWriteExpression;
            }
            default: {
                throw new IllegalStateException("JSON not supported!");
            }
        }
    }
    
    private static String determineElementTypeName(final Size castTargetSize, final BasicPluralType<?, ?> pluralType, final TypeConfiguration typeConfiguration) {
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final BasicType<?> expressionType = pluralType.getElementType();
        DdlType ddlType = ddlTypeRegistry.getDescriptor(expressionType.getJdbcType().getDdlTypeCode());
        if (ddlType == null) {
            ddlType = ddlTypeRegistry.getDescriptor(4);
        }
        return ddlType.getTypeName(castTargetSize, expressionType, ddlTypeRegistry);
    }
    
    @Override
    public boolean requiresAggregateCustomWriteExpressionRenderer(final int aggregateSqlTypeCode) {
        return aggregateSqlTypeCode == 3001;
    }
    
    @Override
    public AggregateSupport.WriteExpressionRenderer aggregateCustomWriteExpressionRenderer(final SelectableMapping aggregateColumn, final SelectableMapping[] columnsToUpdate, final TypeConfiguration typeConfiguration) {
        final int aggregateSqlTypeCode = aggregateColumn.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode();
        switch (aggregateSqlTypeCode) {
            case 3001: {
                return this.jsonAggregateColumnWriter(aggregateColumn, columnsToUpdate, typeConfiguration);
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateSqlTypeCode);
            }
        }
    }
    
    @Override
    public boolean supportsComponentCheckConstraints() {
        return this.checkConstraintSupport;
    }
    
    @Override
    public List<AuxiliaryDatabaseObject> aggregateAuxiliaryDatabaseObjects(final Namespace namespace, final String aggregatePath, final AggregateColumn aggregateColumn, final List<Column> aggregatedColumns) {
        final int typeCode = aggregateColumn.getTypeCode();
        if (typeCode == 3016 || typeCode == 3017) {
            final UserDefinedArrayType arrayType = namespace.createUserDefinedArrayType(Identifier.toIdentifier(aggregateColumn.getSqlType()), name -> new UserDefinedArrayType("orm", namespace, name));
            final ArrayJdbcType jdbcType = (ArrayJdbcType)((BasicType)aggregateColumn.getValue().getType()).getJdbcType();
            final StructJdbcType elementJdbcType = (StructJdbcType)jdbcType.getElementJdbcType();
            if (typeCode == 3016) {
                arrayType.setArraySqlTypeCode(2003);
                arrayType.setArrayLength((aggregateColumn.getArrayLength() == null) ? 127 : aggregateColumn.getArrayLength());
            }
            else {
                arrayType.setArraySqlTypeCode(4000);
            }
            arrayType.setElementTypeName(elementJdbcType.getStructTypeName());
            arrayType.setElementSqlTypeCode(elementJdbcType.getDefaultSqlTypeCode());
        }
        return super.aggregateAuxiliaryDatabaseObjects(namespace, aggregatePath, aggregateColumn, aggregatedColumns);
    }
    
    private String determineJsonTypeName(final SelectableMapping aggregateColumn) {
        final String columnDefinition = aggregateColumn.getColumnDefinition();
        if (columnDefinition == null) {
            assert aggregateColumn.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode() == 3001;
            switch (this.jsonSupport) {
                case OSON: {
                    return "json";
                }
                case MERGEPATCH:
                case QUERY_AND_PATH:
                case QUERY: {
                    return "blob";
                }
                case NONE: {
                    return "clob";
                }
            }
        }
        return columnDefinition;
    }
    
    private AggregateSupport.WriteExpressionRenderer jsonAggregateColumnWriter(final SelectableMapping aggregateColumn, final SelectableMapping[] columns, final TypeConfiguration typeConfiguration) {
        return new RootJsonWriteExpression(aggregateColumn, columns, this, typeConfiguration);
    }
    
    static {
        V23_INSTANCE = new OracleAggregateSupport(true, JsonSupport.OSON);
        V21_INSTANCE = new OracleAggregateSupport(false, JsonSupport.OSON);
        V19_INSTANCE = new OracleAggregateSupport(false, JsonSupport.MERGEPATCH);
        V18_INSTANCE = new OracleAggregateSupport(false, JsonSupport.QUERY_AND_PATH);
        V12_INSTANCE = new OracleAggregateSupport(false, JsonSupport.QUERY);
        LEGACY_INSTANCE = new OracleAggregateSupport(false, JsonSupport.NONE);
    }
    
    enum JsonSupport
    {
        OSON, 
        MERGEPATCH, 
        QUERY_AND_PATH, 
        QUERY, 
        NONE;
    }
    
    private static class AggregateJsonWriteExpression implements JsonWriteExpression
    {
        private final LinkedHashMap<String, JsonWriteExpression> subExpressions;
        protected final EmbeddableMappingType embeddableMappingType;
        protected final String ddlTypeName;
        
        public AggregateJsonWriteExpression(final SelectableMapping selectableMapping, final OracleAggregateSupport aggregateSupport) {
            this.subExpressions = new LinkedHashMap<String, JsonWriteExpression>();
            this.embeddableMappingType = ((AggregateJdbcType)selectableMapping.getJdbcMapping().getJdbcType()).getEmbeddableMappingType();
            this.ddlTypeName = aggregateSupport.determineJsonTypeName(selectableMapping);
        }
        
        protected void initializeSubExpressions(final SelectableMapping[] columns, final OracleAggregateSupport aggregateSupport, final TypeConfiguration typeConfiguration) {
            for (final SelectableMapping column : columns) {
                final SelectablePath selectablePath = column.getSelectablePath();
                final SelectablePath[] parts = selectablePath.getParts();
                AggregateJsonWriteExpression currentAggregate = this;
                EmbeddableMappingType currentMappingType = this.embeddableMappingType;
                for (int i = 1; i < parts.length - 1; ++i) {
                    final SelectableMapping selectableMapping = currentMappingType.getJdbcValueSelectable(currentMappingType.getSelectableIndex(parts[i].getSelectableName()));
                    currentAggregate = currentAggregate.subExpressions.computeIfAbsent(parts[i].getSelectableName(), k -> new AggregateJsonWriteExpression(selectableMapping, aggregateSupport));
                    currentMappingType = currentAggregate.embeddableMappingType;
                }
                final String customWriteExpression = column.getWriteExpression();
                currentAggregate.subExpressions.put(parts[parts.length - 1].getSelectableName(), new BasicJsonWriteExpression(column, aggregateSupport.jsonCustomWriteExpression(customWriteExpression, column.getJdbcMapping(), column, typeConfiguration)));
            }
        }
        
        @Override
        public void append(final SqlAppender sb, final String path, final SqlAstTranslator<?> translator, final AggregateSupport.AggregateColumnWriteExpression expression) {
            sb.append("json_object");
            char separator = '(';
            for (Map.Entry<String, JsonWriteExpression> entry : this.subExpressions.entrySet()) {
                final String column = entry.getKey();
                final JsonWriteExpression value = entry.getValue();
                final String subPath = path + "->'" + column;
                sb.append(separator);
                if (value instanceof AggregateJsonWriteExpression) {
                    sb.append('\'');
                    sb.append(column);
                    sb.append("':");
                    value.append(sb, subPath, translator, expression);
                }
                else {
                    value.append(sb, subPath, translator, expression);
                }
                separator = ',';
            }
            sb.append(" returning ");
            sb.append(this.ddlTypeName);
            sb.append(')');
        }
    }
    
    private static class RootJsonWriteExpression extends AggregateJsonWriteExpression implements AggregateSupport.WriteExpressionRenderer
    {
        private final boolean nullable;
        private final String path;
        
        RootJsonWriteExpression(final SelectableMapping aggregateColumn, final SelectableMapping[] columns, final OracleAggregateSupport aggregateSupport, final TypeConfiguration typeConfiguration) {
            super(aggregateColumn, aggregateSupport);
            this.nullable = aggregateColumn.isNullable();
            this.path = aggregateColumn.getSelectionExpression();
            this.initializeSubExpressions(columns, aggregateSupport, typeConfiguration);
        }
        
        @Override
        public void render(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final AggregateSupport.AggregateColumnWriteExpression aggregateColumnWriteExpression, final String qualifier) {
            String basePath;
            if (qualifier == null || qualifier.isBlank()) {
                basePath = this.path;
            }
            else {
                basePath = qualifier + "." + this.path;
            }
            sqlAppender.append("json_mergepatch(");
            if (this.nullable) {
                sqlAppender.append("coalesce(");
                sqlAppender.append(basePath);
                sqlAppender.append(",json_object(returning ");
                sqlAppender.append(this.ddlTypeName);
                sqlAppender.append("))");
            }
            else {
                sqlAppender.append(basePath);
            }
            sqlAppender.append(',');
            this.append(sqlAppender, basePath, translator, aggregateColumnWriteExpression);
            sqlAppender.append(" returning ");
            sqlAppender.append(this.ddlTypeName);
            sqlAppender.append(')');
        }
    }
    
    private static class BasicJsonWriteExpression implements JsonWriteExpression
    {
        private final SelectableMapping selectableMapping;
        private final String customWriteExpressionStart;
        private final String customWriteExpressionEnd;
        
        BasicJsonWriteExpression(final SelectableMapping selectableMapping, final String customWriteExpression) {
            this.selectableMapping = selectableMapping;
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
            sb.append('\'');
            sb.append(this.selectableMapping.getSelectableName());
            sb.append("':");
            sb.append(this.customWriteExpressionStart);
            translator.render(expression.getValueExpression(this.selectableMapping), SqlAstNodeRenderingMode.NO_UNTYPED);
            sb.append(this.customWriteExpressionEnd);
        }
    }
    
    interface JsonWriteExpression
    {
        void append(final SqlAppender p0, final String p1, final SqlAstTranslator<?> p2, final AggregateSupport.AggregateColumnWriteExpression p3);
    }
}
