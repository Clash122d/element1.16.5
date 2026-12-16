// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;

public interface GenerationTypeStrategy
{
    IdentifierGenerator createIdentifierGenerator(final GenerationType p0, final String p1, final JavaType<?> p2, final Properties p3, final GeneratorDefinitionResolver p4, final ServiceRegistry p5);
}
