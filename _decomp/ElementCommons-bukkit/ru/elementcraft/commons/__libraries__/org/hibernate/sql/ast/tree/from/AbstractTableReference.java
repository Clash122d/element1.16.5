// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Objects;

public abstract class AbstractTableReference implements TableReference
{
    protected final String identificationVariable;
    protected final boolean isOptional;
    
    public AbstractTableReference(final String identificationVariable, final boolean isOptional) {
        assert identificationVariable != null;
        this.identificationVariable = identificationVariable;
        this.isOptional = isOptional;
    }
    
    @Override
    public String getIdentificationVariable() {
        return this.identificationVariable;
    }
    
    @Override
    public boolean isOptional() {
        return this.isOptional;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TableReference that = (TableReference)o;
        return Objects.equals(this.identificationVariable, that.getIdentificationVariable());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.identificationVariable);
    }
}
