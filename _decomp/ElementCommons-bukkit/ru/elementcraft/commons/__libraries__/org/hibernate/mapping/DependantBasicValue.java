// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class DependantBasicValue extends BasicValue
{
    private final BasicValue referencedValue;
    private final boolean nullable;
    private final boolean updateable;
    
    public DependantBasicValue(final MetadataBuildingContext buildingContext, final Table table, final BasicValue referencedValue, final boolean nullable, final boolean updateable) {
        super(buildingContext, table);
        this.referencedValue = referencedValue;
        this.nullable = nullable;
        this.updateable = updateable;
    }
    
    private DependantBasicValue(final DependantBasicValue original) {
        super(original);
        this.referencedValue = original.referencedValue.copy();
        this.nullable = original.nullable;
        this.updateable = original.updateable;
    }
    
    @Override
    public DependantBasicValue copy() {
        return new DependantBasicValue(this);
    }
    
    @Override
    protected Resolution<?> buildResolution() {
        return this.referencedValue.resolve();
    }
}
