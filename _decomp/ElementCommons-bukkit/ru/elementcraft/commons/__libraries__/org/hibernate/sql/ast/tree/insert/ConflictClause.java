// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.List;

public class ConflictClause
{
    private final String constraintName;
    private final List<String> constraintColumnNames;
    private final List<Assignment> assignments;
    private final Predicate predicate;
    
    public ConflictClause(final String constraintName, final List<String> constraintColumnNames, final List<Assignment> assignments, final Predicate predicate) {
        this.constraintName = constraintName;
        this.constraintColumnNames = constraintColumnNames;
        this.assignments = assignments;
        this.predicate = predicate;
    }
    
    public String getConstraintName() {
        return this.constraintName;
    }
    
    public List<String> getConstraintColumnNames() {
        return this.constraintColumnNames;
    }
    
    public List<Assignment> getAssignments() {
        return this.assignments;
    }
    
    public boolean isDoNothing() {
        return this.assignments.isEmpty();
    }
    
    public boolean isDoUpdate() {
        return !this.assignments.isEmpty();
    }
    
    public Predicate getPredicate() {
        return this.predicate;
    }
}
