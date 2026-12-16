// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.json;

public class Path2
{
    public static final Path2 ROOT_PATH;
    private final String str;
    
    public Path2(final String str) {
        if (str == null) {
            throw new NullPointerException("Path cannot be null.");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Path cannot be empty.");
        }
        if (str.charAt(0) == '$') {
            this.str = str;
        }
        else if (str.charAt(0) == '.') {
            this.str = '$' + str;
        }
        else {
            this.str = "$." + str;
        }
    }
    
    @Override
    public String toString() {
        return this.str;
    }
    
    public static Path2 of(final String path) {
        return new Path2(path);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj != null && obj instanceof Path2 && (obj == this || this.toString().equals(((Path2)obj).toString()));
    }
    
    @Override
    public int hashCode() {
        return this.str.hashCode();
    }
    
    static {
        ROOT_PATH = new Path2("$");
    }
}
