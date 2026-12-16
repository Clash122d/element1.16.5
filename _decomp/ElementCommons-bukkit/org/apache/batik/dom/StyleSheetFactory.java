// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.dom;

import org.w3c.dom.stylesheets.StyleSheet;
import java.util.HashMap;
import org.w3c.dom.Node;

public interface StyleSheetFactory
{
    StyleSheet createStyleSheet(final Node p0, final HashMap<String, String> p1);
}
