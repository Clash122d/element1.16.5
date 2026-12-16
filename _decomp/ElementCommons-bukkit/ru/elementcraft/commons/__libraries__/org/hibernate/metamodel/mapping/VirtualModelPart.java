// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface VirtualModelPart extends ModelPart
{
    default boolean isVirtual() {
        return true;
    }
}
