// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.lang.ref.Reference;
import java.lang.ref.PhantomReference;
import java.util.HashMap;
import java.lang.ref.ReferenceQueue;

public class TempFileDeleter
{
    private final ReferenceQueue<Object> queue;
    private final HashMap<PhantomReference<?>, Object> refMap;
    
    private TempFileDeleter() {
        this.queue = new ReferenceQueue<Object>();
        this.refMap = new HashMap<PhantomReference<?>, Object>();
    }
    
    public static TempFileDeleter getInstance() {
        return new TempFileDeleter();
    }
    
    public synchronized Reference<?> addFile(final Object o, final Object referent) {
        if (!(o instanceof String) && !(o instanceof AutoCloseable)) {
            throw DbException.getUnsupportedException("Unsupported resource " + o);
        }
        IOUtils.trace("TempFileDeleter.addFile", (o instanceof String) ? ((String)o) : "-", referent);
        final PhantomReference key = new PhantomReference((T)referent, this.queue);
        this.refMap.put(key, o);
        this.deleteUnused();
        return key;
    }
    
    public synchronized void deleteFile(final Reference<?> key, Object o) {
        if (key != null) {
            final Object remove = this.refMap.remove(key);
            if (remove != null) {
                if (SysProperties.CHECK && o != null && !remove.equals(o)) {
                    throw DbException.getInternalError("f2:" + remove + " f:" + o);
                }
                o = remove;
            }
        }
        if (o instanceof String) {
            final String s = (String)o;
            if (FileUtils.exists(s)) {
                try {
                    IOUtils.trace("TempFileDeleter.deleteFile", s, null);
                    FileUtils.tryDelete(s);
                }
                catch (final Exception ex) {}
            }
        }
        else if (o instanceof AutoCloseable) {
            final AutoCloseable autoCloseable = (AutoCloseable)o;
            try {
                IOUtils.trace("TempFileDeleter.deleteCloseable", "-", null);
                autoCloseable.close();
            }
            catch (final Exception ex2) {}
        }
    }
    
    public void deleteAll() {
        final Iterator iterator = new ArrayList(this.refMap.values()).iterator();
        while (iterator.hasNext()) {
            this.deleteFile(null, iterator.next());
        }
        this.deleteUnused();
    }
    
    public void deleteUnused() {
        while (this.queue != null) {
            final Reference<?> poll = this.queue.poll();
            if (poll == null) {
                break;
            }
            this.deleteFile(poll, null);
        }
    }
    
    public void stopAutoDelete(final Reference<?> key, final Object o) {
        IOUtils.trace("TempFileDeleter.stopAutoDelete", (o instanceof String) ? ((String)o) : "-", key);
        if (key != null) {
            final String remove = this.refMap.remove(key);
            if (SysProperties.CHECK && (remove == null || !remove.equals(o))) {
                throw DbException.getInternalError("f2:" + (Object)remove + ' ' + (Object)((remove == null) ? "" : remove) + " f:" + o);
            }
        }
        this.deleteUnused();
    }
}
