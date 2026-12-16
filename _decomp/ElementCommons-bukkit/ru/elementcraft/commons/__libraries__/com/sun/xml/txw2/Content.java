// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.xml.txw2;

abstract class Content
{
    private Content next;
    
    final Content getNext() {
        return this.next;
    }
    
    final void setNext(final Document doc, final Content next) {
        assert next != null;
        assert this.next == null : "next of " + this + " is already set to " + this.next;
        this.next = next;
        doc.run();
    }
    
    boolean isReadyToCommit() {
        return true;
    }
    
    abstract boolean concludesPendingStartTag();
    
    abstract void accept(final ContentVisitor p0);
    
    public void written() {
    }
}
