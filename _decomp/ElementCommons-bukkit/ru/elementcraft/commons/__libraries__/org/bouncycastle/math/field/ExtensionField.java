// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field;

public interface ExtensionField extends FiniteField
{
    FiniteField getSubfield();
    
    int getDegree();
}
