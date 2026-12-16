// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.HintsCollector;
import java.util.Set;

public interface AvailableHints extends HibernateHints, SpecHints
{
    default Set<String> getDefinedHints() {
        return HintsCollector.getDefinedHints();
    }
}
