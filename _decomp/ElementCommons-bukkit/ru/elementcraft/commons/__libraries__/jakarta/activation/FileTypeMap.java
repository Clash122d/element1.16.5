// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.WeakHashMap;
import java.io.File;
import java.util.Map;

public abstract class FileTypeMap
{
    private static FileTypeMap defaultMap;
    private static Map<ClassLoader, FileTypeMap> map;
    
    public abstract String getContentType(final File p0);
    
    public abstract String getContentType(final String p0);
    
    public static synchronized void setDefaultFileTypeMap(final FileTypeMap fileTypeMap) {
        final SecurityManager security = System.getSecurityManager();
        if (security != null) {
            try {
                security.checkSetFactory();
            }
            catch (final SecurityException ex) {
                final ClassLoader cl = FileTypeMap.class.getClassLoader();
                if (cl == null || cl.getParent() == null || cl != fileTypeMap.getClass().getClassLoader()) {
                    throw ex;
                }
            }
        }
        FileTypeMap.map.remove(SecuritySupport.getContextClassLoader());
        FileTypeMap.defaultMap = fileTypeMap;
    }
    
    public static synchronized FileTypeMap getDefaultFileTypeMap() {
        if (FileTypeMap.defaultMap != null) {
            return FileTypeMap.defaultMap;
        }
        final ClassLoader tccl = SecuritySupport.getContextClassLoader();
        FileTypeMap def = FileTypeMap.map.get(tccl);
        if (def == null) {
            def = new MimetypesFileTypeMap();
            FileTypeMap.map.put(tccl, def);
        }
        return def;
    }
    
    static {
        FileTypeMap.defaultMap = null;
        FileTypeMap.map = new WeakHashMap<ClassLoader, FileTypeMap>();
    }
}
