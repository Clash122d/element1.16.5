// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONValidationTarget;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONStringSource;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONTarget;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONBytesSource;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONValidationTargetWithoutUniqueKeys;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONValidationTargetWithUniqueKeys;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONItemType;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class IsJsonPredicate extends Condition
{
    private Expression left;
    private final boolean not;
    private final boolean whenOperand;
    private final boolean withUniqueKeys;
    private final JSONItemType itemType;
    
    public IsJsonPredicate(final Expression left, final boolean not, final boolean whenOperand, final boolean withUniqueKeys, final JSONItemType itemType) {
        this.left = left;
        this.whenOperand = whenOperand;
        this.not = not;
        this.withUniqueKeys = withUniqueKeys;
        this.itemType = itemType;
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.getWhenSQL(this.left.getSQL(sb, n, 0), n);
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        sb.append(" IS");
        if (this.not) {
            sb.append(" NOT");
        }
        sb.append(" JSON");
        switch (this.itemType) {
            case VALUE: {
                break;
            }
            case ARRAY: {
                sb.append(" ARRAY");
                break;
            }
            case OBJECT: {
                sb.append(" OBJECT");
                break;
            }
            case SCALAR: {
                sb.append(" SCALAR");
                break;
            }
            default: {
                throw DbException.getInternalError("itemType=" + this.itemType);
            }
        }
        if (this.withUniqueKeys) {
            sb.append(" WITH UNIQUE KEYS");
        }
        return sb;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (!this.whenOperand && this.left.isConstant()) {
            return ValueExpression.getBoolean(this.getValue(sessionLocal));
        }
        return this;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        return ValueBoolean.get(this.getValue(value));
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return value != ValueNull.INSTANCE && this.getValue(value);
    }
    
    private boolean getValue(final Value value) {
        boolean b = false;
        switch (value.getValueType()) {
            case 5:
            case 6:
            case 7: {
                final byte[] bytesNoCopy = value.getBytesNoCopy();
                final JSONValidationTarget jsonValidationTarget = this.withUniqueKeys ? new JSONValidationTargetWithUniqueKeys() : new JSONValidationTargetWithoutUniqueKeys();
                try {
                    b = (this.itemType.includes(JSONBytesSource.parse(bytesNoCopy, (JSONTarget<JSONItemType>)jsonValidationTarget)) ^ this.not);
                }
                catch (final RuntimeException ex) {
                    b = this.not;
                }
                break;
            }
            case 38: {
                final JSONItemType itemType = ((ValueJson)value).getItemType();
                if (!this.itemType.includes(itemType)) {
                    b = this.not;
                    break;
                }
                if (!this.withUniqueKeys || itemType == JSONItemType.SCALAR) {
                    b = !this.not;
                    break;
                }
            }
            case 1:
            case 2:
            case 3:
            case 4: {
                final String string = value.getString();
                final JSONValidationTarget jsonValidationTarget2 = this.withUniqueKeys ? new JSONValidationTargetWithUniqueKeys() : new JSONValidationTargetWithoutUniqueKeys();
                try {
                    b = (this.itemType.includes(JSONStringSource.parse(string, (JSONTarget<JSONItemType>)jsonValidationTarget2)) ^ this.not);
                }
                catch (final RuntimeException ex2) {
                    b = this.not;
                }
                break;
            }
            default: {
                b = this.not;
                break;
            }
        }
        return b;
    }
    
    @Override
    public boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new IsJsonPredicate(this.left, !this.not, false, this.withUniqueKeys, this.itemType);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        int cost = this.left.getCost();
        if (this.left.getType().getValueType() == 38 && (!this.withUniqueKeys || this.itemType == JSONItemType.SCALAR)) {
            ++cost;
        }
        else {
            cost += 10;
        }
        return cost;
    }
    
    @Override
    public int getSubexpressionCount() {
        return 1;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0) {
            return this.left;
        }
        throw new IndexOutOfBoundsException();
    }
}
