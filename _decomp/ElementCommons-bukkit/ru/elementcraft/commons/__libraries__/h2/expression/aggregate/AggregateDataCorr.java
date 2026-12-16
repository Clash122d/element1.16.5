// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

final class AggregateDataCorr extends AggregateDataBinarySet
{
    private final AggregateType aggregateType;
    private long count;
    private double sumY;
    private double sumX;
    private double sumYX;
    private double m2y;
    private double meanY;
    private double m2x;
    private double meanX;
    
    AggregateDataCorr(final AggregateType aggregateType) {
        this.aggregateType = aggregateType;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value, final Value value2) {
        final double double1 = value.getDouble();
        final double double2 = value2.getDouble();
        this.sumY += double1;
        this.sumX += double2;
        this.sumYX += double1 * double2;
        final long count = this.count + 1L;
        this.count = count;
        if (count == 1L) {
            this.meanY = double1;
            this.meanX = double2;
            final double n = 0.0;
            this.m2y = n;
            this.m2x = n;
        }
        else {
            final double n2 = double1 - this.meanY;
            this.meanY += n2 / this.count;
            this.m2y += n2 * (double1 - this.meanY);
            final double n3 = double2 - this.meanX;
            this.meanX += n3 / this.count;
            this.m2x += n3 * (double2 - this.meanX);
        }
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        if (this.count < 1L) {
            return ValueNull.INSTANCE;
        }
        double n = 0.0;
        switch (this.aggregateType) {
            case CORR: {
                if (this.m2y == 0.0 || this.m2x == 0.0) {
                    return ValueNull.INSTANCE;
                }
                n = (this.sumYX - this.sumX * this.sumY / this.count) / Math.sqrt(this.m2y * this.m2x);
                break;
            }
            case REGR_SLOPE: {
                if (this.m2x == 0.0) {
                    return ValueNull.INSTANCE;
                }
                n = (this.sumYX - this.sumX * this.sumY / this.count) / this.m2x;
                break;
            }
            case REGR_INTERCEPT: {
                if (this.m2x == 0.0) {
                    return ValueNull.INSTANCE;
                }
                n = this.meanY - (this.sumYX - this.sumX * this.sumY / this.count) / this.m2x * this.meanX;
                break;
            }
            case REGR_R2: {
                if (this.m2x == 0.0) {
                    return ValueNull.INSTANCE;
                }
                if (this.m2y == 0.0) {
                    return ValueDouble.ONE;
                }
                final double n2 = this.sumYX - this.sumX * this.sumY / this.count;
                n = n2 * n2 / (this.m2y * this.m2x);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
        return ValueDouble.get(n);
    }
}
