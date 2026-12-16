// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

public class Canonicalizer20010315ExclOmitComments extends Canonicalizer20010315Excl
{
    public Canonicalizer20010315ExclOmitComments() {
        super(false);
    }
    
    @Override
    public final String engineGetURI() {
        return "http://www.w3.org/2001/10/xml-exc-c14n#";
    }
}
