// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;

public class AggregateColumnWriteExpression implements Expression, AggregateSupport.AggregateColumnWriteExpression
{
    private final ColumnReference aggregateColumnReference;
    private final SelectableMapping[] selectableMappings;
    private final Expression[] valueExpressions;
    private final AggregateSupport.WriteExpressionRenderer columnWriter;
    
    public AggregateColumnWriteExpression(final ColumnReference aggregateColumnReference, final AggregateSupport.WriteExpressionRenderer columnWriter, final SelectableMapping[] selectableMappings, final Expression[] valueExpressions) {
        this.aggregateColumnReference = aggregateColumnReference;
        this.selectableMappings = selectableMappings;
        this.valueExpressions = valueExpressions;
        this.columnWriter = columnWriter;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.aggregateColumnReference.getExpressionType();
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this.aggregateColumnReference;
    }
    
    public ColumnReference getAggregateColumnReference() {
        return this.aggregateColumnReference;
    }
    
    public SelectableMapping[] getSelectableMappings() {
        return this.selectableMappings;
    }
    
    public Expression[] getValueExpressions() {
        return this.valueExpressions;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitAggregateColumnWriteExpression(this);
    }
    
    @Override
    public Expression getValueExpression(final SelectableMapping selectableMapping) {
        for (int i = 0; i < this.selectableMappings.length; ++i) {
            if (selectableMapping == this.selectableMappings[i]) {
                return this.valueExpressions[i];
            }
        }
        throw new IllegalArgumentException("Couldn't find value expression for selectable mapping: " + selectableMapping);
    }
    
    public void appendWriteExpression(final SqlAstTranslator<?> translator, final SqlAppender appender) {
        this.appendWriteExpression(translator, appender, this.aggregateColumnReference.getQualifier());
    }
    
    public void appendWriteExpression(final SqlAstTranslator<?> translator, final SqlAppender appender, final String qualifier) {
        this.columnWriter.render(appender, translator, this, qualifier);
    }
}
