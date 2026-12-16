// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.util.NoSuchElementException;
import java.util.Iterator;

class PDOutlineItemIterator implements Iterator<PDOutlineItem>
{
    private PDOutlineItem currentItem;
    private final PDOutlineItem startingItem;
    
    PDOutlineItemIterator(final PDOutlineItem startingItem) {
        this.startingItem = startingItem;
    }
    
    @Override
    public boolean hasNext() {
        return this.startingItem != null && (this.currentItem == null || (this.currentItem.getNextSibling() != null && !this.startingItem.equals(this.currentItem.getNextSibling())));
    }
    
    @Override
    public PDOutlineItem next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.currentItem == null) {
            this.currentItem = this.startingItem;
        }
        else {
            this.currentItem = this.currentItem.getNextSibling();
        }
        return this.currentItem;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
