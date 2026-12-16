// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class ImplicitToOneJoinTableSecondPass implements SecondPass
{
    private final PropertyHolder propertyHolder;
    private final PropertyData inferredData;
    private final MetadataBuildingContext context;
    private final AnnotatedJoinColumns joinColumns;
    private final JoinTable joinTable;
    private final NotFoundAction notFoundAction;
    private final ManyToOne value;
    
    public ImplicitToOneJoinTableSecondPass(final PropertyHolder propertyHolder, final PropertyData inferredData, final MetadataBuildingContext context, final AnnotatedJoinColumns joinColumns, final JoinTable joinTable, final NotFoundAction notFoundAction, final ManyToOne value) {
        this.propertyHolder = propertyHolder;
        this.inferredData = inferredData;
        this.context = context;
        this.joinColumns = joinColumns;
        this.joinTable = joinTable;
        this.notFoundAction = notFoundAction;
        this.value = value;
    }
    
    private void inferJoinTableName(final TableBinder tableBinder, final Map<String, PersistentClass> persistentClasses) {
        if (StringHelper.isEmpty(tableBinder.getName())) {
            final PersistentClass owner = this.propertyHolder.getPersistentClass();
            final InFlightMetadataCollector collector = this.context.getMetadataCollector();
            final PersistentClass targetEntity = persistentClasses.get(ToOneBinder.getReferenceEntityName(this.inferredData, this.context));
            tableBinder.setDefaultName(owner.getClassName(), owner.getEntityName(), owner.getJpaEntityName(), collector.getLogicalTableName(owner.getTable()), (targetEntity != null) ? targetEntity.getClassName() : null, (targetEntity != null) ? targetEntity.getEntityName() : null, (targetEntity != null) ? targetEntity.getJpaEntityName() : null, (targetEntity != null) ? collector.getLogicalTableName(targetEntity.getTable()) : null, this.joinColumns.getPropertyName());
        }
    }
    
    private TableBinder createTableBinder() {
        final TableBinder tableBinder = new TableBinder();
        tableBinder.setBuildingContext(this.context);
        if (!this.joinTable.schema().isEmpty()) {
            tableBinder.setSchema(this.joinTable.schema());
        }
        if (!this.joinTable.catalog().isEmpty()) {
            tableBinder.setCatalog(this.joinTable.catalog());
        }
        if (!this.joinTable.name().isEmpty()) {
            tableBinder.setName(this.joinTable.name());
        }
        tableBinder.setUniqueConstraints(this.joinTable.uniqueConstraints());
        tableBinder.setJpaIndex(this.joinTable.indexes());
        return tableBinder;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) {
        final TableBinder tableBinder = this.createTableBinder();
        this.inferJoinTableName(tableBinder, persistentClasses);
        final Table table = tableBinder.bind();
        this.value.setTable(table);
        final Join join = this.propertyHolder.addJoin(this.joinTable, table, true);
        if (this.notFoundAction != null) {
            join.disableForeignKeyCreation();
        }
        for (final AnnotatedJoinColumn joinColumn : this.joinColumns.getJoinColumns()) {
            joinColumn.setExplicitTableName(join.getTable().getName());
        }
    }
}
