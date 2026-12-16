// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.content;

import java.util.TimeZone;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Calendar;

public class Cookie
{
    private final String n;
    private final String v;
    private final String e;
    
    public static String getHTTPTime(final int days) {
        final Calendar calendar = Calendar.getInstance();
        final SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        calendar.add(5, days);
        return dateFormat.format(calendar.getTime());
    }
    
    public Cookie(final String name, final String value) {
        this(name, value, 30);
    }
    
    public Cookie(final String name, final String value, final int numDays) {
        this.n = name;
        this.v = value;
        this.e = getHTTPTime(numDays);
    }
    
    public Cookie(final String name, final String value, final String expires) {
        this.n = name;
        this.v = value;
        this.e = expires;
    }
    
    public String getHTTPHeader() {
        final String fmt = "%s=%s; expires=%s";
        return String.format(fmt, this.n, this.v, this.e);
    }
}
