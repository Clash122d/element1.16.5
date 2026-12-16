// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.security.AccessController;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.util.zip.InflaterInputStream;
import java.io.ObjectInputStream;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;

final class AstDeserializer
{
    static FunctionNode deserialize(final byte[] serializedAst) {
        return AccessController.doPrivileged(() -> {
            try {
                new(java.io.ObjectInputStream.class)();
                new InflaterInputStream(new ByteArrayInputStream(serializedAst));
                final InflaterInputStream in;
                new ObjectInputStream(in);
                final ObjectInputStream objectInputStream;
                return (Object)objectInputStream.readObject();
            }
            catch (final ClassNotFoundException | IOException e) {
                throw new AssertionError("Unexpected exception deserializing function", e);
            }
        });
    }
}
