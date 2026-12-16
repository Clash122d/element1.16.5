// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import com.extendedclip.deluxemenus.libs.asm.ByteVector;
import com.extendedclip.deluxemenus.libs.asm.ClassWriter;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.asm.Label;
import com.extendedclip.deluxemenus.libs.asm.ClassReader;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.Attribute;

public final class ModuleHashesAttribute extends Attribute
{
    public String algorithm;
    public List<String> modules;
    public List<byte[]> hashes;
    
    public ModuleHashesAttribute(final String algorithm, final List<String> modules, final List<byte[]> hashes) {
        super("ModuleHashes");
        this.algorithm = algorithm;
        this.modules = modules;
        this.hashes = hashes;
    }
    
    public ModuleHashesAttribute() {
        this(null, null, null);
    }
    
    @Override
    protected Attribute read(final ClassReader classReader, final int offset, final int length, final char[] charBuffer, final int codeAttributeOffset, final Label[] labels) {
        int currentOffset = offset;
        final String hashAlgorithm = classReader.readUTF8(currentOffset, charBuffer);
        currentOffset += 2;
        final int numModules = classReader.readUnsignedShort(currentOffset);
        currentOffset += 2;
        final ArrayList<String> moduleList = new ArrayList<String>(numModules);
        final ArrayList<byte[]> hashList = new ArrayList<byte[]>(numModules);
        for (int i = 0; i < numModules; ++i) {
            final String module = classReader.readModule(currentOffset, charBuffer);
            currentOffset += 2;
            moduleList.add(module);
            final int hashLength = classReader.readUnsignedShort(currentOffset);
            currentOffset += 2;
            final byte[] hash = new byte[hashLength];
            for (int j = 0; j < hashLength; ++j) {
                hash[j] = (byte)(classReader.readByte(currentOffset) & 0xFF);
                ++currentOffset;
            }
            hashList.add(hash);
        }
        return new ModuleHashesAttribute(hashAlgorithm, moduleList, hashList);
    }
    
    @Override
    protected ByteVector write(final ClassWriter classWriter, final byte[] code, final int codeLength, final int maxStack, final int maxLocals) {
        final ByteVector byteVector = new ByteVector();
        byteVector.putShort(classWriter.newUTF8(this.algorithm));
        if (this.modules == null) {
            byteVector.putShort(0);
        }
        else {
            final int numModules = this.modules.size();
            byteVector.putShort(numModules);
            for (int i = 0; i < numModules; ++i) {
                final String module = this.modules.get(i);
                final byte[] hash = this.hashes.get(i);
                byteVector.putShort(classWriter.newModule(module)).putShort(hash.length).putByteArray(hash, 0, hash.length);
            }
        }
        return byteVector;
    }
}
