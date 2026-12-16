// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

public enum IntervalQualifier
{
    YEAR, 
    MONTH, 
    DAY, 
    HOUR, 
    MINUTE, 
    SECOND, 
    YEAR_TO_MONTH, 
    DAY_TO_HOUR, 
    DAY_TO_MINUTE, 
    DAY_TO_SECOND, 
    HOUR_TO_MINUTE, 
    HOUR_TO_SECOND, 
    MINUTE_TO_SECOND;
    
    private final String string;
    
    public static IntervalQualifier valueOf(final int n) {
        switch (n) {
            case 0: {
                return IntervalQualifier.YEAR;
            }
            case 1: {
                return IntervalQualifier.MONTH;
            }
            case 2: {
                return IntervalQualifier.DAY;
            }
            case 3: {
                return IntervalQualifier.HOUR;
            }
            case 4: {
                return IntervalQualifier.MINUTE;
            }
            case 5: {
                return IntervalQualifier.SECOND;
            }
            case 6: {
                return IntervalQualifier.YEAR_TO_MONTH;
            }
            case 7: {
                return IntervalQualifier.DAY_TO_HOUR;
            }
            case 8: {
                return IntervalQualifier.DAY_TO_MINUTE;
            }
            case 9: {
                return IntervalQualifier.DAY_TO_SECOND;
            }
            case 10: {
                return IntervalQualifier.HOUR_TO_MINUTE;
            }
            case 11: {
                return IntervalQualifier.HOUR_TO_SECOND;
            }
            case 12: {
                return IntervalQualifier.MINUTE_TO_SECOND;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private IntervalQualifier() {
        this.string = this.name().replace('_', ' ').intern();
    }
    
    public boolean isYearMonth() {
        return this == IntervalQualifier.YEAR || this == IntervalQualifier.MONTH || this == IntervalQualifier.YEAR_TO_MONTH;
    }
    
    public boolean isDayTime() {
        return !this.isYearMonth();
    }
    
    public boolean hasYears() {
        return this == IntervalQualifier.YEAR || this == IntervalQualifier.YEAR_TO_MONTH;
    }
    
    public boolean hasMonths() {
        return this == IntervalQualifier.MONTH || this == IntervalQualifier.YEAR_TO_MONTH;
    }
    
    public boolean hasDays() {
        switch (this) {
            case DAY:
            case DAY_TO_HOUR:
            case DAY_TO_MINUTE:
            case DAY_TO_SECOND: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean hasHours() {
        switch (this) {
            case DAY_TO_HOUR:
            case DAY_TO_MINUTE:
            case DAY_TO_SECOND:
            case HOUR:
            case HOUR_TO_MINUTE:
            case HOUR_TO_SECOND: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean hasMinutes() {
        switch (this) {
            case DAY_TO_MINUTE:
            case DAY_TO_SECOND:
            case HOUR_TO_MINUTE:
            case HOUR_TO_SECOND:
            case MINUTE:
            case MINUTE_TO_SECOND: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean hasSeconds() {
        switch (this) {
            case DAY_TO_SECOND:
            case HOUR_TO_SECOND:
            case MINUTE_TO_SECOND:
            case SECOND: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean hasMultipleFields() {
        return this.ordinal() > 5;
    }
    
    @Override
    public String toString() {
        return this.string;
    }
    
    public String getTypeName(final int n, final int n2) {
        return this.getTypeName(new StringBuilder(), n, n2, false).toString();
    }
    
    public StringBuilder getTypeName(final StringBuilder sb, final int n, final int n2, final boolean b) {
        if (!b) {
            sb.append("INTERVAL ");
        }
        switch (this) {
            case DAY:
            case HOUR:
            case MINUTE:
            case YEAR:
            case MONTH: {
                sb.append(this.string);
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                    break;
                }
                break;
            }
            case SECOND: {
                sb.append(this.string);
                if (n > 0 || n2 >= 0) {
                    sb.append('(').append((n > 0) ? n : 2);
                    if (n2 >= 0) {
                        sb.append(", ").append(n2);
                    }
                    sb.append(')');
                    break;
                }
                break;
            }
            case YEAR_TO_MONTH: {
                sb.append("YEAR");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO MONTH");
                break;
            }
            case DAY_TO_HOUR: {
                sb.append("DAY");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO HOUR");
                break;
            }
            case DAY_TO_MINUTE: {
                sb.append("DAY");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO MINUTE");
                break;
            }
            case DAY_TO_SECOND: {
                sb.append("DAY");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO SECOND");
                if (n2 >= 0) {
                    sb.append('(').append(n2).append(')');
                    break;
                }
                break;
            }
            case HOUR_TO_MINUTE: {
                sb.append("HOUR");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO MINUTE");
                break;
            }
            case HOUR_TO_SECOND: {
                sb.append("HOUR");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO SECOND");
                if (n2 >= 0) {
                    sb.append('(').append(n2).append(')');
                    break;
                }
                break;
            }
            case MINUTE_TO_SECOND: {
                sb.append("MINUTE");
                if (n > 0) {
                    sb.append('(').append(n).append(')');
                }
                sb.append(" TO SECOND");
                if (n2 >= 0) {
                    sb.append('(').append(n2).append(')');
                    break;
                }
                break;
            }
        }
        return sb;
    }
}
