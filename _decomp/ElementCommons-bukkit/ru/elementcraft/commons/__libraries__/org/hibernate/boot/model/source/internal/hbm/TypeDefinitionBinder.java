// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ConfigParameterContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTypeDefinitionType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class TypeDefinitionBinder
{
    private static final Logger log;
    
    public static void processTypeDefinition(final HbmLocalMetadataBuildingContext context, final JaxbHbmTypeDefinitionType typeDefinitionBinding) {
        final TypeDefinition definition = new TypeDefinition(typeDefinitionBinding.getName(), context.getBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class).classForName(typeDefinitionBinding.getClazz()), null, ConfigParameterHelper.extractConfigParameters(typeDefinitionBinding));
        if (TypeDefinitionBinder.log.isDebugEnabled()) {
            TypeDefinitionBinder.log.debugf("Processed type-definition : %s -> %s", definition.getName(), definition.getTypeImplementorClass().getName());
        }
        context.getMetadataCollector().getTypeDefinitionRegistry().register(definition);
    }
    
    static {
        log = Logger.getLogger(TypeDefinitionBinder.class);
    }
}
