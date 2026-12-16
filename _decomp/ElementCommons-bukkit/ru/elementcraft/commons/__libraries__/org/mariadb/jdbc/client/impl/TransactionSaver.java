// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.RedoableClientMessage;

public class TransactionSaver
{
    private final RedoableClientMessage[] buffers;
    private int idx;
    private boolean dirty;
    
    public TransactionSaver(final int transactionReplaySize) {
        this.idx = 0;
        this.dirty = false;
        this.buffers = new RedoableClientMessage[transactionReplaySize];
    }
    
    public void add(final RedoableClientMessage clientMessage) {
        if (this.idx < this.buffers.length) {
            this.buffers[this.idx++] = clientMessage;
        }
        else {
            this.dirty = true;
        }
    }
    
    public void clear() {
        Arrays.fill(this.buffers, null);
        this.dirty = false;
        this.idx = 0;
    }
    
    public int getIdx() {
        return this.idx;
    }
    
    public boolean isDirty() {
        return this.dirty;
    }
    
    public RedoableClientMessage[] getBuffers() {
        return this.buffers;
    }
}
