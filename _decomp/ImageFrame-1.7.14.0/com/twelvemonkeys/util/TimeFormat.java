// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.text.ParsePosition;
import java.text.FieldPosition;
import java.util.StringTokenizer;
import java.util.Vector;
import java.text.Format;

public class TimeFormat extends Format
{
    static final String MINUTE = "m";
    static final String SECOND = "s";
    static final String TIME = "S";
    static final String ESCAPE = "\\";
    private static final TimeFormat DEFAULT_FORMAT;
    protected String formatString;
    protected TimeFormatter[] formatter;
    
    static void main(final String[] array) {
        TimeFormat timeFormat = null;
        if (array.length >= 3) {
            System.out.println("Creating out TimeFormat: \"" + array[2] + "\"");
            timeFormat = new TimeFormat(array[2]);
        }
        TimeFormat default_FORMAT;
        if (array.length >= 2) {
            System.out.println("Creating in TimeFormat: \"" + array[1] + "\"");
            default_FORMAT = new TimeFormat(array[1]);
        }
        else {
            System.out.println("Using default format for in");
            default_FORMAT = TimeFormat.DEFAULT_FORMAT;
        }
        if (timeFormat == null) {
            timeFormat = default_FORMAT;
        }
        Time parse;
        if (array.length >= 1) {
            System.out.println("Parsing: \"" + array[0] + "\" with format \"" + default_FORMAT.formatString + "\"");
            parse = default_FORMAT.parse(array[0]);
        }
        else {
            parse = new Time();
        }
        System.out.println("Time is \"" + timeFormat.format(parse) + "\" according to format \"" + timeFormat.formatString + "\"");
    }
    
    public TimeFormat(final String s) {
        this.formatString = null;
        this.formatString = s;
        final Vector vector = new Vector();
        final StringTokenizer stringTokenizer = new StringTokenizer(s, "\\msS", true);
        String s2 = null;
        int n = 0;
        while (stringTokenizer.hasMoreElements()) {
            String anObject = stringTokenizer.nextToken();
            if (s2 != null && s2.equals("\\")) {
                anObject = ((anObject != null) ? anObject : "") + (stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : "");
                s2 = null;
                n = 0;
            }
            if (s2 == null || s2.equals(anObject)) {
                ++n;
                s2 = anObject;
            }
            else {
                if (s2.equals("m")) {
                    vector.add(new MinutesFormatter(n));
                }
                else if (s2.equals("s")) {
                    vector.add(new SecondsFormatter(n));
                }
                else if (s2.equals("S")) {
                    vector.add(new SecondsFormatter(-1));
                }
                else {
                    vector.add(new TextFormatter(s2));
                }
                n = 1;
                s2 = anObject;
            }
        }
        if (s2 != null) {
            if (s2.equals("m")) {
                vector.add(new MinutesFormatter(n));
            }
            else if (s2.equals("s")) {
                vector.add(new SecondsFormatter(n));
            }
            else if (s2.equals("S")) {
                vector.add(new SecondsFormatter(-1));
            }
            else {
                vector.add(new TextFormatter(s2));
            }
        }
        this.formatter = vector.toArray(new TimeFormatter[vector.size()]);
    }
    
    public static TimeFormat getInstance() {
        return TimeFormat.DEFAULT_FORMAT;
    }
    
    public String getFormatString() {
        return this.formatString;
    }
    
    @Override
    public StringBuffer format(final Object obj, final StringBuffer sb, final FieldPosition fieldPosition) {
        if (!(obj instanceof Time)) {
            throw new IllegalArgumentException("Must be instance of " + Time.class);
        }
        return sb.append(this.format(obj));
    }
    
    public String format(final Time time) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.formatter.length; ++i) {
            sb.append(this.formatter[i].format(time));
        }
        return sb.toString();
    }
    
    @Override
    public Object parseObject(final String s, final ParsePosition parsePosition) {
        final Time parse = this.parse(s);
        parsePosition.setIndex(s.length());
        return parse;
    }
    
    public Time parse(final String s) {
        final Time time = new Time();
        int seconds = 0;
        int int1 = 0;
        int n = 0;
        int n2 = 0;
        boolean b = false;
        for (int n3 = 0; n3 < this.formatter.length && n + n2 < s.length(); ++n3) {
            n += n2;
            if (this.formatter[n3] instanceof MinutesFormatter) {
                if (n3 + 1 < this.formatter.length && this.formatter[n3 + 1] instanceof TextFormatter) {
                    n2 = s.indexOf(((TextFormatter)this.formatter[n3 + 1]).text, n);
                    if (n2 < 0) {
                        n2 = s.length();
                    }
                }
                else if (n3 + 1 >= this.formatter.length) {
                    n2 = s.length();
                }
                else {
                    n2 = this.formatter[n3].digits;
                }
                if (n2 > n) {
                    int1 = Integer.parseInt(s.substring(n, n2));
                }
            }
            else if (this.formatter[n3] instanceof SecondsFormatter) {
                if (this.formatter[n3].digits == -1) {
                    int endIndex;
                    if (n3 + 1 < this.formatter.length && this.formatter[n3 + 1] instanceof TextFormatter) {
                        endIndex = s.indexOf(((TextFormatter)this.formatter[n3 + 1]).text, n);
                    }
                    else {
                        if (n3 + 1 < this.formatter.length) {
                            n2 = 0;
                            continue;
                        }
                        endIndex = s.length();
                    }
                    seconds = Integer.parseInt(s.substring(n, endIndex));
                    b = true;
                    break;
                }
                if (n3 + 1 < this.formatter.length && this.formatter[n3 + 1] instanceof TextFormatter) {
                    n2 = s.indexOf(((TextFormatter)this.formatter[n3 + 1]).text, n);
                }
                else if (n3 + 1 >= this.formatter.length) {
                    n2 = s.length();
                }
                else {
                    n2 = this.formatter[n3].digits;
                }
                seconds = Integer.parseInt(s.substring(n, n2));
            }
            else if (this.formatter[n3] instanceof TextFormatter) {
                n2 = this.formatter[n3].digits;
            }
        }
        if (!b) {
            time.setMinutes(int1);
        }
        time.setSeconds(seconds);
        return time;
    }
    
    static {
        DEFAULT_FORMAT = new TimeFormat("m:ss");
    }
}
