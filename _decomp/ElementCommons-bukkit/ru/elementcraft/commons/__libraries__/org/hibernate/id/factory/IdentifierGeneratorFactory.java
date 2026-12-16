// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.GeneratorDefinitionResolver;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@Incubating
public interface IdentifierGeneratorFactory extends Service
{
    @Incubating
    Generator createIdentifierGenerator(final GenerationType p0, final String p1, final String p2, final JavaType<?> p3, final Properties p4, final GeneratorDefinitionResolver p5);
    
    @Deprecated(since = "6.0")
    Generator createIdentifierGenerator(final String p0, final Type p1, final GeneratorCreationContext p2, final Properties p3);
    
    @Deprecated(since = "6.0")
    default Generator createIdentifierGenerator(final String strategy, final Type type, final Properties parameters) {
        return this.createIdentifierGenerator(strategy, type, null, parameters);
    }
}
