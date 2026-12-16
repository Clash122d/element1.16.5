// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class AnyDiscriminatorPathInterpretation<T> extends AbstractSqmPathInterpretation<T>
{
    private final Expression expression;
    
    public static <T> AnyDiscriminatorPathInterpretation<T> from(final AnyDiscriminatorSqmPath<?> sqmPath, final SqmToSqlAstConverter converter) {
        final SqmPath<?> lhs = sqmPath.getLhs();
        final TableGroup tableGroup = converter.getFromClauseAccess().findTableGroup(lhs.getNavigablePath());
        final ModelPart subPart = tableGroup.getModelPart();
        DiscriminatedAssociationModelPart mapping;
        if (subPart instanceof PluralAttributeMapping) {
            final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)subPart;
            mapping = (DiscriminatedAssociationModelPart)pluralAttributeMapping.getElementDescriptor();
        }
        else {
            mapping = (DiscriminatedAssociationModelPart)subPart;
        }
        final TableReference tableReference = tableGroup.getPrimaryTableReference();
        final Expression expression = converter.getSqlExpressionResolver().resolveSqlExpression(tableReference, mapping.getDiscriminatorPart());
        return new AnyDiscriminatorPathInterpretation<T>(sqmPath.getNavigablePath(), mapping.getDiscriminatorMapping(), tableGroup, expression);
    }
    
    public AnyDiscriminatorPathInterpretation(final NavigablePath navigablePath, final ModelPart mapping, final TableGroup tableGroup, final Expression expression) {
        super(navigablePath, mapping, tableGroup);
        this.expression = expression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.expression.accept(sqlTreeWalker);
    }
}
