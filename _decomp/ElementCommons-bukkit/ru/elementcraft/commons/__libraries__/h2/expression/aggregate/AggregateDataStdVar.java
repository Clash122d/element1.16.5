// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

final class AggregateDataStdVar extends AggregateData
{
    private final AggregateType aggregateType;
    private long count;
    private double m2;
    private double mean;
    
    AggregateDataStdVar(final AggregateType aggregateType) {
        this.aggregateType = aggregateType;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value) {
        if (value == ValueNull.INSTANCE) {
            return;
        }
        final double double1 = value.getDouble();
        final long count = this.count + 1L;
        this.count = count;
        if (count == 1L) {
            this.mean = double1;
            this.m2 = 0.0;
        }
        else {
            final double n = double1 - this.mean;
            this.mean += n / this.count;
            this.m2 += n * (double1 - this.mean);
        }
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        double n = 0.0;
        switch (this.aggregateType) {
            case STDDEV_SAMP:
            case VAR_SAMP: {
                if (this.count < 2L) {
                    return ValueNull.INSTANCE;
                }
                n = this.m2 / (this.count - 1L);
                if (this.aggregateType == AggregateType.STDDEV_SAMP) {
                    n = Math.sqrt(n);
                    break;
                }
                break;
            }
            case STDDEV_POP:
            case VAR_POP: {
                if (this.count < 1L) {
                    return ValueNull.INSTANCE;
                }
                n = this.m2 / this.count;
                if (this.aggregateType == AggregateType.STDDEV_POP) {
                    n = Math.sqrt(n);
                    break;
                }
                break;
            }
            case REGR_SXX:
            case REGR_SYY: {
                if (this.count < 1L) {
                    return ValueNull.INSTANCE;
                }
                n = this.m2;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
        return ValueDouble.get(n);
    }
}
