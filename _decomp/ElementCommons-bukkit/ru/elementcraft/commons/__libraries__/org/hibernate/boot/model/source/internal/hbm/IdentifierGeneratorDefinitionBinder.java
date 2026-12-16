// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIdentifierGeneratorDefinitionType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class IdentifierGeneratorDefinitionBinder
{
    private static final Logger log;
    
    public static void processIdentifierGeneratorDefinition(final HbmLocalMetadataBuildingContext context, final JaxbHbmIdentifierGeneratorDefinitionType identifierGenerator) {
        IdentifierGeneratorDefinitionBinder.log.debugf("Processing <identifier-generator/> : %s", identifierGenerator.getName());
        context.getMetadataCollector().addIdentifierGenerator(new IdentifierGeneratorDefinition(identifierGenerator.getName(), identifierGenerator.getClazz()));
    }
    
    static {
        log = Logger.getLogger(IdentifierGeneratorDefinitionBinder.class);
    }
}
