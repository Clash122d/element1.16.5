// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import java.util.Map;

public class Any extends SimpleValue
{
    private final MetaValue metaMapping;
    private final SimpleValue keyMapping;
    private BasicValue discriminatorDescriptor;
    private BasicValue keyDescriptor;
    private Map<Object, String> metaValueToEntityNameMap;
    private boolean lazy;
    private AnyType resolvedType;
    
    public Any(final MetadataBuildingContext buildingContext, final Table table) {
        this(buildingContext, table, false);
    }
    
    public Any(final MetadataBuildingContext buildingContext, final Table table, final boolean annotations) {
        super(buildingContext, table);
        this.lazy = true;
        if (!annotations) {
            (this.metaMapping = new MetaValue(this::applySelectableToSuper, buildingContext, table)).setTypeName("string");
            this.keyMapping = new KeyValue(this::applySelectableToSuper, buildingContext, table);
        }
        else {
            this.metaMapping = null;
            this.keyMapping = null;
        }
    }
    
    public Any(final Any original) {
        super(original);
        this.lazy = true;
        this.metaMapping = ((original.metaMapping == null) ? null : original.metaMapping.copy());
        this.keyMapping = ((original.keyMapping == null) ? null : ((SimpleValue)original.keyMapping.copy()));
        this.discriminatorDescriptor = ((original.discriminatorDescriptor == null) ? null : original.discriminatorDescriptor.copy());
        this.keyDescriptor = ((original.keyDescriptor == null) ? null : original.keyDescriptor.copy());
        this.metaValueToEntityNameMap = ((original.metaValueToEntityNameMap == null) ? null : new HashMap<Object, String>(original.metaValueToEntityNameMap));
        this.lazy = original.lazy;
    }
    
    @Override
    public Any copy() {
        return new Any(this);
    }
    
    public void addSelectable(final Selectable selectable) {
        if (selectable == null) {
            return;
        }
        if (selectable instanceof Column) {
            super.justAddColumn((Column)selectable);
        }
        else {
            super.justAddFormula((Formula)selectable);
        }
    }
    
    private void applySelectableToSuper(final Selectable selectable) {
        if (selectable instanceof Column) {
            super.justAddColumn((Column)selectable);
        }
        else {
            assert selectable instanceof Formula;
            super.justAddFormula((Formula)selectable);
        }
    }
    
    public BasicValue getDiscriminatorDescriptor() {
        return this.discriminatorDescriptor;
    }
    
    public BasicValue getKeyDescriptor() {
        return this.keyDescriptor;
    }
    
    public MetaValue getMetaMapping() {
        return this.metaMapping;
    }
    
    public SimpleValue getKeyMapping() {
        return this.keyMapping;
    }
    
    public String getIdentifierType() {
        return this.keyMapping.getTypeName();
    }
    
    public void setIdentifierType(final String identifierType) {
        this.keyMapping.setTypeName(identifierType);
    }
    
    @Override
    public AnyType getType() throws MappingException {
        if (this.resolvedType == null) {
            Type discriminatorType;
            if (this.discriminatorDescriptor != null) {
                discriminatorType = this.discriminatorDescriptor.getType();
            }
            else {
                discriminatorType = this.metaMapping.getType();
            }
            Type identifierType;
            if (this.keyDescriptor != null) {
                identifierType = this.keyDescriptor.getType();
            }
            else {
                identifierType = this.keyMapping.getType();
            }
            this.resolvedType = MappingHelper.anyMapping(discriminatorType, identifierType, this.metaValueToEntityNameMap, this.isLazy(), this.getBuildingContext());
        }
        return this.resolvedType;
    }
    
    @Override
    public void addColumn(final Column column) {
        this.applySelectableLocally(column);
    }
    
    @Override
    public void addColumn(final Column column, final boolean isInsertable, final boolean isUpdatable) {
        this.applySelectableLocally(column);
    }
    
    @Override
    public void addFormula(final Formula formula) {
        this.applySelectableLocally(formula);
    }
    
    private void applySelectableLocally(final Selectable selectable) {
        if (this.discriminatorDescriptor == null && this.getColumnSpan() == 0) {
            if (selectable instanceof Column) {
                this.metaMapping.addColumn((Column)selectable);
            }
            else {
                assert selectable instanceof Formula;
                this.metaMapping.addFormula((Formula)selectable);
            }
        }
        else if (selectable instanceof Column) {
            this.keyMapping.addColumn((Column)selectable);
        }
        else {
            assert selectable instanceof Formula;
            this.keyMapping.addFormula((Formula)selectable);
        }
    }
    
    public String getMetaType() {
        return this.metaMapping.typeName;
    }
    
    public void setMetaType(final String type) {
        this.metaMapping.setTypeName(type);
    }
    
    public Map<Object, String> getMetaValues() {
        return this.metaValueToEntityNameMap;
    }
    
    public void setMetaValues(final Map metaValueToEntityNameMap) {
        this.metaValueToEntityNameMap = metaValueToEntityNameMap;
    }
    
    public boolean isLazy() {
        return this.lazy;
    }
    
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) throws MappingException {
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean isSame(final SimpleValue other) {
        return other instanceof Any && this.isSame((Any)other);
    }
    
    public boolean isSame(final Any other) {
        return super.isSame(other) && Objects.equals(this.getTypeNameOrNull(this.keyMapping), this.getTypeNameOrNull(other.keyMapping)) && Objects.equals(this.getTypeNameOrNull(this.metaMapping), this.getTypeNameOrNull(other.metaMapping)) && Objects.equals(this.metaValueToEntityNameMap, other.metaValueToEntityNameMap) && this.lazy == other.lazy;
    }
    
    private String getTypeNameOrNull(final SimpleValue simpleValue) {
        return (simpleValue != null) ? simpleValue.getTypeName() : null;
    }
    
    @Override
    public boolean isValid(final Mapping mapping) throws MappingException {
        if (this.discriminatorDescriptor != null) {
            return this.discriminatorDescriptor.isValid(mapping) && this.keyDescriptor.isValid(mapping);
        }
        return this.metaMapping.isValid(mapping) && this.keyMapping.isValid(mapping);
    }
    
    private static String columnName(final Column column, final MetadataBuildingContext buildingContext) {
        final JdbcServices jdbcServices = buildingContext.getBootstrapContext().getServiceRegistry().requireService(JdbcServices.class);
        return column.getQuotedName(jdbcServices.getDialect());
    }
    
    public void setDiscriminator(final BasicValue discriminatorDescriptor) {
        this.discriminatorDescriptor = discriminatorDescriptor;
        if (discriminatorDescriptor.getColumn() instanceof Column) {
            this.justAddColumn((Column)discriminatorDescriptor.getColumn(), discriminatorDescriptor.isColumnInsertable(0), discriminatorDescriptor.isColumnUpdateable(0));
        }
        else {
            this.justAddFormula((Formula)discriminatorDescriptor.getColumn());
        }
    }
    
    public void setDiscriminatorValueMappings(final Map<Object, Class<?>> discriminatorValueMappings) {
        this.metaValueToEntityNameMap = new HashMap<Object, String>();
        discriminatorValueMappings.forEach((value, entity) -> this.metaValueToEntityNameMap.put(value, entity.getName()));
    }
    
    public void setKey(final BasicValue keyDescriptor) {
        this.keyDescriptor = keyDescriptor;
        if (keyDescriptor.getColumn() instanceof Column) {
            this.justAddColumn((Column)keyDescriptor.getColumn(), keyDescriptor.isColumnInsertable(0), keyDescriptor.isColumnUpdateable(0));
        }
        else {
            this.justAddFormula((Formula)keyDescriptor.getColumn());
        }
    }
    
    public static class MetaValue extends SimpleValue
    {
        private String typeName;
        private String columnName;
        private final Consumer<Selectable> selectableConsumer;
        
        public MetaValue(final Consumer<Selectable> selectableConsumer, final MetadataBuildingContext buildingContext) {
            super(buildingContext);
            this.selectableConsumer = selectableConsumer;
        }
        
        public MetaValue(final Consumer<Selectable> selectableConsumer, final MetadataBuildingContext buildingContext, final Table table) {
            super(buildingContext, table);
            this.selectableConsumer = selectableConsumer;
        }
        
        private MetaValue(final MetaValue original) {
            super(original);
            this.typeName = original.typeName;
            this.columnName = original.columnName;
            this.selectableConsumer = original.selectableConsumer;
        }
        
        @Override
        public MetaValue copy() {
            return new MetaValue(this);
        }
        
        @Override
        public Type getType() throws MappingException {
            return this.getMetadata().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(this.typeName);
        }
        
        @Override
        public String getTypeName() {
            return this.typeName;
        }
        
        @Override
        public void setTypeName(final String typeName) {
            this.typeName = typeName;
        }
        
        public String getColumnName() {
            return this.columnName;
        }
        
        @Override
        public void addColumn(final Column column) {
            if (this.columnName != null) {
                throw new MappingException("ANY discriminator already contained column");
            }
            super.addColumn(column);
            this.columnName = Any.columnName(column, this.getBuildingContext());
            this.selectableConsumer.accept(column);
            column.setValue(this);
        }
        
        @Override
        public void addColumn(final Column column, final boolean isInsertable, final boolean isUpdatable) {
            if (this.columnName != null) {
                throw new MappingException("ANY discriminator already contained column");
            }
            super.addColumn(column, isInsertable, isUpdatable);
            this.columnName = Any.columnName(column, this.getBuildingContext());
            this.selectableConsumer.accept(column);
            column.setValue(this);
        }
        
        @Override
        public void addFormula(final Formula formula) {
            if (this.columnName != null) {
                throw new MappingException("ANY discriminator already contained column");
            }
            super.addFormula(formula);
            this.columnName = formula.getFormula();
            this.selectableConsumer.accept(formula);
        }
        
        @Override
        public boolean isValid(final Mapping mapping) {
            return this.columnName != null && this.getType().getColumnSpan(mapping) == 1;
        }
    }
    
    public static class KeyValue extends SimpleValue
    {
        private String typeName;
        private final Consumer<Selectable> selectableConsumer;
        
        public KeyValue(final Consumer<Selectable> selectableConsumer, final MetadataBuildingContext buildingContext) {
            super(buildingContext);
            this.selectableConsumer = selectableConsumer;
        }
        
        public KeyValue(final Consumer<Selectable> selectableConsumer, final MetadataBuildingContext buildingContext, final Table table) {
            super(buildingContext, table);
            this.selectableConsumer = selectableConsumer;
        }
        
        private KeyValue(final KeyValue original) {
            super(original);
            this.typeName = original.typeName;
            this.selectableConsumer = original.selectableConsumer;
        }
        
        @Override
        public KeyValue copy() {
            return new KeyValue(this);
        }
        
        @Override
        public Type getType() throws MappingException {
            return this.getMetadata().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(this.typeName);
        }
        
        @Override
        public String getTypeName() {
            return this.typeName;
        }
        
        @Override
        public void setTypeName(final String typeName) {
            this.typeName = typeName;
        }
        
        @Override
        public void addColumn(final Column column) {
            super.addColumn(column);
            this.selectableConsumer.accept(column);
        }
        
        @Override
        public void addColumn(final Column column, final boolean isInsertable, final boolean isUpdatable) {
            super.addColumn(column, isInsertable, isUpdatable);
            this.selectableConsumer.accept(column);
        }
        
        @Override
        public void addFormula(final Formula formula) {
            super.addFormula(formula);
            this.selectableConsumer.accept(formula);
        }
        
        @Override
        public boolean isValid(final Mapping mapping) throws MappingException {
            return super.isValid(mapping);
        }
    }
}
