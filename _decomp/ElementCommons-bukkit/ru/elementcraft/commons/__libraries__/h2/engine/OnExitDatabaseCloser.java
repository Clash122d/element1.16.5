// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.util.Iterator;
import java.util.WeakHashMap;

class OnExitDatabaseCloser extends Thread
{
    private static final WeakHashMap<Database, Void> DATABASES;
    private static final Thread INSTANCE;
    private static boolean registered;
    private static boolean terminated;
    
    static synchronized void register(final Database key) {
        if (OnExitDatabaseCloser.terminated) {
            return;
        }
        OnExitDatabaseCloser.DATABASES.put(key, null);
        if (!OnExitDatabaseCloser.registered) {
            OnExitDatabaseCloser.registered = true;
            try {
                Runtime.getRuntime().addShutdownHook(OnExitDatabaseCloser.INSTANCE);
            }
            catch (final IllegalStateException ex) {}
            catch (final SecurityException ex2) {}
        }
    }
    
    static synchronized void unregister(final Database key) {
        if (OnExitDatabaseCloser.terminated) {
            return;
        }
        OnExitDatabaseCloser.DATABASES.remove(key);
        if (OnExitDatabaseCloser.DATABASES.isEmpty() && OnExitDatabaseCloser.registered) {
            try {
                Runtime.getRuntime().removeShutdownHook(OnExitDatabaseCloser.INSTANCE);
            }
            catch (final IllegalStateException ex) {}
            catch (final SecurityException ex2) {}
            OnExitDatabaseCloser.registered = false;
        }
    }
    
    private static void onShutdown() {
        synchronized (OnExitDatabaseCloser.class) {
            OnExitDatabaseCloser.terminated = true;
        }
        Throwable t = null;
        for (final Database database : OnExitDatabaseCloser.DATABASES.keySet()) {
            try {
                database.close(true);
            }
            catch (final RuntimeException exception) {
                try {
                    database.getTrace(2).error(exception, "could not close the database");
                }
                catch (final Throwable exception2) {
                    exception.addSuppressed(exception2);
                    if (t == null) {
                        t = exception;
                        continue;
                    }
                    t.addSuppressed(exception);
                }
            }
        }
        if (t != null) {
            throw t;
        }
    }
    
    private OnExitDatabaseCloser() {
    }
    
    @Override
    public void run() {
        onShutdown();
    }
    
    static {
        DATABASES = new WeakHashMap<Database, Void>();
        INSTANCE = new OnExitDatabaseCloser();
    }
}
