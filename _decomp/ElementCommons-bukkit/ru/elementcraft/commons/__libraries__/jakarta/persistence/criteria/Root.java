// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;

public interface Root<X> extends From<X, X>
{
    EntityType<X> getModel();
}
