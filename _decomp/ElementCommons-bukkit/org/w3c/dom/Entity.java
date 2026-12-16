// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom;

public interface Entity extends Node
{
    String getPublicId();
    
    String getSystemId();
    
    String getNotationName();
    
    String getInputEncoding();
    
    String getXmlEncoding();
    
    String getXmlVersion();
}
