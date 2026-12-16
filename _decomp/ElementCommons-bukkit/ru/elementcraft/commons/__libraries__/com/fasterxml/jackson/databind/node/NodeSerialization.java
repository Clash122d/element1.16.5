// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.ByteArrayBuilder;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.IOException;
import java.io.Externalizable;
import java.io.Serializable;

class NodeSerialization implements Serializable, Externalizable
{
    protected static final int LONGEST_EAGER_ALLOC = 100000;
    private static final long serialVersionUID = 1L;
    public byte[] json;
    
    public NodeSerialization() {
    }
    
    public NodeSerialization(final byte[] b) {
        this.json = b;
    }
    
    protected Object readResolve() {
        try {
            return InternalNodeMapper.bytesToNode(this.json);
        }
        catch (final IOException e) {
            throw new IllegalArgumentException("Failed to JDK deserialize `JsonNode` value: " + e.getMessage(), e);
        }
    }
    
    public static NodeSerialization from(final Object o) {
        try {
            return new NodeSerialization(InternalNodeMapper.valueToBytes(o));
        }
        catch (final IOException e) {
            throw new IllegalArgumentException("Failed to JDK serialize `" + o.getClass().getSimpleName() + "` value: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void writeExternal(final ObjectOutput out) throws IOException {
        out.writeInt(this.json.length);
        out.write(this.json);
    }
    
    @Override
    public void readExternal(final ObjectInput in) throws IOException {
        final int len = in.readInt();
        this.json = this._read(in, len);
    }
    
    private byte[] _read(final ObjectInput in, int expLen) throws IOException {
        if (expLen <= 100000) {
            final byte[] result = new byte[expLen];
            in.readFully(result, 0, expLen);
            return result;
        }
        try (final ByteArrayBuilder bb = new ByteArrayBuilder(100000)) {
            byte[] buffer = bb.resetAndGetFirstSegment();
            int outOffset = 0;
            while (true) {
                final int toRead = Math.min(buffer.length - outOffset, expLen);
                in.readFully(buffer, 0, toRead);
                expLen -= toRead;
                outOffset += toRead;
                if (expLen == 0) {
                    break;
                }
                if (outOffset != buffer.length) {
                    continue;
                }
                buffer = bb.finishCurrentSegment();
                outOffset = 0;
            }
            return bb.completeAndCoalesce(outOffset);
        }
    }
}
