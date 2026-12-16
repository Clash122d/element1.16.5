// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import java.util.function.IntFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface ForeignKeyDescriptor extends VirtualModelPart, ValuedModelPart
{
    public static final String PART_NAME = "{fk}";
    public static final String TARGET_PART_NAME = "{fk-target}";
    
    default String getPartName() {
        return "{fk}";
    }
    
    String getKeyTable();
    
    String getTargetTable();
    
    ValuedModelPart getKeyPart();
    
    ValuedModelPart getTargetPart();
    
    boolean isKeyPart(final ValuedModelPart p0);
    
    default ValuedModelPart getPart(final Nature nature) {
        if (nature == Nature.KEY) {
            return this.getKeyPart();
        }
        return this.getTargetPart();
    }
    
    Side getKeySide();
    
    Side getTargetSide();
    
    default Side getSide(final Nature nature) {
        if (nature == Nature.KEY) {
            return this.getKeySide();
        }
        return this.getTargetSide();
    }
    
    default String getContainingTableExpression() {
        return this.getKeyTable();
    }
    
    int compare(final Object p0, final Object p1);
    
    DomainResult<?> createKeyDomainResult(final NavigablePath p0, final TableGroup p1, final FetchParent p2, final DomainResultCreationState p3);
    
    DomainResult<?> createKeyDomainResult(final NavigablePath p0, final TableGroup p1, final Nature p2, final FetchParent p3, final DomainResultCreationState p4);
    
    DomainResult<?> createTargetDomainResult(final NavigablePath p0, final TableGroup p1, final FetchParent p2, final DomainResultCreationState p3);
    
     <T> DomainResult<T> createDomainResult(final NavigablePath p0, final TableGroup p1, final String p2, final DomainResultCreationState p3);
    
    Predicate generateJoinPredicate(final TableGroup p0, final TableGroup p1, final SqlAstCreationState p2);
    
    Predicate generateJoinPredicate(final TableReference p0, final TableReference p1, final SqlAstCreationState p2);
    
    boolean isSimpleJoinPredicate(final Predicate p0);
    
    SelectableMapping getSelectable(final int p0);
    
    default int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return this.visitKeySelectables(offset, consumer);
    }
    
    default Object getAssociationKeyFromSide(final Object targetObject, final Nature nature, final SharedSessionContractImplementor session) {
        return this.getAssociationKeyFromSide(targetObject, this.getSide(nature), session);
    }
    
    Object getAssociationKeyFromSide(final Object p0, final Side p1, final SharedSessionContractImplementor p2);
    
    int visitKeySelectables(final int p0, final SelectableConsumer p1);
    
    default int visitKeySelectables(final SelectableConsumer consumer) {
        return this.visitKeySelectables(0, consumer);
    }
    
    int visitTargetSelectables(final int p0, final SelectableConsumer p1);
    
    default int visitTargetSelectables(final SelectableConsumer consumer) {
        return this.visitTargetSelectables(0, consumer);
    }
    
    ForeignKeyDescriptor withKeySelectionMapping(final ManagedMappingType p0, final TableGroupProducer p1, final IntFunction<SelectableMapping> p2, final MappingModelCreationProcess p3);
    
    ForeignKeyDescriptor withTargetPart(final ValuedModelPart p0);
    
    AssociationKey getAssociationKey();
    
    boolean hasConstraint();
    
    boolean isEmbedded();
    
    public enum Nature
    {
        KEY, 
        TARGET;
        
        public Nature inverse() {
            return (this == Nature.KEY) ? Nature.TARGET : Nature.KEY;
        }
    }
    
    public interface Side
    {
        Nature getNature();
        
        ValuedModelPart getModelPart();
    }
}
