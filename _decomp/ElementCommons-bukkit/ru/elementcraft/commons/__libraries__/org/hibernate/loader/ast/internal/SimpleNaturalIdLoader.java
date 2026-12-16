// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SimpleNaturalIdMapping;

public class SimpleNaturalIdLoader<T> extends AbstractNaturalIdLoader<T>
{
    public SimpleNaturalIdLoader(final SimpleNaturalIdMapping naturalIdMapping, final EntityMappingType entityDescriptor) {
        super(naturalIdMapping, entityDescriptor);
    }
    
    @Override
    protected SimpleNaturalIdMapping naturalIdMapping() {
        return (SimpleNaturalIdMapping)super.naturalIdMapping();
    }
    
    @Override
    protected void applyNaturalIdRestriction(final Object bindValue, final TableGroup rootTableGroup, final Consumer<Predicate> predicateConsumer, final BiConsumer<JdbcParameter, JdbcParameterBinding> jdbcParameterConsumer, final LoaderSqlAstCreationState sqlAstCreationState, final SharedSessionContractImplementor session) {
        if (bindValue == null) {
            this.naturalIdMapping().getAttribute().forEachSelectable((index, selectable) -> {
                final Expression columnReference = this.resolveColumnReference(rootTableGroup, selectable, sqlAstCreationState.getSqlExpressionResolver(), session.getFactory());
                predicateConsumer.accept(new NullnessPredicate(columnReference));
            });
        }
        else {
            this.naturalIdMapping().getAttribute().breakDownJdbcValues(bindValue, (valueIndex, jdbcValue, jdbcValueMapping) -> {
                final Expression columnReference2 = this.resolveColumnReference(rootTableGroup, jdbcValueMapping, sqlAstCreationState.getSqlExpressionResolver(), session.getFactory());
                if (jdbcValue == null) {
                    predicateConsumer.accept(new NullnessPredicate(columnReference2));
                }
                else {
                    final JdbcParameter jdbcParameter = new JdbcParameterImpl(jdbcValueMapping.getJdbcMapping());
                    final ComparisonPredicate predicate = new ComparisonPredicate(columnReference2, ComparisonOperator.EQUAL, jdbcParameter);
                    predicateConsumer.accept(predicate);
                    jdbcParameterConsumer.accept(jdbcParameter, new JdbcParameterBindingImpl(jdbcValueMapping.getJdbcMapping(), jdbcValue));
                }
            }, session);
        }
    }
}
