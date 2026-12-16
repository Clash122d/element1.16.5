// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;
import java.util.ArrayList;
import io.netty.util.CharsetUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterNodeInfo;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class ClusterNodesDecoder implements Decoder<List<ClusterNodeInfo>>
{
    private final String scheme;
    
    public ClusterNodesDecoder(final String scheme) {
        this.scheme = scheme;
    }
    
    @Override
    public List<ClusterNodeInfo> decode(final ByteBuf buf, final State state) throws IOException {
        final String response = buf.toString(CharsetUtil.UTF_8);
        final List<ClusterNodeInfo> nodes = new ArrayList<ClusterNodeInfo>();
        for (final String nodeInfo : response.split("\n")) {
            final ClusterNodeInfo node = new ClusterNodeInfo(nodeInfo);
            final String[] params = nodeInfo.split(" ");
            final String nodeId = params[0];
            node.setNodeId(nodeId);
            final String flags = params[2];
            for (final String flag : flags.split(",")) {
                for (final ClusterNodeInfo.Flag nodeInfoFlag : ClusterNodeInfo.Flag.values()) {
                    if (nodeInfoFlag.getValue().equalsIgnoreCase(flag)) {
                        node.addFlag(nodeInfoFlag);
                        break;
                    }
                }
            }
            Label_0397: {
                if (!node.containsFlag(ClusterNodeInfo.Flag.NOADDR)) {
                    final String uri = this.createUri(params);
                    if (uri == null) {
                        break Label_0397;
                    }
                    node.setAddress(uri);
                }
                final String slaveOf = params[3];
                if (!"-".equals(slaveOf)) {
                    node.setSlaveOf(slaveOf);
                }
                if (params.length > 8) {
                    for (int i = 0; i < params.length - 8; ++i) {
                        final String slots = params[i + 8];
                        if (!slots.contains("-<-")) {
                            if (!slots.contains("->-")) {
                                final String[] parts = slots.split("-");
                                if (parts.length == 1) {
                                    node.addSlotRange(new ClusterSlotRange(Integer.valueOf(parts[0]), Integer.valueOf(parts[0])));
                                }
                                else if (parts.length == 2) {
                                    node.addSlotRange(new ClusterSlotRange(Integer.valueOf(parts[0]), Integer.valueOf(parts[1])));
                                }
                            }
                        }
                    }
                }
                nodes.add(node);
            }
        }
        return nodes;
    }
    
    private String createUri(final String[] params) {
        final String[] parts = params[1].split(",");
        String addr = parts[0].split("@")[0];
        final String name = addr.substring(0, addr.lastIndexOf(":"));
        if (name.isEmpty()) {
            return null;
        }
        if (parts.length == 2) {
            final String port = addr.substring(name.length() + 1);
            addr = parts[1] + ":" + port;
        }
        return this.scheme + "://" + addr;
    }
}
