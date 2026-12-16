// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;

public class CustomOptimizerDescriptor implements OptimizerDescriptor
{
    private final String className;
    
    CustomOptimizerDescriptor(final String className) {
        this.className = className;
    }
    
    @Override
    public boolean isPooled() {
        return false;
    }
    
    @Override
    public String getExternalName() {
        return this.className;
    }
    
    @Override
    public Class<? extends Optimizer> getOptimizerClass() throws ClassNotFoundException {
        return (Class<? extends Optimizer>)ReflectHelper.classForName(this.className);
    }
}
