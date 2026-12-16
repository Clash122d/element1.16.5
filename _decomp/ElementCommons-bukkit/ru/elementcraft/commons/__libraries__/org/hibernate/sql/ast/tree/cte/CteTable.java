// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Association;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.CteTupleTableGroupProducer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleTableGroupProducer;

public class CteTable
{
    private final String cteName;
    private final AnonymousTupleTableGroupProducer tableGroupProducer;
    private final List<CteColumn> cteColumns;
    
    public CteTable(final String cteName, final List<CteColumn> cteColumns) {
        this(cteName, null, cteColumns);
    }
    
    public CteTable(final String cteName, final CteTupleTableGroupProducer tableGroupProducer) {
        this(cteName, tableGroupProducer, tableGroupProducer.determineCteColumns());
    }
    
    private CteTable(final String cteName, final AnonymousTupleTableGroupProducer tableGroupProducer, final List<CteColumn> cteColumns) {
        assert cteName != null;
        this.cteName = cteName;
        this.tableGroupProducer = tableGroupProducer;
        this.cteColumns = List.copyOf((Collection<? extends CteColumn>)cteColumns);
    }
    
    public String getTableExpression() {
        return this.cteName;
    }
    
    public AnonymousTupleTableGroupProducer getTableGroupProducer() {
        return this.tableGroupProducer;
    }
    
    public List<CteColumn> getCteColumns() {
        return this.cteColumns;
    }
    
    public CteTable withName(final String name) {
        return new CteTable(name, this.tableGroupProducer, this.cteColumns);
    }
    
    public static CteTable createIdTable(final String cteName, final EntityMappingType entityDescriptor) {
        final int numberOfColumns = entityDescriptor.getIdentifierMapping().getJdbcTypeCount();
        final List<CteColumn> columns = new ArrayList<CteColumn>(numberOfColumns);
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        String idName;
        if (identifierMapping instanceof SingleAttributeIdentifierMapping) {
            idName = ((SingleAttributeIdentifierMapping)identifierMapping).getAttributeName();
        }
        else {
            idName = "id";
        }
        final String prefix = idName;
        final EntityIdentifierMapping modelPart = identifierMapping;
        final List<CteColumn> obj = columns;
        Objects.requireNonNull((ArrayList)obj);
        forEachCteColumn(prefix, modelPart, (Consumer<CteColumn>)obj::add);
        return new CteTable(cteName, columns);
    }
    
    public static CteTable createEntityTable(final String cteName, final EntityMappingType entityDescriptor) {
        final int numberOfColumns = entityDescriptor.getIdentifierMapping().getJdbcTypeCount();
        final List<CteColumn> columns = new ArrayList<CteColumn>(numberOfColumns);
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        String idName;
        if (identifierMapping instanceof SingleAttributeIdentifierMapping) {
            idName = ((SingleAttributeIdentifierMapping)identifierMapping).getAttributeName();
        }
        else {
            idName = "id";
        }
        final String prefix = idName;
        final EntityIdentifierMapping modelPart = identifierMapping;
        final List<CteColumn> obj = columns;
        Objects.requireNonNull((ArrayList)obj);
        forEachCteColumn(prefix, modelPart, (Consumer<CteColumn>)obj::add);
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        if (discriminatorMapping != null && discriminatorMapping.hasPhysicalColumn() && !discriminatorMapping.isFormula()) {
            final String prefix2 = "class";
            final EntityDiscriminatorMapping modelPart2 = discriminatorMapping;
            final List<CteColumn> obj2 = columns;
            Objects.requireNonNull((ArrayList)obj2);
            forEachCteColumn(prefix2, modelPart2, (Consumer<CteColumn>)obj2::add);
        }
        entityDescriptor.visitSubTypeAttributeMappings(attribute -> {
            if (!(attribute instanceof PluralAttributeMapping)) {
                attribute.getAttributeName();
                Objects.requireNonNull(columns);
                final String prefix3;
                forEachCteColumn(prefix3, attribute, columns::add);
            }
            return;
        });
        columns.add(new CteColumn("rn_", entityDescriptor.getEntityPersister().getFactory().getTypeConfiguration().getBasicTypeForJavaType(Integer.class)));
        return new CteTable(cteName, columns);
    }
    
    public static void forEachCteColumn(final String prefix, final ModelPart modelPart, final Consumer<CteColumn> consumer) {
        if (modelPart instanceof BasicValuedMapping) {
            consumer.accept(new CteColumn(prefix, ((BasicValuedMapping)modelPart).getJdbcMapping()));
        }
        else if (modelPart instanceof EntityValuedModelPart) {
            final EntityValuedModelPart entityPart = (EntityValuedModelPart)modelPart;
            ModelPart targetPart;
            if (modelPart instanceof Association) {
                final Association association = (Association)modelPart;
                if (association.getForeignKeyDescriptor() == null) {
                    throw new IllegalStateException("ForeignKeyDescriptor not ready for [" + association.getPartName() + "] on entity: " + modelPart.findContainingEntityMapping().getEntityName());
                }
                if (association.getSideNature() != ForeignKeyDescriptor.Nature.KEY) {
                    return;
                }
                targetPart = association.getForeignKeyDescriptor().getTargetPart();
            }
            else {
                targetPart = entityPart.getEntityMappingType().getIdentifierMapping();
            }
            forEachCteColumn(prefix + "_" + entityPart.getPartName(), targetPart, consumer);
        }
        else if (modelPart instanceof DiscriminatedAssociationModelPart) {
            final DiscriminatedAssociationModelPart discriminatedPart = (DiscriminatedAssociationModelPart)modelPart;
            final String newPrefix = prefix + "_" + discriminatedPart.getPartName();
            forEachCteColumn(newPrefix + "discriminator", (ModelPart)discriminatedPart.getDiscriminatorPart(), consumer);
            forEachCteColumn(newPrefix + "key", (ModelPart)discriminatedPart.getKeyPart(), consumer);
        }
        else {
            final EmbeddableValuedModelPart embeddablePart = (EmbeddableValuedModelPart)modelPart;
            final AttributeMappingsList attributeMappings = embeddablePart.getEmbeddableTypeDescriptor().getAttributeMappings();
            for (int i = 0; i < attributeMappings.size(); ++i) {
                final AttributeMapping mapping = attributeMappings.get(i);
                if (!(mapping instanceof PluralAttributeMapping)) {
                    forEachCteColumn(prefix + "_" + mapping.getAttributeName(), (ModelPart)mapping, consumer);
                }
            }
        }
    }
    
    public static int determineModelPartStartIndex(final EntityPersister entityDescriptor, final ModelPart modelPart) {
        int offset = 0;
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        if (modelPart == identifierMapping) {
            return offset;
        }
        offset += identifierMapping.getJdbcTypeCount();
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        if (discriminatorMapping != null) {
            if (modelPart == discriminatorMapping) {
                return offset;
            }
            offset += discriminatorMapping.getJdbcTypeCount();
        }
        final AttributeMappingsList attributeMappings = entityDescriptor.getAttributeMappings();
        for (int i = 0; i < attributeMappings.size(); ++i) {
            final AttributeMapping attribute = attributeMappings.get(i);
            if (!(attribute instanceof PluralAttributeMapping)) {
                final int result = determineModelPartStartIndex(offset, attribute, modelPart);
                if (result < 0) {
                    return -result;
                }
                offset = result;
            }
        }
        return -1;
    }
    
    private static int determineModelPartStartIndex(int offset, final ModelPart modelPart, final ModelPart modelPartToFind) {
        if (modelPart == modelPartToFind) {
            return -offset;
        }
        if (modelPart instanceof EntityValuedModelPart) {
            ModelPart keyPart;
            if (modelPart instanceof Association) {
                keyPart = ((Association)modelPart).getForeignKeyDescriptor();
            }
            else {
                keyPart = ((EntityValuedModelPart)modelPart).getEntityMappingType().getIdentifierMapping();
            }
            return determineModelPartStartIndex(offset, keyPart, modelPartToFind);
        }
        if (modelPart instanceof EmbeddableValuedModelPart) {
            final EmbeddableValuedModelPart embeddablePart = (EmbeddableValuedModelPart)modelPart;
            final AttributeMappingsList attributeMappings = embeddablePart.getEmbeddableTypeDescriptor().getAttributeMappings();
            for (int i = 0; i < attributeMappings.size(); ++i) {
                final AttributeMapping mapping = attributeMappings.get(i);
                final int result = determineModelPartStartIndex(offset, mapping, modelPartToFind);
                if (result < 0) {
                    return result;
                }
                offset = result;
            }
            return offset;
        }
        return offset + modelPart.getJdbcTypeCount();
    }
}
