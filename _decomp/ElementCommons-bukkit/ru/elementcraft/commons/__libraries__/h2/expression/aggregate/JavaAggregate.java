// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.api.Aggregate;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import ru.elementcraft.commons.__libraries__.h2.schema.UserAggregate;

public class JavaAggregate extends AbstractAggregate
{
    private final UserAggregate userAggregate;
    private int[] argTypes;
    private int dataType;
    private JdbcConnection userConnection;
    
    public JavaAggregate(final UserAggregate userAggregate, final Expression[] array, final Select select, final boolean b) {
        super(select, array, b);
        this.userAggregate = userAggregate;
    }
    
    @Override
    public int getCost() {
        int n = 5;
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            n += args[i].getCost();
        }
        if (this.filterCondition != null) {
            n += this.filterCondition.getCost();
        }
        return n;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        ParserUtil.quoteIdentifier(sb, this.userAggregate.getName(), n).append('(');
        Expression.writeExpressions(sb, this.args, n).append(')');
        return this.appendTailConditions(sb, n, false);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (!super.isEverything(expressionVisitor)) {
            return false;
        }
        switch (expressionVisitor.getType()) {
            case 1:
            case 2: {
                return false;
            }
            case 7: {
                expressionVisitor.addDependency(this.userAggregate);
                break;
            }
        }
        for (final Expression expression : this.args) {
            if (expression != null && !expression.isEverything(expressionVisitor)) {
                return false;
            }
        }
        return this.filterCondition == null || this.filterCondition.isEverything(expressionVisitor);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        this.userConnection = sessionLocal.createConnection(false);
        final int length = this.args.length;
        this.argTypes = new int[length];
        for (int i = 0; i < length; ++i) {
            this.argTypes[i] = this.args[i].getType().getValueType();
        }
        try {
            this.dataType = this.getInstance().getInternalType(this.argTypes);
            this.type = TypeInfo.getTypeInfo(this.dataType);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
        return this;
    }
    
    private Aggregate getInstance() {
        final Aggregate instance = this.userAggregate.getInstance();
        try {
            instance.init(this.userConnection);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
        return instance;
    }
    
    public Value getAggregatedValue(final SessionLocal sessionLocal, final Object o) {
        try {
            Aggregate aggregate;
            if (this.distinct) {
                aggregate = this.getInstance();
                final AggregateDataCollecting aggregateDataCollecting = (AggregateDataCollecting)o;
                if (aggregateDataCollecting != null) {
                    for (final Value value : aggregateDataCollecting.values) {
                        if (this.args.length == 1) {
                            aggregate.add(ValueToObjectConverter.valueToDefaultObject(value, this.userConnection, false));
                        }
                        else {
                            final Value[] list = ((ValueRow)value).getList();
                            final Object[] array = new Object[this.args.length];
                            for (int i = 0; i < this.args.length; ++i) {
                                array[i] = ValueToObjectConverter.valueToDefaultObject(list[i], this.userConnection, false);
                            }
                            aggregate.add(array);
                        }
                    }
                }
            }
            else {
                aggregate = (Aggregate)o;
                if (aggregate == null) {
                    aggregate = this.getInstance();
                }
            }
            final Object result = aggregate.getResult();
            if (result == null) {
                return ValueNull.INSTANCE;
            }
            return ValueToObjectConverter.objectToValue(sessionLocal, result, this.dataType);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    protected void updateAggregate(final SessionLocal sessionLocal, final Object o) {
        this.updateData(sessionLocal, o, null);
    }
    
    private void updateData(final SessionLocal sessionLocal, final Object o, final Value[] array) {
        try {
            if (this.distinct) {
                final AggregateDataCollecting aggregateDataCollecting = (AggregateDataCollecting)o;
                final Value[] array2 = new Value[this.args.length];
                Value value = null;
                for (int i = 0; i < this.args.length; ++i) {
                    value = ((array == null) ? this.args[i].getValue(sessionLocal) : array[i]);
                    array2[i] = value;
                }
                aggregateDataCollecting.add(sessionLocal, (this.args.length == 1) ? value : ValueRow.get(array2));
            }
            else {
                final Aggregate aggregate = (Aggregate)o;
                final Object[] array3 = new Object[this.args.length];
                Object valueToDefaultObject = null;
                for (int j = 0; j < this.args.length; ++j) {
                    valueToDefaultObject = ValueToObjectConverter.valueToDefaultObject((array == null) ? this.args[j].getValue(sessionLocal) : array[j], this.userConnection, false);
                    array3[j] = valueToDefaultObject;
                }
                aggregate.add((this.args.length == 1) ? valueToDefaultObject : array3);
            }
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    protected void updateGroupAggregates(final SessionLocal sessionLocal, final int n) {
        super.updateGroupAggregates(sessionLocal, n);
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    protected int getNumExpressions() {
        int length = this.args.length;
        if (this.filterCondition != null) {
            ++length;
        }
        return length;
    }
    
    @Override
    protected void rememberExpressions(final SessionLocal sessionLocal, final Value[] array) {
        final int length = this.args.length;
        for (int i = 0; i < length; ++i) {
            array[i] = this.args[i].getValue(sessionLocal);
        }
        if (this.filterCondition != null) {
            array[length] = ValueBoolean.get(this.filterCondition.getBooleanValue(sessionLocal));
        }
    }
    
    @Override
    protected void updateFromExpressions(final SessionLocal sessionLocal, final Object o, final Value[] array) {
        if (this.filterCondition == null || array[this.getNumExpressions() - 1].isTrue()) {
            this.updateData(sessionLocal, o, array);
        }
    }
    
    @Override
    protected Object createAggregateData() {
        return this.distinct ? new AggregateDataCollecting(true, false, AggregateDataCollecting.NullCollectionMode.IGNORED) : this.getInstance();
    }
}
