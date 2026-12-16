// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.internal.asm;

final class Edge
{
    final Label successor;
    final Edge nextEdge;
    
    Edge(final Label successor, final Edge nextEdge) {
        this.successor = successor;
        this.nextEdge = nextEdge;
    }
}
