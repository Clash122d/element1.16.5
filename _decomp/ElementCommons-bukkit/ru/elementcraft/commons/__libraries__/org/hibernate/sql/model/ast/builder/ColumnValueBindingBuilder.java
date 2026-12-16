// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameterList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.regex.Pattern;

public class ColumnValueBindingBuilder
{
    private static final String SPLIT_REGEX = "[^\\s\"']+|\"([^\"]*)\"|'([^']*)'";
    private static final Pattern SPLIT_PATTERN;
    
    public static ColumnValueBinding createValueBinding(final String columnName, final String writeExpression, final JdbcMapping jdbcMapping, final MutatingTableReference mutatingTableReference, final ParameterUsage parameterUsage, final Consumer<Object> parameterConsumer) {
        final ColumnReference columnReference = new ColumnReference(mutatingTableReference, columnName, jdbcMapping);
        final ColumnWriteFragment columnWriteFragment = buildWriteFragment(writeExpression, jdbcMapping, mutatingTableReference, columnReference, parameterUsage, parameterConsumer);
        return new ColumnValueBinding(columnReference, columnWriteFragment);
    }
    
    public static ColumnWriteFragment buildWriteFragment(final String writeExpression, final JdbcMapping jdbcMapping, final MutatingTableReference mutatingTableReference, final ColumnReference columnReference, final ParameterUsage parameterUsage, final Consumer<Object> parameterConsumer) {
        if (writeExpression == null) {
            return null;
        }
        if (writeExpression.equals("?") || (writeExpression.contains("?") && !writeExpression.contains("'"))) {
            return buildParameterizedWriteFragment(writeExpression, jdbcMapping, mutatingTableReference, columnReference, parameterUsage, parameterConsumer);
        }
        if (!writeExpression.contains("?")) {
            return new ColumnWriteFragment(writeExpression, jdbcMapping);
        }
        if (containsParameter(writeExpression)) {
            return buildParameterizedWriteFragment(writeExpression, jdbcMapping, mutatingTableReference, columnReference, parameterUsage, parameterConsumer);
        }
        return new ColumnWriteFragment(writeExpression, jdbcMapping);
    }
    
    private static ColumnWriteFragment buildParameterizedWriteFragment(final String writeExpression, final JdbcMapping jdbcMapping, final MutatingTableReference mutatingTableReference, final ColumnReference columnReference, final ParameterUsage parameterUsage, final Consumer<Object> parameterConsumer) {
        final JdbcType jdbcType = jdbcMapping.getJdbcType();
        final EmbeddableMappingType aggregateMappingType = (jdbcType instanceof AggregateJdbcType) ? ((AggregateJdbcType)jdbcType).getEmbeddableMappingType() : null;
        if (aggregateMappingType != null && !aggregateMappingType.shouldBindAggregateMapping()) {
            final ColumnValueParameterList parameters = new ColumnValueParameterList(mutatingTableReference, parameterUsage, aggregateMappingType.getJdbcTypeCount());
            aggregateMappingType.forEachSelectable(parameters);
            parameterConsumer.accept(parameters);
            return new ColumnWriteFragment(writeExpression, parameters, jdbcMapping);
        }
        final ColumnValueParameter parameter = new ColumnValueParameter(columnReference, parameterUsage);
        parameterConsumer.accept(parameter);
        return new ColumnWriteFragment(writeExpression, parameter, jdbcMapping);
    }
    
    private static boolean containsParameter(final String writeExpression) {
        final Matcher matcher = ColumnValueBindingBuilder.SPLIT_PATTERN.matcher(writeExpression);
        while (matcher.find()) {
            final String group = matcher.group();
            if (group.startsWith("'") && group.endsWith("'")) {
                continue;
            }
            if (group.contains("?")) {
                return true;
            }
        }
        return false;
    }
    
    static {
        SPLIT_PATTERN = Pattern.compile("[^\\s\"']+|\"([^\"]*)\"|'([^']*)'");
    }
}
