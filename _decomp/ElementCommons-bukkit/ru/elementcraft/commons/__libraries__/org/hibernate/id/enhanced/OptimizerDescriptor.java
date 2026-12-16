// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

public interface OptimizerDescriptor
{
    boolean isPooled();
    
    String getExternalName();
    
    Class<? extends Optimizer> getOptimizerClass() throws ClassNotFoundException;
}
