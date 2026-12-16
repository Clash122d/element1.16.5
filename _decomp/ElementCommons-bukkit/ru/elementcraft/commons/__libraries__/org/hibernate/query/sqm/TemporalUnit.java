// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public enum TemporalUnit
{
    YEAR, 
    QUARTER, 
    MONTH, 
    WEEK, 
    DAY, 
    HOUR, 
    MINUTE, 
    SECOND, 
    NANOSECOND, 
    DAY_OF_WEEK, 
    DAY_OF_YEAR, 
    DAY_OF_MONTH, 
    WEEK_OF_MONTH, 
    WEEK_OF_YEAR, 
    OFFSET, 
    TIMEZONE_HOUR, 
    TIMEZONE_MINUTE, 
    DATE, 
    TIME, 
    EPOCH, 
    NATIVE;
    
    public String conversionFactor(final TemporalUnit unit, final Dialect dialect) {
        if (unit == this) {
            return "";
        }
        if (unit.normalized() != this.normalized()) {
            throw new SemanticException("Illegal unit conversion " + this + " to " + unit);
        }
        final long from = this.normalizationFactor(dialect);
        final long to = unit.normalizationFactor(dialect);
        if (from == to) {
            return "";
        }
        return ((from < to) ? "/" : "*") + factorAsString((from < to) ? (to / from) : (from / to));
    }
    
    public String conversionFactorFull(final TemporalUnit unit, final Dialect dialect) {
        if (unit == this) {
            return "";
        }
        if (unit.normalized() != this.normalized()) {
            throw new SemanticException("Illegal unit conversion " + this + " to " + unit);
        }
        final long from = this.normalizationFactor(dialect);
        final long to = unit.normalizationFactor(dialect);
        if (from == to) {
            return "";
        }
        return ((from < to) ? "/" : "*") + ((from < to) ? (to / from) : (from / to));
    }
    
    private long normalizationFactor(final Dialect dialect) {
        long factor = 1L;
        switch (this) {
            case YEAR: {
                factor *= 4L;
            }
            case QUARTER: {
                factor *= 3L;
            }
            case MONTH: {
                break;
            }
            case WEEK: {
                factor *= 7L;
            }
            case DAY: {
                factor *= 24L;
            }
            case HOUR: {
                factor *= 60L;
            }
            case MINUTE: {
                factor *= 60L;
            }
            case EPOCH:
            case SECOND: {
                factor *= 1000000000L;
            }
            case NANOSECOND: {
                break;
            }
            case NATIVE: {
                factor *= dialect.getFractionalSecondPrecisionInNanos();
                break;
            }
            default: {
                throw new SemanticException("Inconvertible unit " + this);
            }
        }
        return factor;
    }
    
    private static String factorAsString(final long factor) {
        String string;
        int chop;
        int len;
        for (string = String.valueOf(factor), len = (chop = string.length()); chop > 0 && string.charAt(chop - 1) == '0'; --chop) {}
        final int e = len - chop;
        if (chop > 0 && e > 2) {
            string = string.substring(0, chop) + "e" + e;
        }
        return string;
    }
    
    public boolean isDateUnit() {
        switch (this) {
            case YEAR:
            case QUARTER:
            case MONTH:
            case WEEK:
            case DAY:
            case DAY_OF_WEEK:
            case DAY_OF_MONTH:
            case DAY_OF_YEAR:
            case WEEK_OF_MONTH:
            case WEEK_OF_YEAR: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isTimeUnit() {
        switch (this) {
            case HOUR:
            case MINUTE:
            case SECOND:
            case NANOSECOND:
            case NATIVE:
            case TIMEZONE_HOUR:
            case TIMEZONE_MINUTE:
            case OFFSET: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public TemporalUnit normalized() {
        switch (this) {
            case WEEK:
            case DAY:
            case HOUR:
            case MINUTE:
            case EPOCH:
            case SECOND:
            case NANOSECOND:
            case NATIVE: {
                return TemporalUnit.NANOSECOND;
            }
            case YEAR:
            case QUARTER:
            case MONTH: {
                return TemporalUnit.MONTH;
            }
            default: {
                throw new SemanticException("Illegal unit " + this);
            }
        }
    }
    
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
