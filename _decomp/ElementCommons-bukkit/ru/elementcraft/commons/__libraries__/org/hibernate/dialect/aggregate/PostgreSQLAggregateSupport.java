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
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class PostgreSQLAggregateSupport extends AggregateSupportImpl
{
    private static final AggregateSupport INSTANCE;
    
    public static AggregateSupport valueOf(final Dialect dialect) {
        return PostgreSQLAggregateSupport.INSTANCE;
    }
    
    @Override
    public String aggregateComponentCustomReadExpression(final String template, final String placeholder, final String aggregateParentReadExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        switch (aggregateColumn.getTypeCode()) {
            case 3001:
            case 3018: {
                switch (column.getTypeCode()) {
                    case 3001: {
                        return template.replace((CharSequence)placeholder, aggregateParentReadExpression + "->'" + columnExpression);
                    }
                    case -3:
                    case -2:
                    case 4003: {
                        return template.replace((CharSequence)placeholder, "decode(" + aggregateParentReadExpression + "->>'" + columnExpression + "','hex')");
                    }
                    case 2003: {
                        final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)column.getValue().getType();
                        switch (pluralType.getElementType().getJdbcType().getDefaultSqlTypeCode()) {
                            case -6:
                            case -5:
                            case 4:
                            case 5:
                            case 6:
                            case 8:
                            case 16: {
                                return template.replace((CharSequence)placeholder, "cast(array(select jsonb_array_elements(" + aggregateParentReadExpression + "->'" + columnExpression + "')) as " + column.getTypeName());
                            }
                            case -3:
                            case -2:
                            case 4003: {
                                return template.replace((CharSequence)placeholder, "array(select decode(jsonb_array_elements_text(" + aggregateParentReadExpression + "->'" + columnExpression + "'),'hex'))");
                            }
                            default: {
                                return template.replace((CharSequence)placeholder, "cast(array(select jsonb_array_elements_text(" + aggregateParentReadExpression + "->'" + columnExpression + "')) as " + column.getTypeName());
                            }
                        }
                        break;
                    }
                    default: {
                        return template.replace((CharSequence)placeholder, "cast(" + aggregateParentReadExpression + "->>'" + columnExpression + "' as " + column.getTypeName());
                    }
                }
                break;
            }
            case 2002:
            case 3016:
            case 3017: {
                return template.replace((CharSequence)placeholder, "(" + aggregateParentReadExpression + ")." + columnExpression);
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateColumn.getTypeCode());
            }
        }
    }
    
    private static String jsonCustomWriteExpression(final String customWriteExpression, final JdbcMapping jdbcMapping) {
        final int sqlTypeCode = jdbcMapping.getJdbcType().getDefaultSqlTypeCode();
        switch (sqlTypeCode) {
            case -3:
            case -2:
            case 4003: {
                return "to_jsonb(encode(" + customWriteExpression + ",'hex'))";
            }
            case 2003: {
                final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)jdbcMapping;
                switch (pluralType.getElementType().getJdbcType().getDefaultSqlTypeCode()) {
                    case -3:
                    case -2:
                    case 4003: {
                        return "to_jsonb(array(select encode(unnest(" + customWriteExpression + "),'hex')))";
                    }
                    default: {
                        return "to_jsonb(" + customWriteExpression;
                    }
                }
                break;
            }
            default: {
                return "to_jsonb(" + customWriteExpression;
            }
        }
    }
    
    @Override
    public String aggregateComponentAssignmentExpression(final String aggregateParentAssignmentExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        switch (aggregateColumn.getTypeCode()) {
            case 3001:
            case 3018: {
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
    
    @Override
    public boolean requiresAggregateCustomWriteExpressionRenderer(final int aggregateSqlTypeCode) {
        switch (aggregateSqlTypeCode) {
            case 3001: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public boolean preferSelectAggregateMapping(final int aggregateSqlTypeCode) {
        return aggregateSqlTypeCode != 2002;
    }
    
    @Override
    public AggregateSupport.WriteExpressionRenderer aggregateCustomWriteExpressionRenderer(final SelectableMapping aggregateColumn, final SelectableMapping[] columnsToUpdate, final TypeConfiguration typeConfiguration) {
        final int aggregateSqlTypeCode = aggregateColumn.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode();
        switch (aggregateSqlTypeCode) {
            case 3001: {
                return this.jsonAggregateColumnWriter(aggregateColumn, columnsToUpdate);
            }
            default: {
                throw new IllegalArgumentException("Unsupported aggregate SQL type: " + aggregateSqlTypeCode);
            }
        }
    }
    
    private AggregateSupport.WriteExpressionRenderer jsonAggregateColumnWriter(final SelectableMapping aggregateColumn, final SelectableMapping[] columns) {
        return new RootJsonWriteExpression(aggregateColumn, columns);
    }
    
    static {
        INSTANCE = new PostgreSQLAggregateSupport();
    }
    
    private static class AggregateJsonWriteExpression implements JsonWriteExpression
    {
        private final LinkedHashMap<String, JsonWriteExpression> subExpressions;
        
        private AggregateJsonWriteExpression() {
            this.subExpressions = new LinkedHashMap<String, JsonWriteExpression>();
        }
        
        protected void initializeSubExpressions(final SelectableMapping[] columns) {
            for (final SelectableMapping column : columns) {
                final SelectablePath selectablePath = column.getSelectablePath();
                final SelectablePath[] parts = selectablePath.getParts();
                AggregateJsonWriteExpression currentAggregate = this;
                for (int i = 1; i < parts.length - 1; ++i) {
                    currentAggregate = currentAggregate.subExpressions.computeIfAbsent(parts[i].getSelectableName(), k -> new AggregateJsonWriteExpression());
                }
                final String customWriteExpression = column.getWriteExpression();
                currentAggregate.subExpressions.put(parts[parts.length - 1].getSelectableName(), new BasicJsonWriteExpression(column, PostgreSQLAggregateSupport.jsonCustomWriteExpression(customWriteExpression, column.getJdbcMapping())));
            }
        }
        
        @Override
        public void append(final SqlAppender sb, final String path, final SqlAstTranslator<?> translator, final AggregateSupport.AggregateColumnWriteExpression expression) {
            sb.append("||jsonb_build_object");
            char separator = '(';
            for (Map.Entry<String, JsonWriteExpression> entry : this.subExpressions.entrySet()) {
                final String column = entry.getKey();
                final JsonWriteExpression value = entry.getValue();
                final String subPath = path + "->'" + column;
                sb.append(separator);
                if (value instanceof AggregateJsonWriteExpression) {
                    sb.append('\'');
                    sb.append(column);
                    sb.append("',coalesce(");
                    sb.append(subPath);
                    sb.append(",'{}')");
                    value.append(sb, subPath, translator, expression);
                }
                else {
                    value.append(sb, subPath, translator, expression);
                }
                separator = ',';
            }
            sb.append(')');
        }
    }
    
    private static class RootJsonWriteExpression extends AggregateJsonWriteExpression implements AggregateSupport.WriteExpressionRenderer
    {
        private final boolean nullable;
        private final String path;
        
        RootJsonWriteExpression(final SelectableMapping aggregateColumn, final SelectableMapping[] columns) {
            this.nullable = aggregateColumn.isNullable();
            this.path = aggregateColumn.getSelectionExpression();
            this.initializeSubExpressions(columns);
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
            if (this.nullable) {
                sqlAppender.append("coalesce(");
                sqlAppender.append(basePath);
                sqlAppender.append(",'{}')");
            }
            else {
                sqlAppender.append(basePath);
            }
            this.append(sqlAppender, basePath, translator, aggregateColumnWriteExpression);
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
            sb.append("',");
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
