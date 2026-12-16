// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

public class State
{
    private int batchIndex;
    private int level;
    private Object value;
    
    public State() {
        this.level = -1;
    }
    
    public <T> T getValue() {
        return (T)this.value;
    }
    
    public void setValue(final Object value) {
        this.value = value;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public void incLevel() {
        ++this.level;
    }
    
    public void decLevel() {
        --this.level;
    }
    
    public void setBatchIndex(final int index) {
        this.batchIndex = index;
    }
    
    public int getBatchIndex() {
        return this.batchIndex;
    }
    
    @Override
    public String toString() {
        return "State [batchIndex=" + this.batchIndex + ", level=" + this.level + "]";
    }
}
