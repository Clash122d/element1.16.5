// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

class NodeUsage<T>
{
    private final T data;
    private int id;
    
    public NodeUsage(final T data, final int id) {
        this.data = data;
        this.id = id;
    }
    
    public T getData() {
        return this.data;
    }
    
    public int getOwner() {
        return this.id;
    }
    
    public void changeOwner(final int id) {
        this.id = id;
    }
    
    public void use() {
        if (this.id >= 0) {
            this.id = -this.id;
            return;
        }
        throw new RuntimeException("Trying to use already used node");
    }
    
    public boolean isUsed() {
        return this.id < 0;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{data: " + this.data + ", id: " + this.id + "}";
    }
}
