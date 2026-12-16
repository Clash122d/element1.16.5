// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile;

import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class Association
{
    private final EntityPersister owner;
    private final String associationPath;
    private final String role;
    
    public Association(final EntityPersister owner, final String associationPath) {
        this.owner = owner;
        this.associationPath = associationPath;
        this.role = owner.getEntityName() + "." + associationPath;
    }
    
    public EntityPersister getOwner() {
        return this.owner;
    }
    
    public String getAssociationPath() {
        return this.associationPath;
    }
    
    public String getRole() {
        return this.role;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "Association[" + this.role;
    }
}
