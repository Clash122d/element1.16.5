// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Objects;

public class CheckConstraint
{
    private String name;
    private String constraint;
    
    public CheckConstraint(final String name, final String constraint) {
        this.name = name;
        this.constraint = constraint;
    }
    
    public CheckConstraint(final String constraint) {
        this.constraint = constraint;
    }
    
    public boolean isNamed() {
        return this.name != null;
    }
    
    public boolean isAnonymous() {
        return this.name == null;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getConstraint() {
        return this.constraint;
    }
    
    public String getConstraintInParens() {
        return "(" + this.constraint;
    }
    
    public void setConstraint(final String constraint) {
        this.constraint = constraint;
    }
    
    public String constraintString() {
        return (this.name == null) ? (" check (" + this.constraint) : (" constraint " + this.name + " check (" + this.constraint);
    }
    
    @Override
    public boolean equals(final Object object) {
        if (object instanceof CheckConstraint) {
            final CheckConstraint other = (CheckConstraint)object;
            return Objects.equals(this.name, other.name) && Objects.equals(this.constraint, other.constraint);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.constraint.hashCode();
    }
}
