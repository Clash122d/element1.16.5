// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import java.util.Arrays;
import io.netty.util.CharsetUtil;

public class ChannelName implements CharSequence
{
    public static final ChannelName TRACKING;
    private final byte[] name;
    private final String str;
    
    public ChannelName(final byte[] name) {
        this.name = name;
        this.str = new String(name, CharsetUtil.UTF_8);
    }
    
    public ChannelName(final String name) {
        this(name.getBytes(CharsetUtil.UTF_8));
    }
    
    @Override
    public String toString() {
        return this.str;
    }
    
    public byte[] getName() {
        return this.name;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + Arrays.hashCode(this.name);
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChannelName) {
            return Arrays.equals(this.name, ((ChannelName)obj).name);
        }
        return obj instanceof CharSequence && this.toString().equals(obj);
    }
    
    @Override
    public int length() {
        return this.toString().length();
    }
    
    @Override
    public char charAt(final int index) {
        return this.toString().charAt(index);
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        return this.toString().subSequence(start, end);
    }
    
    public boolean isKeyspace() {
        return this.str.startsWith("__keyspace") || this.str.startsWith("__keyevent");
    }
    
    public boolean isTracking() {
        return this.str.equals(ChannelName.TRACKING.toString());
    }
    
    static {
        TRACKING = new ChannelName("__redis__:invalidate");
    }
}
