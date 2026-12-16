// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

public interface PDAppearanceHandler
{
    void generateAppearanceStreams();
    
    void generateNormalAppearance();
    
    void generateRolloverAppearance();
    
    void generateDownAppearance();
}
