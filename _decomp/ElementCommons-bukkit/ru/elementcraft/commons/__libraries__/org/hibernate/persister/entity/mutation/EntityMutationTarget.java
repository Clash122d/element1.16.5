// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertGeneratedIdentifierDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;

@Incubating
public interface EntityMutationTarget extends MutationTarget<EntityTableMapping>
{
    EntityMappingType getTargetPart();
    
    EntityTableMapping getIdentifierTableMapping();
    
    ModelPart getIdentifierDescriptor();
    
    boolean hasSkippableTables();
    
    @Deprecated(forRemoval = true, since = "6.5")
    default InsertGeneratedIdentifierDelegate getIdentityInsertDelegate() {
        final GeneratedValuesMutationDelegate insertDelegate = this.getInsertDelegate();
        if (insertDelegate instanceof InsertGeneratedIdentifierDelegate) {
            return (InsertGeneratedIdentifierDelegate)insertDelegate;
        }
        return null;
    }
    
    GeneratedValuesMutationDelegate getInsertDelegate();
    
    GeneratedValuesMutationDelegate getUpdateDelegate();
    
    default GeneratedValuesMutationDelegate getMutationDelegate(final MutationType mutationType) {
        switch (mutationType) {
            case INSERT: {
                return this.getInsertDelegate();
            }
            case UPDATE: {
                return this.getUpdateDelegate();
            }
            default: {
                return null;
            }
        }
    }
}
