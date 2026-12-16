// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.modern.early;

import io.netty.channel.ChannelFuture;
import java.util.List;
import io.github.repooper.packetevents.utils.list.ListWrapper;

class EarlyChannelInjectorModern$1 extends ListWrapper
{
    final EarlyChannelInjectorModern this$0;
    
    EarlyChannelInjectorModern$1(final EarlyChannelInjectorModern this$0, final List list) {
        this.this$0 = this$0;
        super(list);
    }
    
    @Override
    public void Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long l = longValue ^ 0x31BC50C3D3EAL;
        final String[] vulcan_Z = EarlyChannelInjectorModern.Vulcan_Z();
        Label_0088: {
            try {
                if (vulcan_Z == null) {
                    break Label_0088;
                }
                if (!(o instanceof ChannelFuture)) {
                    return;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                EarlyChannelInjectorModern.Vulcan_B(new Object[] { this.this$0, (ChannelFuture)o, l });
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
