// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.netty.bytebuf;

import me.frep.vulcan.spigot.check.AbstractCheck;
import net.minecraft.util.io.netty.util.internal.EmptyArrays;
import net.minecraft.util.io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

public final class ByteBufUtil_7 implements ByteBufUtil
{
    @Override
    public Object Vulcan_h(final Object[] array) {
        return Unpooled.buffer();
    }
    
    @Override
    public Object Vulcan_g(final Object[] array) {
        return Unpooled.wrappedBuffer((byte[])array[0]);
    }
    
    @Override
    public void Vulcan_K(final Object[] array) {
        ((ByteBuf)array[0]).retain();
    }
    
    @Override
    public void Vulcan_w(final Object[] array) {
        ((ByteBuf)array[0]).release();
    }
    
    @Override
    public byte[] Vulcan_s(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String[] vulcan_n = ByteBufUtil_8.Vulcan_n();
        final ByteBuf byteBuf = (ByteBuf)o;
        final String[] array2 = vulcan_n;
        int n2 = 0;
        Label_0115: {
            Label_0110: {
                Label_0070: {
                    String[] array3 = null;
                    Label_0057: {
                        int n;
                        try {
                            final int hasArray;
                            n = (hasArray = (n2 = byteBuf.refCnt()));
                            array3 = array2;
                            if (longValue < 0L) {
                                break Label_0070;
                            }
                            if (array3 != null) {
                                break Label_0070;
                            }
                            final int n3 = 1;
                            if (n < n3) {
                                break Label_0057;
                            }
                            break Label_0057;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final int n3 = 1;
                            if (n < n3) {
                                return EmptyArrays.EMPTY_BYTES;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    int hasArray;
                    n2 = (hasArray = (byteBuf.hasArray() ? 1 : 0));
                    try {
                        if (array3 != null) {
                            break Label_0115;
                        }
                        if (hasArray == 0) {
                            break Label_0110;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                final byte[] array4 = byteBuf.array();
                if (array2 == null) {
                    return array4;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            n2 = byteBuf.readableBytes();
        }
        final byte[] array4 = new byte[n2];
        byteBuf.getBytes(byteBuf.readerIndex(), array4);
        return array4;
    }
    
    @Override
    public void Vulcan_B(final Object[] array) {
        final Object o = array[0];
        final byte[] array2 = (byte[])array[1];
        final long longValue = (long)array[2];
        final String[] vulcan_n = ByteBufUtil_8.Vulcan_n();
        final ByteBuf byteBuf = (ByteBuf)o;
        final String[] array3 = vulcan_n;
        int n2 = 0;
        Label_0069: {
            Label_0066: {
                int n;
                try {
                    n = (n2 = byteBuf.refCnt());
                    if (array3 != null) {
                        break Label_0069;
                    }
                    final int n3 = 1;
                    if (n < n3) {
                        return;
                    }
                    break Label_0066;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 1;
                    if (n < n3) {
                        return;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            n2 = array2.length;
        }
        final int n4 = n2;
        Label_0099: {
            ByteBuf byteBuf2;
            try {
                if (longValue < 0L) {
                    return;
                }
                byteBuf2 = byteBuf;
                if (array3 != null) {
                    return;
                }
                final int n5 = byteBuf2.capacity();
                final int n6 = n4;
                if (n5 < n6) {
                    break Label_0099;
                }
                break Label_0099;
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
            try {
                final int n5 = byteBuf2.capacity();
                final int n6 = n4;
                if (n5 < n6) {
                    byteBuf.capacity(n4);
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        byteBuf.setBytes(0, array2);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
