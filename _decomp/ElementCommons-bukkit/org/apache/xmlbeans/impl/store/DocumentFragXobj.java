// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.DocumentFragment;

class DocumentFragXobj extends NodeXobj implements DocumentFragment
{
    DocumentFragXobj(final Locale l) {
        super(l, 1, 11);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new DocumentFragXobj(l);
    }
}
