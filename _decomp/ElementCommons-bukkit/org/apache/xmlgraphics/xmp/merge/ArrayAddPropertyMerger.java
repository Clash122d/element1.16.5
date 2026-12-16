// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.merge;

import org.apache.xmlgraphics.xmp.XMPArray;
import org.apache.xmlgraphics.xmp.XMPArrayType;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPProperty;

public class ArrayAddPropertyMerger implements PropertyMerger
{
    @Override
    public void merge(final XMPProperty sourceProp, final Metadata target) {
        final XMPProperty existing = target.getProperty(sourceProp.getName());
        if (existing == null) {
            target.setProperty(sourceProp);
        }
        else {
            final XMPArray array = existing.convertSimpleValueToArray(XMPArrayType.SEQ);
            final XMPArray otherArray = sourceProp.getArrayValue();
            if (otherArray == null) {
                if (sourceProp.getXMLLang() != null) {
                    array.add(sourceProp.getValue().toString(), sourceProp.getXMLLang());
                }
                else {
                    array.add(sourceProp.getValue());
                }
            }
            else {
                for (int i = 0, c = otherArray.getSize(); i < c; ++i) {
                    array.add(otherArray.getValue(i));
                }
            }
        }
    }
}
