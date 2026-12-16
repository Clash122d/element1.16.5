// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.internal;

interface Linked<T extends Linked<T>>
{
    T getPrevious();
    
    void setPrevious(final T p0);
    
    T getNext();
    
    void setNext(final T p0);
}
