// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface AggregateSupport
{
    String aggregateComponentCustomReadExpression(final String p0, final String p1, final String p2, final String p3, final AggregateColumn p4, final Column p5);
    
    String aggregateComponentAssignmentExpression(final String p0, final String p1, final AggregateColumn p2, final Column p3);
    
    String aggregateCustomWriteExpression(final AggregateColumn p0, final List<Column> p1);
    
    boolean requiresAggregateCustomWriteExpressionRenderer(final int p0);
    
    boolean preferSelectAggregateMapping(final int p0);
    
    boolean preferBindAggregateMapping(final int p0);
    
    WriteExpressionRenderer aggregateCustomWriteExpressionRenderer(final SelectableMapping p0, final SelectableMapping[] p1, final TypeConfiguration p2);
    
    List<AuxiliaryDatabaseObject> aggregateAuxiliaryDatabaseObjects(final Namespace p0, final String p1, final AggregateColumn p2, final List<Column> p3);
    
    int aggregateComponentSqlTypeCode(final int p0, final int p1);
    
    boolean supportsComponentCheckConstraints();
    
    public interface AggregateColumnWriteExpression
    {
        Expression getValueExpression(final SelectableMapping p0);
    }
    
    public interface WriteExpressionRenderer
    {
        void render(final SqlAppender p0, final SqlAstTranslator<?> p1, final AggregateColumnWriteExpression p2, final String p3);
    }
}
