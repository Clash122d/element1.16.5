// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class IdGeneratorResolverSecondPass implements SecondPass
{
    private final SimpleValue id;
    private final XProperty idXProperty;
    private final String generatorType;
    private final String generatorName;
    private final MetadataBuildingContext buildingContext;
    private IdentifierGeneratorDefinition localIdentifierGeneratorDefinition;
    
    public IdGeneratorResolverSecondPass(final SimpleValue id, final XProperty idXProperty, final String generatorType, final String generatorName, final MetadataBuildingContext buildingContext) {
        this.id = id;
        this.idXProperty = idXProperty;
        this.generatorType = generatorType;
        this.generatorName = generatorName;
        this.buildingContext = buildingContext;
    }
    
    public IdGeneratorResolverSecondPass(final SimpleValue id, final XProperty idXProperty, final String generatorType, final String generatorName, final MetadataBuildingContext buildingContext, final IdentifierGeneratorDefinition localIdentifierGeneratorDefinition) {
        this(id, idXProperty, generatorType, generatorName, buildingContext);
        this.localIdentifierGeneratorDefinition = localIdentifierGeneratorDefinition;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> idGeneratorDefinitionMap) throws MappingException {
        GeneratorBinder.makeIdGenerator(this.id, this.idXProperty, this.generatorType, this.generatorName, this.buildingContext, this.localIdentifierGeneratorDefinition);
    }
}
