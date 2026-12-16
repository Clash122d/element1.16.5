// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public final class UniqueKeyEntry
{
    private final String uniqueKeyName;
    private final int stateArrayPosition;
    private final Type propertyType;
    
    public UniqueKeyEntry(final String uniqueKeyName, final int stateArrayPosition, final Type propertyType) {
        this.uniqueKeyName = Objects.requireNonNull(uniqueKeyName);
        this.stateArrayPosition = stateArrayPosition;
        this.propertyType = Objects.requireNonNull(propertyType);
    }
    
    public String getUniqueKeyName() {
        return this.uniqueKeyName;
    }
    
    public int getStateArrayPosition() {
        return this.stateArrayPosition;
    }
    
    public Type getPropertyType() {
        return this.propertyType;
    }
}
