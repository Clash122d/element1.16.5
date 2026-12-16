// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import io.netty.util.Attribute;
import io.netty.util.concurrent.EventExecutor;
import java.util.Objects;
import java.util.ListIterator;
import java.util.List;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.AttributeKey;

public class sx<T>
{
    private static final AttributeKey<sx> Vl;
    private final ChannelHandlerContext Vm;
    private final su<T> Vn;
    private final sy Vo;
    
    public sx(final ChannelHandlerContext vm) {
        this.Vn = new su<T>();
        this.Vo = new sy();
        this.Vm = vm;
    }
    
    private void pR() {
        while (this.Vo.pS()) {
            final List<T> pq = this.Vn.pQ();
            final ListIterator<T> listIterator = pq.listIterator(pq.size());
            while (listIterator.hasPrevious()) {
                this.Vm.write((Object)listIterator.previous());
            }
        }
        this.Vm.flush();
    }
    
    public static <T> void a(final ChannelHandlerContext channelHandlerContext, final T t) {
        final sx<Object> b = b(channelHandlerContext);
        b.Vn.add(t);
        if (b.Vo.pT()) {
            final EventExecutor executor = channelHandlerContext.executor();
            final sx<Object> obj = b;
            Objects.requireNonNull(obj);
            executor.execute(obj::pR);
        }
    }
    
    public static void a(final ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext == null || channelHandlerContext.channel() == null || !channelHandlerContext.channel().hasAttr((AttributeKey)sx.Vl)) {
            return;
        }
        channelHandlerContext.channel().attr((AttributeKey)sx.Vl).set((Object)null);
    }
    
    private static <T> sx<T> b(final ChannelHandlerContext channelHandlerContext) {
        final Attribute attr = channelHandlerContext.channel().attr((AttributeKey)sx.Vl);
        final sx sx = (sx)attr.get();
        if (sx != null) {
            return sx;
        }
        final sx ifAbsent = new sx(channelHandlerContext);
        final sx sx2 = (sx)attr.setIfAbsent((Object)ifAbsent);
        if (sx2 != null) {
            return sx2;
        }
        return ifAbsent;
    }
    
    static {
        Vl = AttributeKey.valueOf(sx.class.getName());
    }
}
