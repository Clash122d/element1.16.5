// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class PluralValuedSimplePathInterpretation<T> extends AbstractSqmPathInterpretation<T>
{
    private final Expression sqlExpression;
    
    public static SqmPathInterpretation<?> from(final SqmPluralValuedSimplePath<?> sqmPath, final SqmToSqlAstConverter converter) {
        final TableGroup tableGroup = converter.getFromClauseAccess().findTableGroup(sqmPath.getLhs().getNavigablePath());
        final PluralAttributeMapping mapping = (PluralAttributeMapping)tableGroup.getModelPart().findSubPart(sqmPath.getReferencedPathSource().getPathName(), null);
        return new PluralValuedSimplePathInterpretation<Object>(null, sqmPath.getNavigablePath(), mapping, tableGroup);
    }
    
    private PluralValuedSimplePathInterpretation(final Expression sqlExpression, final NavigablePath navigablePath, final PluralAttributeMapping mapping, final TableGroup tableGroup) {
        super(navigablePath, mapping, tableGroup);
        this.sqlExpression = sqlExpression;
    }
    
    @Override
    public Expression getSqlExpression() {
        return this.sqlExpression;
    }
    
    @Override
    public DomainResult<T> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return ((PluralAttributeMapping)this.getExpressionType()).getElementDescriptor().createDomainResult(this.getNavigablePath().append(CollectionPart.Nature.ELEMENT.getName()), this.getTableGroup(), resultVariable, creationState);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        throw new UnsupportedOperationException();
    }
}
