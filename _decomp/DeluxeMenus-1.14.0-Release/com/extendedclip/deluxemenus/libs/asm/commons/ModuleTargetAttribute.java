// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import com.extendedclip.deluxemenus.libs.asm.ByteVector;
import com.extendedclip.deluxemenus.libs.asm.ClassWriter;
import com.extendedclip.deluxemenus.libs.asm.Label;
import com.extendedclip.deluxemenus.libs.asm.ClassReader;
import com.extendedclip.deluxemenus.libs.asm.Attribute;

public final class ModuleTargetAttribute extends Attribute
{
    public String platform;
    
    public ModuleTargetAttribute(final String platform) {
        super("ModuleTarget");
        this.platform = platform;
    }
    
    public ModuleTargetAttribute() {
        this(null);
    }
    
    @Override
    protected Attribute read(final ClassReader classReader, final int offset, final int length, final char[] charBuffer, final int codeOffset, final Label[] labels) {
        return new ModuleTargetAttribute(classReader.readUTF8(offset, charBuffer));
    }
    
    @Override
    protected ByteVector write(final ClassWriter classWriter, final byte[] code, final int codeLength, final int maxStack, final int maxLocals) {
        final ByteVector byteVector = new ByteVector();
        byteVector.putShort((this.platform == null) ? 0 : classWriter.newUTF8(this.platform));
        return byteVector;
    }
}
