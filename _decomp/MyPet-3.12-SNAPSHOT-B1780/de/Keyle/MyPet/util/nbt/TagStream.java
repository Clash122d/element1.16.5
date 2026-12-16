// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import java.util.zip.GZIPInputStream;
import java.io.InputStream;

public class TagStream
{
    public static TagCompound readTag(InputStream inputStream, final boolean comressed) throws IOException {
        if (comressed) {
            inputStream = new GZIPInputStream(inputStream);
        }
        final DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(inputStream));
        try {
            return readRoot(dataInputStream);
        }
        finally {
            dataInputStream.close();
        }
    }
    
    public static void writeTag(final TagCompound tagCompound, OutputStream outputStream, final boolean comressed) throws IOException {
        if (comressed) {
            outputStream = new GZIPOutputStream(outputStream);
        }
        final DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        try {
            writeRoot(tagCompound, dataOutputStream);
        }
        finally {
            dataOutputStream.close();
        }
    }
    
    public static TagCompound readTag(final byte[] bytes, final boolean compressed) throws IOException {
        InputStream inputStream = new ByteArrayInputStream(bytes);
        if (compressed) {
            inputStream = new GZIPInputStream(inputStream);
        }
        final DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(inputStream));
        try {
            return readRoot(dataInputStream);
        }
        finally {
            dataInputStream.close();
        }
    }
    
    public static byte[] writeTag(final TagCompound tagCompound, final boolean compressed) throws IOException {
        OutputStream outputStream;
        final ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream)(outputStream = new ByteArrayOutputStream());
        if (compressed) {
            outputStream = new GZIPOutputStream(outputStream);
        }
        final DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        try {
            writeRoot(tagCompound, dataOutputStream);
        }
        finally {
            dataOutputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }
    
    public static TagCompound readRoot(final DataInput dataInput) throws IOException {
        final TagBase tagBase = readTags(dataInput, 0);
        if (tagBase instanceof TagCompound) {
            return (TagCompound)tagBase;
        }
        throw new IOException("Root tag must be a TagCompound");
    }
    
    private static void writeRoot(final TagCompound tagCompound, final DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(TagType.Compound.getTypeId());
        dataOutput.writeUTF("");
        tagCompound.write(dataOutput);
    }
    
    private static TagBase readTags(final DataInput dataInput, final int depth) throws IOException {
        final byte tagTypeId = dataInput.readByte();
        if (tagTypeId != TagType.Compound.getTypeId()) {
            return new TagEnd();
        }
        dataInput.readUTF();
        final TagType type = TagType.getTypeById(tagTypeId);
        final TagBase newTag = type.createNewTag();
        try {
            newTag.load(dataInput, depth);
        }
        catch (final IOException ex) {}
        return newTag;
    }
}
