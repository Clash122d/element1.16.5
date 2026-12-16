// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;

public class FunctionExpression implements OrderingExpression, FunctionRenderer
{
    private final String name;
    private final List<OrderingExpression> arguments;
    
    public FunctionExpression(final String name, final int numberOfArguments) {
        this.name = name;
        this.arguments = ((numberOfArguments == 0) ? Collections.emptyList() : new ArrayList<OrderingExpression>(numberOfArguments));
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<OrderingExpression> getArguments() {
        return this.arguments;
    }
    
    public void addArgument(final OrderingExpression argument) {
        this.arguments.add(argument);
    }
    
    @Override
    public SelfRenderingFunctionSqlAstExpression resolve(final QuerySpec ast, final TableGroup tableGroup, final String modelPartName, final SqlAstCreationState creationState) {
        final int size = this.arguments.size();
        final List<SqlAstNode> args = new ArrayList<SqlAstNode>(size);
        for (int i = 0; i < size; ++i) {
            final OrderingExpression orderingExpression = this.arguments.get(i);
            String subModelPartName;
            if (orderingExpression instanceof DomainPath) {
                final String partName = ((DomainPath)orderingExpression).getNavigablePath().getLocalName();
                if (CollectionPart.Nature.ELEMENT.getName().equals(partName)) {
                    subModelPartName = "$element$";
                }
                else {
                    subModelPartName = partName;
                }
            }
            else {
                subModelPartName = null;
            }
            args.add(orderingExpression.resolve(ast, tableGroup, subModelPartName, creationState));
        }
        return new SelfRenderingFunctionSqlAstExpression(this.name, this, args, null, tableGroup.getModelPart().findSubPart(modelPartName, null));
    }
    
    @Override
    public void apply(final QuerySpec ast, final TableGroup tableGroup, final String collation, final String modelPartName, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        final SelfRenderingFunctionSqlAstExpression expression = this.resolve(ast, tableGroup, modelPartName, creationState);
        final Expression sortExpression = OrderingExpression.applyCollation(expression, collation, creationState);
        ast.addSortSpecification(new SortSpecification(sortExpression, sortOrder, nullPrecedence));
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.appendSql(this.name);
        sqlAppender.appendSql('(');
        if (!sqlAstArguments.isEmpty()) {
            ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
            for (int i = 1; i < sqlAstArguments.size(); ++i) {
                sqlAppender.appendSql(", ");
                ((SqlAstNode)sqlAstArguments.get(i)).accept(walker);
            }
        }
        sqlAppender.appendSql(')');
    }
    
    @Override
    public String toDescriptiveText() {
        return "function (" + this.name;
    }
}
