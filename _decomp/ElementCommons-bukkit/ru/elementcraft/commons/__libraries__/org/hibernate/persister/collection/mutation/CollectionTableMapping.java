// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;

public class CollectionTableMapping implements TableMapping
{
    private final String tableName;
    private final String[] spaces;
    private final boolean isJoinTable;
    private final boolean isInverse;
    private final MutationDetails insertDetails;
    private final MutationDetails updateDetails;
    private final boolean cascadeDeleteEnabled;
    private final MutationDetails deleteAllDetails;
    private final MutationDetails deleteRowDetails;
    
    public CollectionTableMapping(final String tableName, final String[] spaces, final boolean isJoinTable, final boolean isInverse, final MutationDetails insertDetails, final MutationDetails updateDetails, final boolean cascadeDeleteEnabled, final MutationDetails deleteAllDetails, final MutationDetails deleteRowDetails) {
        this.tableName = tableName;
        this.spaces = spaces;
        this.isJoinTable = isJoinTable;
        this.isInverse = isInverse;
        this.insertDetails = insertDetails;
        this.updateDetails = updateDetails;
        this.cascadeDeleteEnabled = cascadeDeleteEnabled;
        this.deleteAllDetails = deleteAllDetails;
        this.deleteRowDetails = deleteRowDetails;
    }
    
    @Override
    public String getTableName() {
        return this.tableName;
    }
    
    public String[] getSpaces() {
        return this.spaces;
    }
    
    @Override
    public boolean containsTableName(final String tableName) {
        if (this.tableName.equals(tableName)) {
            return true;
        }
        for (final String space : this.spaces) {
            if (space.equals(tableName)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public TableDetails.KeyDetails getKeyDetails() {
        return null;
    }
    
    public boolean isJoinTable() {
        return this.isJoinTable;
    }
    
    @Override
    public int getRelativePosition() {
        return 0;
    }
    
    @Override
    public boolean isOptional() {
        return false;
    }
    
    @Override
    public boolean isInverse() {
        return this.isInverse;
    }
    
    @Override
    public boolean isIdentifierTable() {
        return true;
    }
    
    @Override
    public MutationDetails getInsertDetails() {
        return this.insertDetails;
    }
    
    @Override
    public MutationDetails getUpdateDetails() {
        return this.updateDetails;
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return this.cascadeDeleteEnabled;
    }
    
    @Override
    public MutationDetails getDeleteDetails() {
        return this.deleteAllDetails;
    }
    
    public MutationDetails getDeleteRowDetails() {
        return this.deleteRowDetails;
    }
}
