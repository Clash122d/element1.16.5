// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.GeneratorDefinitionResolver;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.GenerationTypeStrategy;

public class AutoGenerationTypeStrategy implements GenerationTypeStrategy
{
    public static final AutoGenerationTypeStrategy INSTANCE;
    
    @Override
    public IdentifierGenerator createIdentifierGenerator(final GenerationType generationType, final String generatorName, final JavaType<?> javaType, final Properties config, final GeneratorDefinitionResolver definitionResolver, final ServiceRegistry serviceRegistry) {
        assert generationType == GenerationType.AUTO;
        throw new UnsupportedOperationException("`" + this.getClass().getName() + "#createIdentifierGenerator not yet implemented");
    }
    
    static {
        INSTANCE = new AutoGenerationTypeStrategy();
    }
}
