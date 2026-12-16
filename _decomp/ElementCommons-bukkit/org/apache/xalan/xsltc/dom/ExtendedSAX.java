// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.xml.sax.ext.DeclHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.ContentHandler;

public interface ExtendedSAX extends ContentHandler, LexicalHandler, DTDHandler, DeclHandler
{
}
