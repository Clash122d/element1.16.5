// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;

public interface GeneratedValues
{
    void addGeneratedValue(final ModelPart p0, final Object p1);
    
    Object getGeneratedValue(final ModelPart p0);
    
    List<Object> getGeneratedValues(final List<? extends ModelPart> p0);
}
