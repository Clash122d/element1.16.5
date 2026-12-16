// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.struc;

public class Stack extends LinkedList
{
    public Object peek() {
        if (this.head == null) {
            return null;
        }
        return this.head.userObject;
    }
    
    public Object pop() {
        return this.removeHead();
    }
    
    public void push(final Object o) {
        this.addToHead(o);
    }
}
