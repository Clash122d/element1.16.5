// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.json;

public class Path
{
    public static final Path ROOT_PATH;
    private final String strPath;
    
    public Path(final String strPath) {
        this.strPath = strPath;
    }
    
    @Override
    public String toString() {
        return this.strPath;
    }
    
    public static Path of(final String strPath) {
        return new Path(strPath);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj != null && obj instanceof Path && (obj == this || this.toString().equals(((Path)obj).toString()));
    }
    
    @Override
    public int hashCode() {
        return this.strPath.hashCode();
    }
    
    static {
        ROOT_PATH = new Path(".");
    }
}
