// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.SequenceOptions;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public final class Sequence extends SchemaObject
{
    public static final int DEFAULT_CACHE_SIZE = 32;
    private long baseValue;
    private long margin;
    private TypeInfo dataType;
    private long increment;
    private long cacheSize;
    private long startValue;
    private long minValue;
    private long maxValue;
    private Cycle cycle;
    private boolean belongsToTable;
    private boolean writeWithMargin;
    
    public Sequence(final SessionLocal sessionLocal, final Schema schema, final int n, final String s, final SequenceOptions sequenceOptions, final boolean belongsToTable) {
        super(schema, n, s, 9);
        this.dataType = sequenceOptions.getDataType();
        if (this.dataType == null) {
            sequenceOptions.setDataType(this.dataType = (sessionLocal.getMode().decimalSequences ? TypeInfo.TYPE_NUMERIC_BIGINT : TypeInfo.TYPE_BIGINT));
        }
        final long[] bounds = sequenceOptions.getBounds();
        final Long increment = sequenceOptions.getIncrement(sessionLocal);
        final long increment2 = (increment != null) ? increment : 1L;
        final Long startValue = sequenceOptions.getStartValue(sessionLocal);
        final Long minValue = sequenceOptions.getMinValue(null, sessionLocal);
        final Long maxValue = sequenceOptions.getMaxValue(null, sessionLocal);
        final long minValue2 = (minValue != null) ? minValue : getDefaultMinValue(startValue, increment2, bounds);
        final long maxValue2 = (maxValue != null) ? maxValue : getDefaultMaxValue(startValue, increment2, bounds);
        final long startValue2 = (startValue != null) ? startValue : ((increment2 >= 0L) ? minValue2 : maxValue2);
        final Long restartValue = sequenceOptions.getRestartValue(sessionLocal, startValue2);
        long n2 = (restartValue != null) ? restartValue : startValue2;
        final Long cacheSize = sequenceOptions.getCacheSize(sessionLocal);
        long longValue;
        boolean b;
        if (cacheSize != null) {
            longValue = cacheSize;
            b = false;
        }
        else {
            longValue = 32L;
            b = true;
        }
        final long checkOptions = this.checkOptions(n2, startValue2, minValue2, maxValue2, increment2, longValue, b);
        Cycle cycle = sequenceOptions.getCycle();
        if (cycle == null) {
            cycle = Cycle.NO_CYCLE;
        }
        else if (cycle == Cycle.EXHAUSTED) {
            n2 = startValue2;
        }
        final long n3 = n2;
        this.baseValue = n3;
        this.margin = n3;
        this.increment = increment2;
        this.cacheSize = checkOptions;
        this.startValue = startValue2;
        this.minValue = minValue2;
        this.maxValue = maxValue2;
        this.cycle = cycle;
        this.belongsToTable = belongsToTable;
    }
    
    public synchronized void modify(final Long n, final Long n2, final Long n3, final Long n4, final Long n5, Cycle cycle, final Long n6) {
        long n7 = (n != null) ? n : this.baseValue;
        final long startValue = (n2 != null) ? n2 : this.startValue;
        final long minValue = (n3 != null) ? n3 : this.minValue;
        final long maxValue = (n4 != null) ? n4 : this.maxValue;
        final long increment = (n5 != null) ? n5 : this.increment;
        long n8;
        boolean b;
        if (n6 != null) {
            n8 = n6;
            b = false;
        }
        else {
            n8 = this.cacheSize;
            b = true;
        }
        final long checkOptions = this.checkOptions(n7, startValue, minValue, maxValue, increment, n8, b);
        if (cycle == null) {
            cycle = this.cycle;
            if (cycle == Cycle.EXHAUSTED && n != null) {
                cycle = Cycle.NO_CYCLE;
            }
        }
        else if (cycle == Cycle.EXHAUSTED) {
            n7 = startValue;
        }
        final long n9 = n7;
        this.baseValue = n9;
        this.margin = n9;
        this.startValue = startValue;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.increment = increment;
        this.cacheSize = checkOptions;
        this.cycle = cycle;
    }
    
    private long checkOptions(final long i, final long j, final long k, final long l, final long n, final long m, final boolean b) {
        if (k <= i && i <= l && k <= j && j <= l && k < l && n != 0L) {
            final long y = l - k;
            if (Long.compareUnsigned(Math.abs(n), y) <= 0 && m >= 0L) {
                if (m <= 1L) {
                    return 1L;
                }
                final long maxCacheSize = getMaxCacheSize(y, n);
                if (m <= maxCacheSize) {
                    return m;
                }
                if (b) {
                    return maxCacheSize;
                }
            }
        }
        throw DbException.get(90009, this.getName(), Long.toString(i), Long.toString(j), Long.toString(k), Long.toString(l), Long.toString(n), Long.toString(m));
    }
    
    private static long getMaxCacheSize(long n, final long n2) {
        if (n2 > 0L) {
            if (n < 0L) {
                n = Long.MAX_VALUE;
            }
            else {
                n += n2;
                if (n < 0L) {
                    n = Long.MAX_VALUE;
                }
            }
        }
        else {
            n = -n;
            if (n > 0L) {
                n = Long.MIN_VALUE;
            }
            else {
                n += n2;
                if (n >= 0L) {
                    n = Long.MIN_VALUE;
                }
            }
        }
        return n / n2;
    }
    
    public static long getDefaultMinValue(final Long n, final long n2, final long[] array) {
        long longValue = (n2 >= 0L) ? 1L : array[0];
        if (n != null && n2 >= 0L && n < longValue) {
            longValue = n;
        }
        return longValue;
    }
    
    public static long getDefaultMaxValue(final Long n, final long n2, final long[] array) {
        long longValue = (n2 >= 0L) ? array[1] : -1L;
        if (n != null && n2 < 0L && n > longValue) {
            longValue = n;
        }
        return longValue;
    }
    
    public boolean getBelongsToTable() {
        return this.belongsToTable;
    }
    
    public TypeInfo getDataType() {
        return this.dataType;
    }
    
    public int getEffectivePrecision() {
        final TypeInfo dataType = this.dataType;
        switch (dataType.getValueType()) {
            case 13: {
                final int n = (int)dataType.getPrecision();
                final int scale = dataType.getScale();
                if (n - scale > 19) {
                    return 19 + scale;
                }
                return n;
            }
            case 16: {
                return Math.min((int)dataType.getPrecision(), 19);
            }
            default: {
                return (int)dataType.getPrecision();
            }
        }
    }
    
    public long getIncrement() {
        return this.increment;
    }
    
    public long getStartValue() {
        return this.startValue;
    }
    
    public long getMinValue() {
        return this.minValue;
    }
    
    public long getMaxValue() {
        return this.maxValue;
    }
    
    public Cycle getCycle() {
        return this.cycle;
    }
    
    @Override
    public String getDropSQL() {
        if (this.getBelongsToTable()) {
            return null;
        }
        return this.getSQL(new StringBuilder("DROP SEQUENCE IF EXISTS "), 0).toString();
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sql = this.getSQL(new StringBuilder("CREATE SEQUENCE "), 0);
        if (this.dataType.getValueType() != 12) {
            this.dataType.getSQL(sql.append(" AS "), 0);
        }
        sql.append(' ');
        synchronized (this) {
            this.getSequenceOptionsSQL(sql, this.writeWithMargin ? this.margin : this.baseValue);
        }
        if (this.belongsToTable) {
            sql.append(" BELONGS_TO_TABLE");
        }
        return sql.toString();
    }
    
    public synchronized StringBuilder getSequenceOptionsSQL(final StringBuilder sb) {
        return this.getSequenceOptionsSQL(sb, this.baseValue);
    }
    
    private StringBuilder getSequenceOptionsSQL(final StringBuilder sb, final long l) {
        sb.append("START WITH ").append(this.startValue);
        if (l != this.startValue && this.cycle != Cycle.EXHAUSTED) {
            sb.append(" RESTART WITH ").append(l);
        }
        if (this.increment != 1L) {
            sb.append(" INCREMENT BY ").append(this.increment);
        }
        final long[] bounds = SequenceOptions.getBounds(this.dataType);
        if (this.minValue != getDefaultMinValue(l, this.increment, bounds)) {
            sb.append(" MINVALUE ").append(this.minValue);
        }
        if (this.maxValue != getDefaultMaxValue(l, this.increment, bounds)) {
            sb.append(" MAXVALUE ").append(this.maxValue);
        }
        if (this.cycle == Cycle.CYCLE) {
            sb.append(" CYCLE");
        }
        else if (this.cycle == Cycle.EXHAUSTED) {
            sb.append(" EXHAUSTED");
        }
        if (this.cacheSize != 32L) {
            if (this.cacheSize == 1L) {
                sb.append(" NO CACHE");
            }
            else if (this.cacheSize > 32L || this.cacheSize != getMaxCacheSize(this.maxValue - this.minValue, this.increment)) {
                sb.append(" CACHE ").append(this.cacheSize);
            }
        }
        return sb;
    }
    
    public Value getNext(final SessionLocal sessionLocal) {
        final long baseValue;
        final boolean b;
        synchronized (this) {
            if (this.cycle == Cycle.EXHAUSTED) {
                throw DbException.get(90006, this.getName());
            }
            baseValue = this.baseValue;
            final long n = baseValue + this.increment;
            b = ((this.increment > 0L) ? this.increment(baseValue, n) : this.decrement(baseValue, n));
        }
        if (b) {
            this.flush(sessionLocal);
        }
        return ValueBigint.get(baseValue).castTo(this.dataType, sessionLocal);
    }
    
    private boolean increment(final long n, long minValue) {
        boolean b = false;
        if (minValue > this.maxValue || (~n & minValue) < 0L) {
            minValue = this.minValue;
            b = true;
            if (this.cycle == Cycle.CYCLE) {
                this.margin = minValue + this.increment * (this.cacheSize - 1L);
            }
            else {
                this.margin = minValue;
                this.cycle = Cycle.EXHAUSTED;
            }
        }
        else if (minValue > this.margin) {
            long margin = minValue + this.increment * (this.cacheSize - 1L);
            if (margin > this.maxValue || (~minValue & margin) < 0L) {
                margin = minValue;
            }
            this.margin = margin;
            b = true;
        }
        this.baseValue = minValue;
        return b;
    }
    
    private boolean decrement(final long n, long maxValue) {
        boolean b = false;
        if (maxValue < this.minValue || (n & ~maxValue) < 0L) {
            maxValue = this.maxValue;
            b = true;
            if (this.cycle == Cycle.CYCLE) {
                this.margin = maxValue + this.increment * (this.cacheSize - 1L);
            }
            else {
                this.margin = maxValue;
                this.cycle = Cycle.EXHAUSTED;
            }
        }
        else if (maxValue < this.margin) {
            long margin = maxValue + this.increment * (this.cacheSize - 1L);
            if (margin < this.minValue || (maxValue & ~margin) < 0L) {
                margin = maxValue;
            }
            this.margin = margin;
            b = true;
        }
        this.baseValue = maxValue;
        return b;
    }
    
    public void flushWithoutMargin() {
        if (this.margin != this.baseValue) {
            this.margin = this.baseValue;
            this.flush(null);
        }
    }
    
    public void flush(final SessionLocal sessionLocal) {
        if (this.isTemporary()) {
            return;
        }
        if (sessionLocal == null || !this.database.isSysTableLockedBy(sessionLocal)) {
            final SessionLocal systemSession = this.database.getSystemSession();
            synchronized (systemSession) {
                this.flushInternal(systemSession);
                systemSession.commit(false);
            }
        }
        else {
            synchronized (sessionLocal) {
                this.flushInternal(sessionLocal);
            }
        }
    }
    
    private void flushInternal(final SessionLocal sessionLocal) {
        final boolean lockMeta = this.database.lockMeta(sessionLocal);
        try {
            this.writeWithMargin = true;
            this.database.updateMeta(sessionLocal, this);
        }
        finally {
            this.writeWithMargin = false;
            if (!lockMeta) {
                this.database.unlockMeta(sessionLocal);
            }
        }
    }
    
    public void close() {
        this.flushWithoutMargin();
    }
    
    @Override
    public int getType() {
        return 3;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.database.removeMeta(sessionLocal, this.getId());
        this.invalidate();
    }
    
    public synchronized long getBaseValue() {
        return this.baseValue;
    }
    
    public synchronized long getCurrentValue() {
        return this.baseValue - this.increment;
    }
    
    public void setBelongsToTable(final boolean belongsToTable) {
        this.belongsToTable = belongsToTable;
    }
    
    public long getCacheSize() {
        return this.cacheSize;
    }
    
    public enum Cycle
    {
        CYCLE, 
        NO_CYCLE, 
        EXHAUSTED;
        
        public boolean isCycle() {
            return this == Cycle.CYCLE;
        }
    }
}
