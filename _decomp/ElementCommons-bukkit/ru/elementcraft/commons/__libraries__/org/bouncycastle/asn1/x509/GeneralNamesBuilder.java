// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509;

import java.util.Vector;

public class GeneralNamesBuilder
{
    private Vector names;
    
    public GeneralNamesBuilder() {
        this.names = new Vector();
    }
    
    public GeneralNamesBuilder addNames(final GeneralNames generalNames) {
        final GeneralName[] names = generalNames.getNames();
        for (int i = 0; i != names.length; ++i) {
            this.names.addElement(names[i]);
        }
        return this;
    }
    
    public GeneralNamesBuilder addName(final GeneralName obj) {
        this.names.addElement(obj);
        return this;
    }
    
    public GeneralNames build() {
        final GeneralName[] array = new GeneralName[this.names.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = (GeneralName)this.names.elementAt(i);
        }
        return new GeneralNames(array);
    }
}
