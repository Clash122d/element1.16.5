// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileInputStream;

public interface INBTIO<T>
{
    T read(final FileInputStream p0) throws IOException;
    
    void save(final T p0, final FileOutputStream p1) throws IOException;
}
