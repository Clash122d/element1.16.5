// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.io.DataOutput;
import java.util.Arrays;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import com.extendedclip.deluxemenus.libs.asm.FieldVisitor;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import java.util.ArrayList;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.asm.ClassVisitor;

public class SerialVersionUIDAdder extends ClassVisitor
{
    private static final String CLINIT = "<clinit>";
    private boolean computeSvuid;
    private boolean hasSvuid;
    private int access;
    private String name;
    private String[] interfaces;
    private Collection<Item> svuidFields;
    private boolean hasStaticInitializer;
    private Collection<Item> svuidConstructors;
    private Collection<Item> svuidMethods;
    
    public SerialVersionUIDAdder(final ClassVisitor classVisitor) {
        this(458752, classVisitor);
        if (this.getClass() != SerialVersionUIDAdder.class) {
            throw new IllegalStateException();
        }
    }
    
    protected SerialVersionUIDAdder(final int api, final ClassVisitor classVisitor) {
        super(api, classVisitor);
    }
    
    @Override
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        this.computeSvuid = ((access & 0x4000) == 0x0);
        if (this.computeSvuid) {
            this.name = name;
            this.access = access;
            this.interfaces = interfaces.clone();
            this.svuidFields = new ArrayList<Item>();
            this.svuidConstructors = new ArrayList<Item>();
            this.svuidMethods = new ArrayList<Item>();
        }
        super.visit(version, access, name, signature, superName, interfaces);
    }
    
    @Override
    public MethodVisitor visitMethod(final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        if (this.computeSvuid) {
            if ("<clinit>".equals(name)) {
                this.hasStaticInitializer = true;
            }
            final int mods = access & 0xD3F;
            if ((access & 0x2) == 0x0) {
                if ("<init>".equals(name)) {
                    this.svuidConstructors.add(new Item(name, mods, descriptor));
                }
                else if (!"<clinit>".equals(name)) {
                    this.svuidMethods.add(new Item(name, mods, descriptor));
                }
            }
        }
        return super.visitMethod(access, name, descriptor, signature, exceptions);
    }
    
    @Override
    public FieldVisitor visitField(final int access, final String name, final String desc, final String signature, final Object value) {
        if (this.computeSvuid) {
            if ("serialVersionUID".equals(name)) {
                this.computeSvuid = false;
                this.hasSvuid = true;
            }
            if ((access & 0x2) == 0x0 || (access & 0x88) == 0x0) {
                final int mods = access & 0xDF;
                this.svuidFields.add(new Item(name, mods, desc));
            }
        }
        return super.visitField(access, name, desc, signature, value);
    }
    
    @Override
    public void visitInnerClass(final String innerClassName, final String outerName, final String innerName, final int innerClassAccess) {
        if (this.name != null && this.name.equals(innerClassName)) {
            this.access = innerClassAccess;
        }
        super.visitInnerClass(innerClassName, outerName, innerName, innerClassAccess);
    }
    
    @Override
    public void visitEnd() {
        if (this.computeSvuid && !this.hasSvuid) {
            try {
                this.addSVUID(this.computeSVUID());
            }
            catch (final IOException e) {
                throw new IllegalStateException("Error while computing SVUID for " + this.name, e);
            }
        }
        super.visitEnd();
    }
    
    public boolean hasSVUID() {
        return this.hasSvuid;
    }
    
    protected void addSVUID(final long svuid) {
        final FieldVisitor fieldVisitor = super.visitField(24, "serialVersionUID", "J", null, svuid);
        if (fieldVisitor != null) {
            fieldVisitor.visitEnd();
        }
    }
    
    protected long computeSVUID() throws IOException {
        long svuid = 0L;
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable t = null;
        try {
            final DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            Throwable t2 = null;
            try {
                dataOutputStream.writeUTF(this.name.replace('/', '.'));
                int mods = this.access;
                if ((mods & 0x200) != 0x0) {
                    mods = (this.svuidMethods.isEmpty() ? (mods & 0xFFFFFBFF) : (mods | 0x400));
                }
                dataOutputStream.writeInt(mods & 0x611);
                Arrays.sort(this.interfaces);
                for (final String interfaceName : this.interfaces) {
                    dataOutputStream.writeUTF(interfaceName.replace('/', '.'));
                }
                writeItems(this.svuidFields, dataOutputStream, false);
                if (this.hasStaticInitializer) {
                    dataOutputStream.writeUTF("<clinit>");
                    dataOutputStream.writeInt(8);
                    dataOutputStream.writeUTF("()V");
                }
                writeItems(this.svuidConstructors, dataOutputStream, true);
                writeItems(this.svuidMethods, dataOutputStream, true);
                dataOutputStream.flush();
                final byte[] hashBytes = this.computeSHAdigest(byteArrayOutputStream.toByteArray());
                for (int i = Math.min(hashBytes.length, 8) - 1; i >= 0; --i) {
                    svuid = (svuid << 8 | (long)(hashBytes[i] & 0xFF));
                }
            }
            catch (final Throwable t3) {
                t2 = t3;
                throw t3;
            }
            finally {
                if (dataOutputStream != null) {
                    if (t2 != null) {
                        try {
                            dataOutputStream.close();
                        }
                        catch (final Throwable t4) {}
                    }
                    else {
                        dataOutputStream.close();
                    }
                }
            }
        }
        catch (final Throwable t5) {
            t = t5;
            throw t5;
        }
        finally {
            if (byteArrayOutputStream != null) {
                if (t != null) {
                    try {
                        byteArrayOutputStream.close();
                    }
                    catch (final Throwable t6) {}
                }
                else {
                    byteArrayOutputStream.close();
                }
            }
        }
        return svuid;
    }
    
    protected byte[] computeSHAdigest(final byte[] value) {
        try {
            return MessageDigest.getInstance("SHA").digest(value);
        }
        catch (final NoSuchAlgorithmException e) {
            throw new UnsupportedOperationException(e);
        }
    }
    
    private static void writeItems(final Collection<Item> itemCollection, final DataOutput dataOutputStream, final boolean dotted) throws IOException {
        final Item[] items = itemCollection.toArray(new Item[0]);
        Arrays.sort(items);
        for (final Item item : items) {
            dataOutputStream.writeUTF(item.name);
            dataOutputStream.writeInt(item.access);
            dataOutputStream.writeUTF(dotted ? item.descriptor.replace('/', '.') : item.descriptor);
        }
    }
    
    private static final class Item implements Comparable<Item>
    {
        final String name;
        final int access;
        final String descriptor;
        
        Item(final String name, final int access, final String descriptor) {
            this.name = name;
            this.access = access;
            this.descriptor = descriptor;
        }
        
        public int compareTo(final Item item) {
            int result = this.name.compareTo(item.name);
            if (result == 0) {
                result = this.descriptor.compareTo(item.descriptor);
            }
            return result;
        }
        
        @Override
        public boolean equals(final Object other) {
            return other instanceof Item && this.compareTo((Item)other) == 0;
        }
        
        @Override
        public int hashCode() {
            return this.name.hashCode() ^ this.descriptor.hashCode();
        }
    }
}
