// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import org.w3c.dom.Element;

public interface NodePickerController
{
    boolean isEditable();
    
    boolean canEdit(final Element p0);
}
