// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPolymorphicRootDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;

public class QuerySplitter
{
    public static <R> SqmSelectStatement<R>[] split(final SqmSelectStatement<R> statement) {
        final SqmRoot<?> unmappedPolymorphicReference = findUnmappedPolymorphicReference(statement.getQueryPart());
        if (unmappedPolymorphicReference == null) {
            final SqmSelectStatement<R>[] sqmSelectStatement = { statement };
            return sqmSelectStatement;
        }
        final SqmPolymorphicRootDescriptor<R> unmappedPolymorphicDescriptor = (SqmPolymorphicRootDescriptor)unmappedPolymorphicReference.getReferencedPathSource();
        final Set<EntityDomainType<? extends R>> implementors = unmappedPolymorphicDescriptor.getImplementors();
        final SqmSelectStatement<R>[] expanded = new SqmSelectStatement[implementors.size()];
        int i = 0;
        for (final EntityDomainType<?> mappedDescriptor : implementors) {
            expanded[i++] = copyStatement(statement, unmappedPolymorphicReference, mappedDescriptor);
        }
        return expanded;
    }
    
    private static SqmRoot<?> findUnmappedPolymorphicReference(final SqmQueryPart<?> queryPart) {
        if (queryPart instanceof SqmQuerySpec) {
            return (SqmRoot)((SqmQuerySpec)queryPart).getRoots().stream().filter(sqmRoot -> sqmRoot.getReferencedPathSource() instanceof SqmPolymorphicRootDescriptor).findFirst().orElse(null);
        }
        final SqmQueryGroup<?> queryGroup = (SqmQueryGroup)queryPart;
        final SqmRoot<?> root = findUnmappedPolymorphicReference(queryGroup.getQueryParts().get(0));
        if (root != null) {
            throw new UnsupportedOperationException("Polymorphic query group is unsupported");
        }
        return null;
    }
    
    private static <S extends SqmStatement<?>> S copyStatement(final S statement, final SqmRoot unmappedPolymorphicReference, final EntityDomainType<?> mappedDescriptor) {
        final SqmCopyContext context = SqmCopyContext.noParamCopyContext();
        final SqmRoot<?> path = context.registerCopy(unmappedPolymorphicReference, new SqmRoot(mappedDescriptor, unmappedPolymorphicReference.getExplicitAlias(), unmappedPolymorphicReference.isAllowJoins(), unmappedPolymorphicReference.nodeBuilder()));
        unmappedPolymorphicReference.copyTo(path, context);
        return (S)statement.copy(context);
    }
    
    public static <R> SqmDeleteStatement<R>[] split(final SqmDeleteStatement<R> statement) {
        final SqmRoot<?> unmappedPolymorphicReference = findUnmappedPolymorphicReference(statement);
        if (unmappedPolymorphicReference == null) {
            final SqmDeleteStatement<R>[] sqmDeleteStatement = { statement };
            return sqmDeleteStatement;
        }
        final SqmPolymorphicRootDescriptor<R> unmappedPolymorphicDescriptor = (SqmPolymorphicRootDescriptor)unmappedPolymorphicReference.getReferencedPathSource();
        final Set<EntityDomainType<? extends R>> implementors = unmappedPolymorphicDescriptor.getImplementors();
        final SqmDeleteStatement<R>[] expanded = new SqmDeleteStatement[implementors.size()];
        int i = 0;
        for (final EntityDomainType<?> mappedDescriptor : implementors) {
            expanded[i++] = copyStatement(statement, unmappedPolymorphicReference, mappedDescriptor);
        }
        return expanded;
    }
    
    private static SqmRoot<?> findUnmappedPolymorphicReference(final SqmDeleteOrUpdateStatement<?> queryPart) {
        if (queryPart.getTarget().getReferencedPathSource() instanceof SqmPolymorphicRootDescriptor) {
            return queryPart.getTarget();
        }
        return null;
    }
}
