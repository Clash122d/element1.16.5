// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.time;

import java.util.Objects;
import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;

@Deprecated
public class JulianDate implements Serializable, Cloneable
{
    public static final JulianDate JD_1970;
    public static final JulianDate JD_2001;
    private static final JulianDate JD_RJD_0;
    private static final JulianDate JD_MJD_0;
    private static final JulianDate JD_TJD_0;
    protected int integer;
    protected double fraction;
    
    public static JulianDate of(final double jd) {
        final int integer = (int)jd;
        final double fraction = jd - integer;
        return of(integer, fraction);
    }
    
    public static JulianDate of(final LocalDateTime localDateTime) {
        return of(localDateTime.getYear(), localDateTime.getMonth().getValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond(), localDateTime.getNano() / 1000000);
    }
    
    public static JulianDate of(final LocalDate localDate) {
        return of(localDate.getYear(), localDate.getMonth().getValue(), localDate.getDayOfMonth(), 0, 0, 0, 0);
    }
    
    public static JulianDate of(final Instant instant) {
        return of(instant.atZone(ZoneOffset.UTC).toLocalDateTime());
    }
    
    public static JulianDate of(final long milliseconds) {
        return of(Instant.ofEpochMilli(milliseconds));
    }
    
    public static JulianDate of(final int i, final double f) {
        return new JulianDate(i, f);
    }
    
    public static JulianDate of(int year, int month, int day, final int hour, final int minute, final int second, final int millisecond) {
        if (month > 12 || month < -12) {
            final int delta = --month / 12;
            year += delta;
            month -= delta * 12;
            ++month;
        }
        if (month < 0) {
            --year;
            month += 12;
        }
        double frac = hour / 24.0 + minute / 1440.0 + second / 86400.0 + millisecond / 8.64E7;
        if (frac < 0.0) {
            final int delta2 = (int)(-frac) + 1;
            frac += delta2;
            day -= delta2;
        }
        final double gyr = year + 0.01 * month + 1.0E-4 * (day + frac) + 1.0E-9;
        int iy0;
        int im0;
        if (month <= 2) {
            iy0 = year - 1;
            im0 = month + 12;
        }
        else {
            iy0 = year;
            im0 = month;
        }
        final int ia = iy0 / 100;
        final int ib = 2 - ia + (ia >> 2);
        int jd;
        if (year <= 0) {
            jd = (int)(365.25 * iy0 - 0.75) + (int)(30.6001 * (im0 + 1)) + day + 1720994;
        }
        else {
            jd = (int)(365.25 * iy0) + (int)(30.6001 * (im0 + 1)) + day + 1720994;
        }
        if (gyr >= 1582.1015) {
            jd += ib;
        }
        return of(jd, frac + 0.5);
    }
    
    public static JulianDate of(final BigDecimal bd) {
        final double d = bd.doubleValue();
        final int integer = (int)d;
        final double fraction = bd.subtract(new BigDecimal(integer)).doubleValue();
        return of(integer, fraction);
    }
    
    public static JulianDate now() {
        return of(Instant.now());
    }
    
    public int getInteger() {
        return this.integer;
    }
    
    public double getFraction() {
        return this.fraction;
    }
    
    public int getSignificantFraction() {
        return (int)(this.fraction * 1.0E8);
    }
    
    public int getJulianDayNumber() {
        if (this.fraction >= 0.5) {
            return this.integer + 1;
        }
        return this.integer;
    }
    
    public JulianDate(final int i, final double f) {
        this.integer = i;
        this.fraction = f;
        final int fi = (int)this.fraction;
        this.fraction -= fi;
        this.integer += fi;
        if (this.fraction < 0.0) {
            ++this.fraction;
            --this.integer;
        }
    }
    
    public double toDouble() {
        return this.integer + this.fraction;
    }
    
    public BigDecimal toBigDecimal() {
        return new BigDecimal(this.integer).add(new BigDecimal(this.fraction));
    }
    
    @Override
    public String toString() {
        String s = Double.toString(this.fraction);
        final int i = s.indexOf(46);
        s = s.substring(i);
        return this.integer + s;
    }
    
    public long toMilliseconds() {
        return this.toInstant().toEpochMilli();
    }
    
    public Instant toInstant() {
        return this.toLocalDateTime().toInstant(ZoneOffset.UTC);
    }
    
    public LocalDateTime toLocalDateTime() {
        int ka = (int)(this.fraction + 0.5);
        final int jd = this.integer + ka;
        final double frac = this.fraction + 0.5 - ka;
        ka = jd;
        if (jd >= 2299161) {
            final int ialp = (int)((jd - 1867216.25) / 36524.25);
            ka = jd + 1 + ialp - (ialp >> 2);
        }
        final int kb = ka + 1524;
        final int kc = (int)((kb - 122.1) / 365.25);
        final int kd = (int)(kc * 365.25);
        final int ke = (int)((kb - kd) / 30.6001);
        int day = kb - kd - (int)(ke * 30.6001);
        int month;
        if (ke > 13) {
            month = ke - 13;
        }
        else {
            month = ke - 1;
        }
        if (month == 2 && day > 28) {
            day = 29;
        }
        int year;
        if (month == 2 && day == 29 && ke == 3) {
            year = kc - 4716;
        }
        else if (month > 2) {
            year = kc - 4716;
        }
        else {
            year = kc - 4715;
        }
        final int time_year = year;
        final int time_month = month;
        final int time_day = day;
        final double d_hour = frac * 24.0;
        final int time_hour = (int)d_hour;
        final double d_minute = (d_hour - time_hour) * 60.0;
        final int time_minute = (int)d_minute;
        final double d_second = (d_minute - time_minute) * 60.0;
        final int time_second = (int)d_second;
        final double d_millis = (d_second - time_second) * 1000.0;
        final int time_millisecond = (int)Math.round(d_millis);
        return LocalDateTime.of(time_year, time_month, time_day, time_hour, time_minute, time_second).plusNanos(time_millisecond * 1000000L);
    }
    
    public JulianDate add(final JulianDate jds) {
        final int i = this.integer + jds.integer;
        final double f = this.fraction + jds.fraction;
        return new JulianDate(i, f);
    }
    
    public JulianDate add(final double delta) {
        return this.add(of(delta));
    }
    
    public JulianDate sub(final JulianDate jds) {
        final int i = this.integer - jds.integer;
        final double f = this.fraction - jds.fraction;
        return new JulianDate(i, f);
    }
    
    public JulianDate sub(final double delta) {
        return this.sub(of(delta));
    }
    
    public int daysBetween(final JulianDate otherDate) {
        return Math.abs(this.daysSpan(otherDate));
    }
    
    public int daysSpan(final JulianDate otherDate) {
        final int now = this.getJulianDayNumber();
        final int then = otherDate.getJulianDayNumber();
        return now - then;
    }
    
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        final JulianDate stamp = (JulianDate)object;
        return stamp.integer == this.integer && Double.compare(stamp.fraction, this.fraction) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.integer, this.fraction);
    }
    
    @Override
    protected JulianDate clone() {
        return new JulianDate(this.integer, this.fraction);
    }
    
    public JulianDate getReducedJulianDate() {
        return this.sub(JulianDate.JD_RJD_0);
    }
    
    public JulianDate getModifiedJulianDate() {
        return this.sub(JulianDate.JD_MJD_0);
    }
    
    public JulianDate getTruncatedJulianDate() {
        return this.sub(JulianDate.JD_TJD_0);
    }
    
    public static JulianDate fromReducedJulianDate(final double rjd) {
        return JulianDate.JD_RJD_0.add(rjd);
    }
    
    public static JulianDate fromModifiedJulianDate(final double mjd) {
        return JulianDate.JD_MJD_0.add(mjd);
    }
    
    public static JulianDate fromTruncatedJulianDate(final double tjd) {
        return JulianDate.JD_TJD_0.add(tjd);
    }
    
    static {
        JD_1970 = new JulianDate(2440587, 0.5);
        JD_2001 = new JulianDate(2451910, 0.5);
        JD_RJD_0 = new JulianDate(2400000, 0.0);
        JD_MJD_0 = new JulianDate(2400000, 0.5);
        JD_TJD_0 = new JulianDate(2440000, 0.5);
    }
}
