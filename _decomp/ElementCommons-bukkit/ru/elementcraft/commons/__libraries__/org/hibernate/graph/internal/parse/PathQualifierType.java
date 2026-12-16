// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.parse;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.DomainModelHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotContainSubGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;

public enum PathQualifierType
{
    KEY((attributeNode, subTypeName, sessionFactory) -> attributeNode.makeKeySubGraph(resolveSubTypeManagedType(attributeNode.getAttributeDescriptor().getKeyGraphType(), subTypeName, sessionFactory.getJpaMetamodel()))), 
    VALUE((attributeNode, subTypeName, sessionFactory) -> attributeNode.makeSubGraph(resolveSubTypeManagedType(attributeNode.getAttributeDescriptor().getValueGraphType(), subTypeName, sessionFactory.getJpaMetamodel())));
    
    private final SubGraphGenerator subGraphCreator;
    
    private static ManagedDomainType resolveSubTypeManagedType(final DomainType<?> graphType, final String subTypeName, final JpaMetamodelImplementor metamodel) {
        if (!(graphType instanceof ManagedDomainType)) {
            throw new CannotContainSubGraphException("The given type [" + graphType + "] is not a ManagedType");
        }
        ManagedDomainType managedType = (ManagedDomainType)graphType;
        if (subTypeName != null) {
            managedType = DomainModelHelper.resolveSubType((ManagedDomainType<Object>)managedType, subTypeName, metamodel);
        }
        return managedType;
    }
    
    private PathQualifierType(final SubGraphGenerator subGraphCreator) {
        this.subGraphCreator = subGraphCreator;
    }
    
    public SubGraphGenerator getSubGraphCreator() {
        return this.subGraphCreator;
    }
}
