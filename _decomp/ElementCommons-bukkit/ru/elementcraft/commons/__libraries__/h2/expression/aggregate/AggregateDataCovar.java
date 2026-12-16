// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

final class AggregateDataCovar extends AggregateDataBinarySet
{
    private final AggregateType aggregateType;
    private long count;
    private double sumY;
    private double sumX;
    private double sumYX;
    
    AggregateDataCovar(final AggregateType aggregateType) {
        this.aggregateType = aggregateType;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value, final Value value2) {
        final double double1 = value.getDouble();
        final double double2 = value2.getDouble();
        this.sumY += double1;
        this.sumX += double2;
        this.sumYX += double1 * double2;
        ++this.count;
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        double n = 0.0;
        switch (this.aggregateType) {
            case COVAR_POP: {
                if (this.count < 1L) {
                    return ValueNull.INSTANCE;
                }
                n = (this.sumYX - this.sumX * this.sumY / this.count) / this.count;
                break;
            }
            case COVAR_SAMP: {
                if (this.count < 2L) {
                    return ValueNull.INSTANCE;
                }
                n = (this.sumYX - this.sumX * this.sumY / this.count) / (this.count - 1L);
                break;
            }
            case REGR_SXY: {
                if (this.count < 1L) {
                    return ValueNull.INSTANCE;
                }
                n = this.sumYX - this.sumX * this.sumY / this.count;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
        return ValueDouble.get(n);
    }
}
