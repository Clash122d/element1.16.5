// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface SoftDeletableModelPart extends ModelPartContainer
{
    SoftDeleteMapping getSoftDeleteMapping();
    
    TableDetails getSoftDeleteTableDetails();
}
