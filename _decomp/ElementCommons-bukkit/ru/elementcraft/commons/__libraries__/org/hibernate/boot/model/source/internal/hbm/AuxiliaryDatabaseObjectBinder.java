// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDialectScopeType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SimpleAuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAuxiliaryDatabaseObjectType;

public class AuxiliaryDatabaseObjectBinder
{
    public static void processAuxiliaryDatabaseObject(final HbmLocalMetadataBuildingContext context, final JaxbHbmAuxiliaryDatabaseObjectType auxDbObjectMapping) {
        AuxiliaryDatabaseObject auxDbObject;
        if (auxDbObjectMapping.getDefinition() != null) {
            final String auxDbObjectImplClass = auxDbObjectMapping.getDefinition().getClazz();
            try {
                auxDbObject = context.getBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class).classForName(auxDbObjectImplClass).newInstance();
            }
            catch (final ClassLoadingException cle) {
                throw cle;
            }
            catch (final Exception e) {
                throw new MappingException(String.format("Unable to instantiate custom AuxiliaryDatabaseObject class [%s]", auxDbObjectImplClass), context.getOrigin());
            }
        }
        else {
            auxDbObject = new SimpleAuxiliaryDatabaseObject(context.getMetadataCollector().getDatabase().getDefaultNamespace(), auxDbObjectMapping.getCreate(), auxDbObjectMapping.getDrop(), null);
        }
        if (!auxDbObjectMapping.getDialectScope().isEmpty() && auxDbObject instanceof AuxiliaryDatabaseObject.Expandable) {
            final AuxiliaryDatabaseObject.Expandable expandable = (AuxiliaryDatabaseObject.Expandable)auxDbObject;
            for (final JaxbHbmDialectScopeType dialectScopeBinding : auxDbObjectMapping.getDialectScope()) {
                expandable.addDialectScope(dialectScopeBinding.getName());
            }
        }
        context.getMetadataCollector().getDatabase().addAuxiliaryDatabaseObject(auxDbObject);
    }
}
