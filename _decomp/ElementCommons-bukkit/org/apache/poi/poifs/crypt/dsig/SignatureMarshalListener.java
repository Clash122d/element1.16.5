// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.dsig;

import org.w3c.dom.events.EventListener;
import org.w3c.dom.events.EventTarget;
import org.w3c.dom.Document;

public interface SignatureMarshalListener
{
    void handleElement(final SignatureInfo p0, final Document p1, final EventTarget p2, final EventListener p3);
}
