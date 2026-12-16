// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ImplicitDatabaseObjectNamingStrategy
{
    public static final String DEF_SEQUENCE = "hibernate_sequence";
    
    QualifiedName determineSequenceName(final Identifier p0, final Identifier p1, final Map<?, ?> p2, final ServiceRegistry p3);
    
    QualifiedName determineTableName(final Identifier p0, final Identifier p1, final Map<?, ?> p2, final ServiceRegistry p3);
}
