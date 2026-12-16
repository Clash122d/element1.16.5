// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public abstract class AbstractInterceptor implements SessionAssociableInterceptor
{
    private final String entityName;
    private transient SharedSessionContractImplementor session;
    private boolean allowLoadOutsideTransaction;
    private String sessionFactoryUuid;
    
    public AbstractInterceptor(final String entityName) {
        this.entityName = entityName;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public SharedSessionContractImplementor getLinkedSession() {
        return this.session;
    }
    
    @Override
    public void setSession(final SharedSessionContractImplementor session) {
        this.session = session;
        if (session != null && !this.allowLoadOutsideTransaction) {
            this.allowLoadOutsideTransaction = session.getFactory().getSessionFactoryOptions().isInitializeLazyStateOutsideTransactionsEnabled();
            if (this.allowLoadOutsideTransaction) {
                this.sessionFactoryUuid = session.getFactory().getUuid();
            }
        }
    }
    
    @Override
    public void unsetSession() {
        this.session = null;
    }
    
    @Override
    public boolean allowLoadOutsideTransaction() {
        return this.allowLoadOutsideTransaction;
    }
    
    @Override
    public String getSessionFactoryUuid() {
        return this.sessionFactoryUuid;
    }
    
    protected abstract Object handleRead(final Object p0, final String p1, final Object p2);
    
    protected abstract Object handleWrite(final Object p0, final String p1, final Object p2, final Object p3);
    
    @Override
    public boolean readBoolean(final Object obj, final String name, final boolean oldValue) {
        return (boolean)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public boolean writeBoolean(final Object obj, final String name, final boolean oldValue, final boolean newValue) {
        return (boolean)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public byte readByte(final Object obj, final String name, final byte oldValue) {
        return (byte)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public byte writeByte(final Object obj, final String name, final byte oldValue, final byte newValue) {
        return (byte)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public char readChar(final Object obj, final String name, final char oldValue) {
        return (char)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public char writeChar(final Object obj, final String name, final char oldValue, final char newValue) {
        return (char)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public short readShort(final Object obj, final String name, final short oldValue) {
        return (short)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public short writeShort(final Object obj, final String name, final short oldValue, final short newValue) {
        return (short)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public int readInt(final Object obj, final String name, final int oldValue) {
        return (int)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public int writeInt(final Object obj, final String name, final int oldValue, final int newValue) {
        return (int)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public float readFloat(final Object obj, final String name, final float oldValue) {
        return (float)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public float writeFloat(final Object obj, final String name, final float oldValue, final float newValue) {
        return (float)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public double readDouble(final Object obj, final String name, final double oldValue) {
        return (double)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public double writeDouble(final Object obj, final String name, final double oldValue, final double newValue) {
        return (double)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public long readLong(final Object obj, final String name, final long oldValue) {
        return (long)this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public long writeLong(final Object obj, final String name, final long oldValue, final long newValue) {
        return (long)this.handleWrite(obj, name, oldValue, newValue);
    }
    
    @Override
    public Object readObject(final Object obj, final String name, final Object oldValue) {
        return this.handleRead(obj, name, oldValue);
    }
    
    @Override
    public Object writeObject(final Object obj, final String name, final Object oldValue, final Object newValue) {
        return this.handleWrite(obj, name, oldValue, newValue);
    }
}
