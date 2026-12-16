// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.CompoundNaturalIdMapping;

public class CompoundNaturalIdLoader<T> extends AbstractNaturalIdLoader<T>
{
    public CompoundNaturalIdLoader(final CompoundNaturalIdMapping naturalIdMapping, final EntityMappingType entityDescriptor) {
        super(naturalIdMapping, entityDescriptor);
    }
    
    @Override
    protected void applyNaturalIdRestriction(final Object bindValue, final TableGroup rootTableGroup, final Consumer<Predicate> predicateConsumer, final BiConsumer<JdbcParameter, JdbcParameterBinding> jdbcParameterConsumer, final LoaderSqlAstCreationState sqlAstCreationState, final SharedSessionContractImplementor session) {
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final SessionFactoryImplementor factory = session.getFactory();
        if (bindValue == null) {
            final List<SingularAttributeMapping> naturalIdAttributes = this.naturalIdMapping().getNaturalIdAttributes();
            for (int i = 0; i < naturalIdAttributes.size(); ++i) {
                naturalIdAttributes.get(i).forEachSelectable((index, selectable) -> {
                    final Expression columnRef = this.resolveColumnReference(rootTableGroup, selectable, sqlExpressionResolver, factory);
                    predicateConsumer.accept(new NullnessPredicate(columnRef));
                    return;
                });
            }
            return;
        }
        this.naturalIdMapping().breakDownJdbcValues(bindValue, (valueIndex, jdbcValue, jdbcValueMapping) -> {
            final Expression columnReference = this.resolveColumnReference(rootTableGroup, jdbcValueMapping, sqlExpressionResolver, factory);
            if (jdbcValue == null) {
                predicateConsumer.accept(new NullnessPredicate(columnReference));
            }
            else {
                final JdbcParameter jdbcParameter = new JdbcParameterImpl(jdbcValueMapping.getJdbcMapping());
                final ComparisonPredicate predicate = new ComparisonPredicate(columnReference, ComparisonOperator.EQUAL, jdbcParameter);
                predicateConsumer.accept(predicate);
                jdbcParameterConsumer.accept(jdbcParameter, new JdbcParameterBindingImpl(jdbcValueMapping.getJdbcMapping(), jdbcValue));
            }
        }, session);
    }
}
