// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public class SequenceOptions
{
    private TypeInfo dataType;
    private Expression start;
    private Expression restart;
    private Expression increment;
    private Expression maxValue;
    private Expression minValue;
    private Sequence.Cycle cycle;
    private Expression cacheSize;
    private long[] bounds;
    private final Sequence oldSequence;
    
    private static Long getLong(final SessionLocal sessionLocal, final Expression expression) {
        if (expression != null) {
            final Value value = expression.optimize(sessionLocal).getValue(sessionLocal);
            if (value != ValueNull.INSTANCE) {
                return value.getLong();
            }
        }
        return null;
    }
    
    public SequenceOptions() {
        this.oldSequence = null;
    }
    
    public SequenceOptions(final Sequence oldSequence, final TypeInfo dataType) {
        this.oldSequence = oldSequence;
        this.dataType = dataType;
        this.getBounds();
    }
    
    public TypeInfo getDataType() {
        if (this.oldSequence != null) {
            synchronized (this.oldSequence) {
                this.copyFromOldSequence();
            }
        }
        return this.dataType;
    }
    
    private void copyFromOldSequence() {
        final long[] bounds = this.getBounds();
        long max = Math.max(this.oldSequence.getMinValue(), bounds[0]);
        long min = Math.min(this.oldSequence.getMaxValue(), bounds[1]);
        if (min < max) {
            max = bounds[0];
            min = bounds[1];
        }
        this.minValue = ValueExpression.get(ValueBigint.get(max));
        this.maxValue = ValueExpression.get(ValueBigint.get(min));
        final long startValue = this.oldSequence.getStartValue();
        if (startValue >= max && startValue <= min) {
            this.start = ValueExpression.get(ValueBigint.get(startValue));
        }
        final long baseValue = this.oldSequence.getBaseValue();
        if (baseValue >= max && baseValue <= min) {
            this.restart = ValueExpression.get(ValueBigint.get(baseValue));
        }
        this.increment = ValueExpression.get(ValueBigint.get(this.oldSequence.getIncrement()));
        this.cycle = this.oldSequence.getCycle();
        this.cacheSize = ValueExpression.get(ValueBigint.get(this.oldSequence.getCacheSize()));
    }
    
    public void setDataType(final TypeInfo dataType) {
        this.dataType = dataType;
    }
    
    public Long getStartValue(final SessionLocal sessionLocal) {
        return this.check(getLong(sessionLocal, this.start));
    }
    
    public void setStartValue(final Expression start) {
        this.start = start;
    }
    
    public Long getRestartValue(final SessionLocal sessionLocal, final long l) {
        return this.check((this.restart == ValueExpression.DEFAULT) ? Long.valueOf(l) : getLong(sessionLocal, this.restart));
    }
    
    public void setRestartValue(final Expression restart) {
        this.restart = restart;
    }
    
    public Long getIncrement(final SessionLocal sessionLocal) {
        return this.check(getLong(sessionLocal, this.increment));
    }
    
    public void setIncrement(final Expression increment) {
        this.increment = increment;
    }
    
    public Long getMaxValue(final Sequence sequence, final SessionLocal sessionLocal) {
        Long n;
        if (this.maxValue == ValueExpression.NULL && sequence != null) {
            n = Sequence.getDefaultMaxValue(this.getCurrentStart(sequence, sessionLocal), (this.increment != null) ? ((long)this.getIncrement(sessionLocal)) : sequence.getIncrement(), this.getBounds());
        }
        else {
            n = getLong(sessionLocal, this.maxValue);
        }
        return this.check(n);
    }
    
    public void setMaxValue(final Expression maxValue) {
        this.maxValue = maxValue;
    }
    
    public Long getMinValue(final Sequence sequence, final SessionLocal sessionLocal) {
        Long n;
        if (this.minValue == ValueExpression.NULL && sequence != null) {
            n = Sequence.getDefaultMinValue(this.getCurrentStart(sequence, sessionLocal), (this.increment != null) ? ((long)this.getIncrement(sessionLocal)) : sequence.getIncrement(), this.getBounds());
        }
        else {
            n = getLong(sessionLocal, this.minValue);
        }
        return this.check(n);
    }
    
    public void setMinValue(final Expression minValue) {
        this.minValue = minValue;
    }
    
    private Long check(final Long n) {
        if (n == null) {
            return null;
        }
        final long[] bounds = this.getBounds();
        final long longValue = n;
        if (longValue < bounds[0] || longValue > bounds[1]) {
            throw DbException.get(22003, Long.toString(longValue));
        }
        return n;
    }
    
    public long[] getBounds() {
        long[] bounds = this.bounds;
        if (bounds == null) {
            bounds = (this.bounds = getBounds(this.dataType));
        }
        return bounds;
    }
    
    public static long[] getBounds(final TypeInfo typeInfo) {
        long n = 0L;
        long n2 = 0L;
        switch (typeInfo.getValueType()) {
            case 9: {
                n = -128L;
                n2 = 127L;
                break;
            }
            case 10: {
                n = -32768L;
                n2 = 32767L;
                break;
            }
            case 11: {
                n = -2147483648L;
                n2 = 2147483647L;
                break;
            }
            case 12: {
                n = Long.MIN_VALUE;
                n2 = Long.MAX_VALUE;
                break;
            }
            case 14: {
                n = -16777216L;
                n2 = 16777216L;
                break;
            }
            case 15: {
                n = -9007199254740992L;
                n2 = 9007199254740992L;
                break;
            }
            case 13: {
                if (typeInfo.getScale() != 0) {
                    throw DbException.getUnsupportedException(typeInfo.getTraceSQL());
                }
                final long n3 = typeInfo.getPrecision() - typeInfo.getScale();
                if (n3 <= 0L) {
                    throw DbException.getUnsupportedException(typeInfo.getTraceSQL());
                }
                if (n3 > 18L) {
                    n = Long.MIN_VALUE;
                    n2 = Long.MAX_VALUE;
                    break;
                }
                long n4 = 10L;
                for (int n5 = 1; n5 < n3; ++n5) {
                    n4 *= 10L;
                }
                n = -(n2 = n4 - 1L);
                break;
            }
            case 16: {
                final long precision = typeInfo.getPrecision();
                if (precision > 18L) {
                    n = Long.MIN_VALUE;
                    n2 = Long.MAX_VALUE;
                    break;
                }
                n2 = 10L;
                for (int n6 = 1; n6 < precision; ++n6) {
                    n2 *= 10L;
                }
                n = -n2;
                break;
            }
            default: {
                throw DbException.getUnsupportedException(typeInfo.getTraceSQL());
            }
        }
        return new long[] { n, n2 };
    }
    
    public Sequence.Cycle getCycle() {
        return this.cycle;
    }
    
    public void setCycle(final Sequence.Cycle cycle) {
        this.cycle = cycle;
    }
    
    public Long getCacheSize(final SessionLocal sessionLocal) {
        return getLong(sessionLocal, this.cacheSize);
    }
    
    public void setCacheSize(final Expression cacheSize) {
        this.cacheSize = cacheSize;
    }
    
    private long getCurrentStart(final Sequence sequence, final SessionLocal sessionLocal) {
        return (this.start != null) ? this.getStartValue(sessionLocal) : sequence.getBaseValue();
    }
}
