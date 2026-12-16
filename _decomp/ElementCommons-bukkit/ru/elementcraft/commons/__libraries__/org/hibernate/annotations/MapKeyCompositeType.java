// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;

public @interface MapKeyCompositeType {
    Class<? extends CompositeUserType<?>> value();
}
