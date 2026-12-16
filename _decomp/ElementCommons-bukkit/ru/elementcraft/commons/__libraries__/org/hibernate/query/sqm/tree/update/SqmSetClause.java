// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.ArrayList;
import java.util.List;

public class SqmSetClause
{
    private final List<SqmAssignment<?>> assignments;
    
    public SqmSetClause() {
        this.assignments = new ArrayList<SqmAssignment<?>>();
    }
    
    private SqmSetClause(final List<SqmAssignment<?>> assignments) {
        this.assignments = assignments;
    }
    
    public SqmSetClause copy(final SqmCopyContext context) {
        final List<SqmAssignment<?>> assignments = new ArrayList<SqmAssignment<?>>(this.assignments.size());
        for (final SqmAssignment<?> assignment : this.assignments) {
            assignments.add(assignment.copy(context));
        }
        return new SqmSetClause(assignments);
    }
    
    public List<SqmAssignment<?>> getAssignments() {
        return Collections.unmodifiableList((List<? extends SqmAssignment<?>>)this.assignments);
    }
    
    public void addAssignment(final SqmAssignment<?> assignment) {
        this.assignments.add(assignment);
    }
    
    public <Y> void addAssignment(final SqmPath<Y> targetPath, final SqmExpression<? extends Y> value) {
        this.addAssignment(new SqmAssignment<Object>(targetPath, value));
    }
    
    public void appendHqlString(final StringBuilder sb) {
        sb.append(" set ");
        appendAssignment(this.assignments.get(0), sb);
        for (int i = 1; i < this.assignments.size(); ++i) {
            sb.append(", ");
            appendAssignment(this.assignments.get(i), sb);
        }
    }
    
    private static void appendAssignment(final SqmAssignment<?> sqmAssignment, final StringBuilder sb) {
        sqmAssignment.getTargetPath().appendHqlString(sb);
        sb.append(" = ");
        sqmAssignment.getValue().appendHqlString(sb);
    }
}
