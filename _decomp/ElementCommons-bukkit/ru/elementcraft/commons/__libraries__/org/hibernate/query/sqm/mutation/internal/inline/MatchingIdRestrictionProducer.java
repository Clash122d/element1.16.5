// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.inline;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.List;

public interface MatchingIdRestrictionProducer
{
    List<Expression> produceIdExpressionList(final List<Object> p0, final EntityMappingType p1);
    
    Predicate produceRestriction(final List<Expression> p0, final EntityMappingType p1, final int p2, final ModelPart p3, final TableReference p4, final Supplier<Consumer<SelectableConsumer>> p5, final ExecutionContext p6);
}
