// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.trace;

import javax.xml.transform.TransformerException;

public interface TraceListenerEx extends TraceListener
{
    void selectEnd(final EndSelectionEvent p0) throws TransformerException;
}
