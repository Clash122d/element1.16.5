// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.legacy.early;

import net.minecraft.util.io.netty.channel.ChannelFuture;
import java.util.List;
import io.github.repooper.packetevents.utils.list.ListWrapper;

class EarlyChannelInjectorLegacy$1 extends ListWrapper
{
    final EarlyChannelInjectorLegacy this$0;
    
    EarlyChannelInjectorLegacy$1(final EarlyChannelInjectorLegacy this$0, final List list) {
        this.this$0 = this$0;
        super(list);
    }
    
    @Override
    public void Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long l = longValue ^ 0x3B4B6F6B5482L;
        final int[] vulcan_Y = EarlyChannelInjectorLegacy.Vulcan_Y();
        Label_0088: {
            try {
                if (vulcan_Y == null) {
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
                EarlyChannelInjectorLegacy.Vulcan_x(new Object[] { this.this$0, (ChannelFuture)o, l });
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
