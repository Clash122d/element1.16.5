// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

public enum CascadeType
{
    ALL, 
    PERSIST, 
    MERGE, 
    REMOVE, 
    REFRESH, 
    DETACH, 
    LOCK, 
    @Deprecated
    DELETE, 
    @Deprecated
    SAVE_UPDATE, 
    @Deprecated
    REPLICATE, 
    @Internal
    DELETE_ORPHAN;
}
