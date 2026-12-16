// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;

public interface PluralTableGroup extends TableGroup
{
    PluralAttributeMapping getModelPart();
    
    TableGroup getElementTableGroup();
    
    TableGroup getIndexTableGroup();
    
    default TableGroup getTableGroup(final CollectionPart.Nature nature) {
        switch (nature) {
            case ELEMENT: {
                return this.getElementTableGroup();
            }
            case INDEX: {
                return this.getIndexTableGroup();
            }
            default: {
                throw new IllegalStateException("Could not find table group for: " + nature);
            }
        }
    }
}
