// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result;

import java.util.List;

public interface ResultSetOutput extends Output
{
    List getResultList();
    
    Object getSingleResult();
}
