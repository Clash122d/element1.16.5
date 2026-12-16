// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;

@Incubating
public interface CustomIdGeneratorCreationContext extends GeneratorCreationContext
{
    IdentifierGeneratorFactory getIdentifierGeneratorFactory();
    
    RootClass getRootClass();
}
