// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;

interface Subsetter
{
    void addToSubset(final int p0);
    
    void subset() throws IOException;
}
