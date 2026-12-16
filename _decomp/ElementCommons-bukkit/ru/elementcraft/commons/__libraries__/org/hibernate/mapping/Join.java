// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Alias;
import java.io.Serializable;

public class Join implements AttributeContainer, Serializable
{
    private static final Alias PK_ALIAS;
    private final ArrayList<Property> properties;
    private final ArrayList<Property> declaredProperties;
    private Table table;
    private KeyValue key;
    private PersistentClass persistentClass;
    private boolean inverse;
    private boolean optional;
    private boolean disableForeignKeyCreation;
    private String customSQLInsert;
    private boolean customInsertCallable;
    private ExecuteUpdateResultCheckStyle insertCheckStyle;
    private String customSQLUpdate;
    private boolean customUpdateCallable;
    private ExecuteUpdateResultCheckStyle updateCheckStyle;
    private String customSQLDelete;
    private boolean customDeleteCallable;
    private ExecuteUpdateResultCheckStyle deleteCheckStyle;
    private Supplier<? extends Expectation> insertExpectation;
    private Supplier<? extends Expectation> updateExpectation;
    private Supplier<? extends Expectation> deleteExpectation;
    
    public Join() {
        this.properties = new ArrayList<Property>();
        this.declaredProperties = new ArrayList<Property>();
    }
    
    @Override
    public void addProperty(final Property property) {
        this.properties.add(property);
        this.declaredProperties.add(property);
        property.setPersistentClass(this.persistentClass);
    }
    
    @Override
    public boolean contains(final Property property) {
        return this.properties.contains(property);
    }
    
    public void addMappedSuperclassProperty(final Property property) {
        this.properties.add(property);
        property.setPersistentClass(this.persistentClass);
    }
    
    public List<Property> getDeclaredProperties() {
        return this.declaredProperties;
    }
    
    public List<Property> getProperties() {
        return this.properties;
    }
    
    public boolean containsProperty(final Property property) {
        return this.properties.contains(property);
    }
    
    @Deprecated(since = "6.0")
    public Iterator<Property> getPropertyIterator() {
        return this.properties.iterator();
    }
    
    @Override
    public Table getTable() {
        return this.table;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    public KeyValue getKey() {
        return this.key;
    }
    
    public void setKey(final KeyValue key) {
        this.key = key;
    }
    
    public PersistentClass getPersistentClass() {
        return this.persistentClass;
    }
    
    public void setPersistentClass(final PersistentClass persistentClass) {
        this.persistentClass = persistentClass;
    }
    
    public void disableForeignKeyCreation() {
        this.disableForeignKeyCreation = true;
    }
    
    public void createForeignKey() {
        final ForeignKey foreignKey = this.getKey().createForeignKeyOfEntity(this.persistentClass.getEntityName());
        if (this.disableForeignKeyCreation) {
            foreignKey.disableCreation();
        }
    }
    
    public void createPrimaryKey() {
        final PrimaryKey primaryKey = new PrimaryKey(this.table);
        primaryKey.setName(Join.PK_ALIAS.toAliasString(this.table.getName()));
        this.table.setPrimaryKey(primaryKey);
        primaryKey.addColumns(this.getKey());
    }
    
    public int getPropertySpan() {
        return this.properties.size();
    }
    
    public void setCustomSQLInsert(final String customSQLInsert, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLInsert = customSQLInsert;
        this.customInsertCallable = callable;
        this.insertCheckStyle = checkStyle;
        this.insertExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLInsert() {
        return this.customSQLInsert;
    }
    
    public boolean isCustomInsertCallable() {
        return this.customInsertCallable;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public ExecuteUpdateResultCheckStyle getCustomSQLInsertCheckStyle() {
        return this.insertCheckStyle;
    }
    
    public void setCustomSQLUpdate(final String customSQLUpdate, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLUpdate = customSQLUpdate;
        this.customUpdateCallable = callable;
        this.updateCheckStyle = checkStyle;
        this.updateExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLUpdate() {
        return this.customSQLUpdate;
    }
    
    public boolean isCustomUpdateCallable() {
        return this.customUpdateCallable;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public ExecuteUpdateResultCheckStyle getCustomSQLUpdateCheckStyle() {
        return this.updateCheckStyle;
    }
    
    public void setCustomSQLDelete(final String customSQLDelete, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLDelete = customSQLDelete;
        this.customDeleteCallable = callable;
        this.deleteCheckStyle = checkStyle;
        this.deleteExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLDelete() {
        return this.customSQLDelete;
    }
    
    public boolean isCustomDeleteCallable() {
        return this.customDeleteCallable;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public ExecuteUpdateResultCheckStyle getCustomSQLDeleteCheckStyle() {
        return this.deleteCheckStyle;
    }
    
    public boolean isInverse() {
        return this.inverse;
    }
    
    public void setInverse(final boolean leftJoin) {
        this.inverse = leftJoin;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.table.getName();
    }
    
    public boolean isLazy() {
        for (final Property property : this.properties) {
            if (!property.isLazy()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isOptional() {
        return this.optional;
    }
    
    public void setOptional(final boolean nullable) {
        this.optional = nullable;
    }
    
    public Supplier<? extends Expectation> getInsertExpectation() {
        return this.insertExpectation;
    }
    
    public void setInsertExpectation(final Supplier<? extends Expectation> insertExpectation) {
        this.insertExpectation = insertExpectation;
    }
    
    public Supplier<? extends Expectation> getUpdateExpectation() {
        return this.updateExpectation;
    }
    
    public void setUpdateExpectation(final Supplier<? extends Expectation> updateExpectation) {
        this.updateExpectation = updateExpectation;
    }
    
    public Supplier<? extends Expectation> getDeleteExpectation() {
        return this.deleteExpectation;
    }
    
    public void setDeleteExpectation(final Supplier<? extends Expectation> deleteExpectation) {
        this.deleteExpectation = deleteExpectation;
    }
    
    static {
        PK_ALIAS = new Alias(15, "PK");
    }
}
