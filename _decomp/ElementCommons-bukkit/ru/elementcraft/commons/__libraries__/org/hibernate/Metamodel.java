// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;

@Deprecated(since = "6.0")
public interface Metamodel extends JpaMetamodel
{
    String[] getImplementors(final String p0);
}
