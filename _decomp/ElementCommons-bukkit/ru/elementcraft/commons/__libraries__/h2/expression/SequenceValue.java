// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;

public final class SequenceValue extends Operation0
{
    private final Sequence sequence;
    private final boolean current;
    private final Prepared prepared;
    
    public SequenceValue(final Sequence sequence, final Prepared prepared) {
        this.sequence = sequence;
        this.current = false;
        this.prepared = prepared;
    }
    
    public SequenceValue(final Sequence sequence) {
        this.sequence = sequence;
        this.current = true;
        this.prepared = null;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.current ? sessionLocal.getCurrentValueFor(this.sequence) : sessionLocal.getNextValueFor(this.sequence, this.prepared);
    }
    
    @Override
    public TypeInfo getType() {
        return this.sequence.getDataType();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.current ? "CURRENT" : "NEXT").append(" VALUE FOR ");
        return this.sequence.getSQL(sb, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 0:
            case 2:
            case 8: {
                return false;
            }
            case 4: {
                expressionVisitor.addDataModificationId(this.sequence.getModificationId());
                return true;
            }
            case 7: {
                expressionVisitor.addDependency(this.sequence);
                return true;
            }
            case 5: {
                return this.current;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public int getCost() {
        return 1;
    }
}
