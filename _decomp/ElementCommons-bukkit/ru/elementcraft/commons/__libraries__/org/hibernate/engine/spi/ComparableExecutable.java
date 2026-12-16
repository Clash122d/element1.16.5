// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.Executable;

public interface ComparableExecutable extends Executable, Comparable<ComparableExecutable>, Serializable
{
    String getPrimarySortClassifier();
    
    Object getSecondarySortIndex();
}
