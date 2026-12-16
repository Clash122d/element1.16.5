// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.classfile;

import java.io.DataInputStream;

public interface AttributeReader
{
    Attribute createAttribute(final int p0, final int p1, final DataInputStream p2, final ConstantPool p3);
}
