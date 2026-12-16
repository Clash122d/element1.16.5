// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.lang.ref.WeakReference;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;

class DelayedDatabaseCloser extends Thread
{
    private final Trace trace;
    private volatile WeakReference<Database> databaseRef;
    private int delayInMillis;
    
    DelayedDatabaseCloser(final Database referent, final int delayInMillis) {
        this.databaseRef = new WeakReference<Database>(referent);
        this.delayInMillis = delayInMillis;
        this.trace = referent.getTrace(2);
        this.setName("H2 Close Delay " + referent.getShortName());
        this.setDaemon(true);
        this.start();
    }
    
    void reset() {
        this.databaseRef = null;
    }
    
    @Override
    public void run() {
        while (this.delayInMillis > 0) {
            try {
                final int n = 100;
                Thread.sleep(n);
                this.delayInMillis -= n;
            }
            catch (final Exception ex) {}
            final WeakReference<Database> databaseRef = this.databaseRef;
            if (databaseRef == null || databaseRef.get() == null) {
                return;
            }
        }
        final WeakReference<Database> databaseRef2 = this.databaseRef;
        final Database database;
        if (databaseRef2 != null && (database = databaseRef2.get()) != null) {
            try {
                database.close(false);
            }
            catch (final RuntimeException ex2) {
                try {
                    this.trace.error(ex2, "could not close the database");
                }
                catch (final Throwable exception) {
                    ex2.addSuppressed(exception);
                    throw ex2;
                }
            }
        }
    }
}
