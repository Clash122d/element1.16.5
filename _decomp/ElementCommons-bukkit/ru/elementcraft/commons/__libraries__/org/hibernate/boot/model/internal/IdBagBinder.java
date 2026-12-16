// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FractionalSeconds;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionId;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;

public class IdBagBinder extends BagBinder
{
    public IdBagBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, buildingContext);
    }
    
    @Override
    protected Collection createCollection(final PersistentClass owner) {
        return new IdentifierBag(this.getCustomTypeBeanResolver(), owner, this.getBuildingContext());
    }
    
    @Override
    protected boolean bindStarToManySecondPass(final Map<String, PersistentClass> persistentClasses) {
        final boolean result = super.bindStarToManySecondPass(persistentClasses);
        final CollectionId collectionIdAnn = this.property.getAnnotation(CollectionId.class);
        if (collectionIdAnn == null) {
            throw new MappingException("idbag mapping missing '@CollectionId' annotation");
        }
        final PropertyData propertyData = new WrappedInferredData(new PropertyInferredData(null, this.property, null, this.buildingContext.getBootstrapContext().getReflectionManager()), "id");
        final AnnotatedColumns idColumns = AnnotatedColumn.buildColumnsFromAnnotations(new Column[] { collectionIdAnn.column() }, null, Nullability.FORCED_NOT_NULL, this.propertyHolder, propertyData, Collections.emptyMap(), this.buildingContext);
        for (final AnnotatedColumn idColumn : idColumns.getColumns()) {
            idColumn.setNullable(false);
        }
        final BasicValueBinder valueBinder = new BasicValueBinder(BasicValueBinder.Kind.COLLECTION_ID, this.buildingContext);
        final Table table = this.collection.getCollectionTable();
        valueBinder.setTable(table);
        valueBinder.setColumns(idColumns);
        valueBinder.setType(this.property, this.getElementType(), null, null);
        final BasicValue id = valueBinder.make();
        ((IdentifierCollection)this.collection).setIdentifier(id);
        final String generator;
        final String namedGenerator = generator = collectionIdAnn.generator();
        switch (generator) {
            case "identity": {
                throw new MappingException("IDENTITY generation not supported for CollectionId");
            }
            case "assigned": {
                throw new MappingException("Assigned generation not supported for CollectionId");
            }
            case "native": {
                throw new MappingException("Native generation not supported for CollectionId");
            }
            default: {
                String generatorType;
                String generatorName;
                if ("sequence".equals(namedGenerator)) {
                    generatorType = namedGenerator;
                    generatorName = "";
                }
                else if ("increment".equals(namedGenerator)) {
                    generatorType = namedGenerator;
                    generatorName = "";
                }
                else {
                    generatorType = namedGenerator;
                    generatorName = namedGenerator;
                }
                id.setIdentifierGeneratorStrategy(generatorType);
                if (this.buildingContext.getBootstrapContext().getJpaCompliance().isGlobalGeneratorScopeEnabled()) {
                    final SecondPass secondPass = new IdGeneratorResolverSecondPass(id, this.property, generatorType, generatorName, this.getBuildingContext());
                    this.buildingContext.getMetadataCollector().addSecondPass(secondPass);
                }
                else {
                    GeneratorBinder.makeIdGenerator(id, this.property, generatorType, generatorName, this.getBuildingContext(), this.localGenerators);
                }
                return result;
            }
        }
    }
}
