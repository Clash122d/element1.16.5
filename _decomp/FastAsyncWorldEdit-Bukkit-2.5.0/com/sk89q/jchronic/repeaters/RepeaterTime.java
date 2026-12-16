// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.tags.Tag;
import com.sk89q.jchronic.utils.StringUtils;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;
import java.util.regex.Pattern;
import com.sk89q.jchronic.utils.Tick;

public class RepeaterTime extends Repeater<Tick>
{
    private static final Pattern TIME_PATTERN;
    private Calendar _currentTime;
    
    static {
        TIME_PATTERN = Pattern.compile("^\\d{1,2}(:?\\d{2})?([\\.:]?\\d{2})?$");
    }
    
    public RepeaterTime(final String time) {
        super(null);
        final String t = time.replaceAll(":", "");
        final int length = t.length();
        Tick type;
        if (length <= 2) {
            final int hours = Integer.parseInt(t);
            final int hoursInSeconds = hours * 60 * 60;
            if (hours == 12) {
                type = new Tick(0, true);
            }
            else {
                type = new Tick(hoursInSeconds, true);
            }
        }
        else if (length == 3) {
            final int hoursInSeconds2 = Integer.parseInt(t.substring(0, 1)) * 60 * 60;
            final int minutesInSeconds = Integer.parseInt(t.substring(1)) * 60;
            type = new Tick(hoursInSeconds2 + minutesInSeconds, true);
        }
        else if (length == 4) {
            final boolean ambiguous = time.contains(":") && Integer.parseInt(t.substring(0, 1)) != 0 && Integer.parseInt(t.substring(0, 2)) <= 12;
            final int hours2 = Integer.parseInt(t.substring(0, 2));
            final int hoursInSeconds3 = hours2 * 60 * 60;
            final int minutesInSeconds2 = Integer.parseInt(t.substring(2)) * 60;
            if (hours2 == 12) {
                type = new Tick(0 + minutesInSeconds2, ambiguous);
            }
            else {
                type = new Tick(hoursInSeconds3 + minutesInSeconds2, ambiguous);
            }
        }
        else if (length == 5) {
            final int hoursInSeconds2 = Integer.parseInt(t.substring(0, 1)) * 60 * 60;
            final int minutesInSeconds = Integer.parseInt(t.substring(1, 3)) * 60;
            final int seconds = Integer.parseInt(t.substring(3));
            type = new Tick(hoursInSeconds2 + minutesInSeconds + seconds, true);
        }
        else {
            if (length != 6) {
                throw new IllegalArgumentException("Time cannot exceed six digits");
            }
            final boolean ambiguous = time.contains(":") && Integer.parseInt(t.substring(0, 1)) != 0 && Integer.parseInt(t.substring(0, 2)) <= 12;
            final int hours2 = Integer.parseInt(t.substring(0, 2));
            final int hoursInSeconds3 = hours2 * 60 * 60;
            final int minutesInSeconds2 = Integer.parseInt(t.substring(2, 4)) * 60;
            final int seconds2 = Integer.parseInt(t.substring(4, 6));
            if (hours2 == 12) {
                type = new Tick(0 + minutesInSeconds2 + seconds2, ambiguous);
            }
            else {
                type = new Tick(hoursInSeconds3 + minutesInSeconds2 + seconds2, ambiguous);
            }
        }
        this.setType(type);
    }
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        final int halfDay = 43200;
        final int fullDay = 86400;
        final Calendar now = this.getNow();
        final Tick tick = this.getType();
        boolean first = false;
        if (this._currentTime == null) {
            first = true;
            final Calendar midnight = Time.ymd(now);
            final Calendar yesterdayMidnight = Time.cloneAndAdd(midnight, 13, -fullDay);
            final Calendar tomorrowMidnight = Time.cloneAndAdd(midnight, 13, fullDay);
            boolean done = false;
            if (pointer == Pointer.PointerType.FUTURE) {
                if (tick.isAmbiguous()) {
                    final List<Calendar> futureDates = new LinkedList<Calendar>();
                    futureDates.add(Time.cloneAndAdd(midnight, 13, tick.intValue()));
                    futureDates.add(Time.cloneAndAdd(midnight, 13, halfDay + tick.intValue()));
                    futureDates.add(Time.cloneAndAdd(tomorrowMidnight, 13, tick.intValue()));
                    for (final Calendar futureDate : futureDates) {
                        if (futureDate.after(now) || futureDate.equals(now)) {
                            this._currentTime = futureDate;
                            done = true;
                            break;
                        }
                    }
                }
                else {
                    final List<Calendar> futureDates = new LinkedList<Calendar>();
                    futureDates.add(Time.cloneAndAdd(midnight, 13, tick.intValue()));
                    futureDates.add(Time.cloneAndAdd(tomorrowMidnight, 13, tick.intValue()));
                    for (final Calendar futureDate : futureDates) {
                        if (futureDate.after(now) || futureDate.equals(now)) {
                            this._currentTime = futureDate;
                            done = true;
                            break;
                        }
                    }
                }
            }
            else if (tick.isAmbiguous()) {
                final List<Calendar> pastDates = new LinkedList<Calendar>();
                pastDates.add(Time.cloneAndAdd(midnight, 13, halfDay + tick.intValue()));
                pastDates.add(Time.cloneAndAdd(midnight, 13, tick.intValue()));
                pastDates.add(Time.cloneAndAdd(yesterdayMidnight, 13, tick.intValue() * 2));
                for (final Calendar pastDate : pastDates) {
                    if (pastDate.before(now) || pastDate.equals(now)) {
                        this._currentTime = pastDate;
                        done = true;
                        break;
                    }
                }
            }
            else {
                final List<Calendar> pastDates = new LinkedList<Calendar>();
                pastDates.add(Time.cloneAndAdd(midnight, 13, tick.intValue()));
                pastDates.add(Time.cloneAndAdd(yesterdayMidnight, 13, tick.intValue()));
                for (final Calendar pastDate : pastDates) {
                    if (pastDate.before(now) || pastDate.equals(now)) {
                        this._currentTime = pastDate;
                        done = true;
                        break;
                    }
                }
            }
            if (!done && this._currentTime == null) {
                throw new IllegalStateException("Current time cannot be null at this point.");
            }
        }
        if (!first) {
            final int increment = tick.isAmbiguous() ? halfDay : fullDay;
            final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
            this._currentTime.add(13, direction * increment);
        }
        return new Span(this._currentTime, Time.cloneAndAdd(this._currentTime, 13, this.getWidth()));
    }
    
    @Override
    protected Span _thisSpan(Pointer.PointerType pointer) {
        if (pointer == Pointer.PointerType.NONE) {
            pointer = Pointer.PointerType.FUTURE;
        }
        return this.nextSpan(pointer);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        throw new IllegalStateException("Not implemented.");
    }
    
    @Override
    public int getWidth() {
        return 1;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-time-" + ((Tag<Object>)this).getType();
    }
    
    public static RepeaterTime scan(final Token token, final List<Token> tokens, final Options options) {
        if (RepeaterTime.TIME_PATTERN.matcher(token.getWord()).matches()) {
            return new RepeaterTime(token.getWord());
        }
        final Integer intStrValue = StringUtils.integerValue(token.getWord());
        if (intStrValue != null) {
            return new RepeaterTime(intStrValue.toString());
        }
        return null;
    }
}
