// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

import java.util.Queue;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class HPACluster
{
    private final int clusterSize;
    final int clusterX;
    final int clusterY;
    final int clusterZ;
    private final HPAGraph graph;
    private final int level;
    private final List<HPAGraphNode> nodes;
    
    public HPACluster(final HPAGraph graph, final int level, final int clusterSize, final int clusterX, final int clusterY, final int clusterZ) {
        this.nodes = new ArrayList<HPAGraphNode>();
        this.graph = graph;
        this.level = level;
        this.clusterSize = clusterSize;
        this.clusterX = clusterX;
        this.clusterY = clusterY;
        this.clusterZ = clusterZ;
    }
    
    private HPAGraphNode[] addEntranceNode(final HPAEntrance entrance) {
        assert entrance.minZ == entrance.maxZ;
        if (entrance.maxX - entrance.minX > 6) {
            return new HPAGraphNode[] { this.getOrAddNode(entrance.minX, entrance.minZ), this.getOrAddNode(entrance.maxX, entrance.minZ) };
        }
        if (entrance.maxZ - entrance.minZ > 6) {
            return new HPAGraphNode[] { this.getOrAddNode(entrance.minX, entrance.minZ), this.getOrAddNode(entrance.minX, entrance.maxZ) };
        }
        final int x = (int)((entrance.minX == entrance.maxX) ? entrance.minX : Math.floor((entrance.minX + entrance.maxX) / 2.0));
        final int z = (int)((entrance.minZ == entrance.maxZ) ? entrance.minZ : Math.floor((entrance.minZ + entrance.maxZ) / 2.0));
        return new HPAGraphNode[] { this.getOrAddNode(x, z) };
    }
    
    public void buildFrom(final List<HPACluster> clusters) {
        for (final HPACluster other : clusters) {
            for (final HPAGraphNode node : other.nodes) {
                if (node.x == this.clusterX || node.z == this.clusterZ || node.x == this.clusterX + this.clusterSize - 1 || node.z == this.clusterZ + this.clusterSize - 1) {
                    this.nodes.add(node);
                    for (final HPAGraphEdge edge : node.getEdges(this.level - 1)) {
                        if (edge.type == HPAGraphEdge.EdgeType.INTER) {
                            edge.from.connect(this.level, edge.to, edge.type, edge.weight);
                        }
                    }
                }
            }
        }
        for (int i = 0; i < this.nodes.size(); ++i) {
            final HPAGraphNode node2 = this.nodes.get(i);
            for (int j = i + 1; j < this.nodes.size(); ++j) {
                final HPAGraphNode n2 = this.nodes.get(j);
                final float weight = this.graph.pathfind(node2, n2, this.level - 1).cost;
                if (Float.isFinite(weight)) {
                    node2.connect(this.level, n2, HPAGraphEdge.EdgeType.INTRA, weight);
                }
            }
        }
    }
    
    public void connect(final HPACluster other, final Direction direction) {
        HPAEntrance entrance = null;
        switch (direction) {
            case EAST: {
                for (int z = 0; z < this.clusterSize; ++z) {
                    if (this.offsetWalkable(this.clusterSize - 1, z) && other.offsetWalkable(0, z)) {
                        if (entrance == null) {
                            final HPAEntrance hpaEntrance2;
                            final HPAEntrance hpaEntrance;
                            entrance = (hpaEntrance = (hpaEntrance2 = new HPAEntrance()));
                            final int n = this.clusterSize - 1;
                            hpaEntrance.maxX = n;
                            hpaEntrance2.minX = n;
                            entrance.minZ = z;
                        }
                        entrance.maxZ = z;
                    }
                    else if (entrance != null) {
                        this.connectEntrance(other, entrance, e -> {
                            final int n5;
                            e.maxX = n5;
                            e.minX = n5;
                            return;
                        });
                        entrance = null;
                    }
                }
                if (entrance != null) {
                    this.connectEntrance(other, entrance, e -> {
                        final int n6;
                        e.maxX = n6;
                        e.minX = n6;
                        return;
                    });
                    break;
                }
                break;
            }
            case WEST: {
                for (int z = 0; z < this.clusterSize; ++z) {
                    if (this.offsetWalkable(0, z) && other.offsetWalkable(this.clusterSize - 1, z)) {
                        if (entrance == null) {
                            final HPAEntrance hpaEntrance4;
                            final HPAEntrance hpaEntrance3;
                            entrance = (hpaEntrance3 = (hpaEntrance4 = new HPAEntrance()));
                            final int n2 = 0;
                            hpaEntrance3.maxX = n2;
                            hpaEntrance4.minX = n2;
                            entrance.minZ = z;
                        }
                        entrance.maxZ = z;
                    }
                    else if (entrance != null) {
                        this.connectEntrance(other, entrance, e -> {
                            final int n7 = this.clusterSize - 1;
                            e.maxX = n7;
                            e.minX = n7;
                            return;
                        });
                        entrance = null;
                    }
                }
                if (entrance != null) {
                    this.connectEntrance(other, entrance, e -> {
                        final int n8 = this.clusterSize - 1;
                        e.maxX = n8;
                        e.minX = n8;
                        return;
                    });
                    break;
                }
                break;
            }
            case NORTH: {
                for (int x = 0; x < this.clusterSize; ++x) {
                    if (this.offsetWalkable(x, this.clusterSize - 1) && other.offsetWalkable(x, 0)) {
                        if (entrance == null) {
                            final HPAEntrance hpaEntrance6;
                            final HPAEntrance hpaEntrance5;
                            entrance = (hpaEntrance5 = (hpaEntrance6 = new HPAEntrance()));
                            final int n3 = this.clusterSize - 1;
                            hpaEntrance5.maxZ = n3;
                            hpaEntrance6.minZ = n3;
                            entrance.minX = x;
                        }
                        entrance.maxX = x;
                    }
                    else if (entrance != null) {
                        this.connectEntrance(other, entrance, e -> {
                            final int n9;
                            e.maxZ = n9;
                            e.minZ = n9;
                            return;
                        });
                        entrance = null;
                    }
                }
                if (entrance != null) {
                    this.connectEntrance(other, entrance, e -> {
                        final int n10;
                        e.maxZ = n10;
                        e.minZ = n10;
                        return;
                    });
                    break;
                }
                break;
            }
            case SOUTH: {
                for (int x = 0; x < this.clusterSize; ++x) {
                    if (this.offsetWalkable(x, 0) && other.offsetWalkable(x, this.clusterSize - 1)) {
                        if (entrance == null) {
                            final HPAEntrance hpaEntrance8;
                            final HPAEntrance hpaEntrance7;
                            entrance = (hpaEntrance7 = (hpaEntrance8 = new HPAEntrance()));
                            final int n4 = 0;
                            hpaEntrance7.maxZ = n4;
                            hpaEntrance8.minZ = n4;
                            entrance.minX = x;
                        }
                        entrance.maxX = x;
                    }
                    else if (entrance != null) {
                        this.connectEntrance(other, entrance, e -> {
                            final int n11 = this.clusterSize - 1;
                            e.maxZ = n11;
                            e.minZ = n11;
                            return;
                        });
                        entrance = null;
                    }
                }
                if (entrance != null) {
                    this.connectEntrance(other, entrance, e -> {
                        final int n12 = this.clusterSize - 1;
                        e.maxZ = n12;
                        e.minZ = n12;
                        return;
                    });
                    break;
                }
                break;
            }
        }
    }
    
    private void connectEntrance(final HPACluster other, final HPAEntrance entrance, final Consumer<HPAEntrance> consumer) {
        final HPAGraphNode[] from = this.addEntranceNode(entrance);
        consumer.accept(entrance);
        final HPAGraphNode[] to = other.addEntranceNode(entrance);
        for (int i = 0; i < from.length; ++i) {
            from[i].connect(this.level, to[i], HPAGraphEdge.EdgeType.INTER, 1.0f);
        }
    }
    
    public void connectIntra() {
        for (int i = 0; i < this.nodes.size(); ++i) {
            final HPAGraphNode n = this.nodes.get(i);
            for (int j = i + 1; j < this.nodes.size(); ++j) {
                final HPAGraphNode n2 = this.nodes.get(j);
                final float cost = this.pathfind(n, n2, false).cost;
                n.connect(this.level, n2, HPAGraphEdge.EdgeType.INTRA, cost);
            }
        }
    }
    
    public boolean contains(final HPACluster other) {
        return this.clusterY == other.clusterY && this.clusterX + this.clusterSize > other.clusterX && this.clusterZ + this.clusterSize > other.clusterZ && other.clusterZ >= this.clusterZ && other.clusterX >= this.clusterX;
    }
    
    private HPAGraphNode getOrAddNode(final int x, final int z) {
        for (final HPAGraphNode node : this.nodes) {
            if (node.x == this.clusterX + x && node.z == this.clusterZ + z) {
                return node;
            }
        }
        final HPAGraphNode node2 = new HPAGraphNode(this.clusterX + x, this.clusterY, this.clusterZ + z);
        this.nodes.add(node2);
        return node2;
    }
    
    public boolean hasWalkableNodes() {
        for (int i = 0; i < this.clusterSize; ++i) {
            for (int j = 0; j < this.clusterSize; ++j) {
                if (this.offsetWalkable(i, j)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public void insert(final HPAGraphNode node) {
        this.nodes.add(node);
        for (final HPAGraphNode other : this.nodes) {
            if (other == node) {
                continue;
            }
            final float cost = this.pathfind(node, other, false).cost;
            if (!Float.isFinite(cost)) {
                continue;
            }
            node.connect(this.level, other, HPAGraphEdge.EdgeType.INTRA, cost);
        }
    }
    
    private boolean offsetWalkable(final int x, final int z) {
        return this.graph.walkable(this.clusterX + x, this.clusterY, this.clusterZ + z);
    }
    
    private AStarSolution pathfind(final HPAGraphNode start, final HPAGraphNode dest, final boolean getPath) {
        final ReversableAStarNode startNode = new ClusterNode(start.x, start.z);
        if (start.x == dest.x && start.y == dest.y && start.z == dest.y) {
            return new AStarSolution(getPath ? null : startNode.reconstructSolution(), 0.0f);
        }
        final Map<ReversableAStarNode, Float> open = new HashMap<ReversableAStarNode, Float>();
        final Map<ReversableAStarNode, Float> closed = new HashMap<ReversableAStarNode, Float>();
        final Queue<ReversableAStarNode> frontier = new PriorityQueue<ReversableAStarNode>();
        frontier.add(startNode);
        open.put(startNode, startNode.g);
        while (!frontier.isEmpty()) {
            final ClusterNode node = frontier.poll();
            if (node.x == dest.x && node.z == dest.z) {
                return new AStarSolution(getPath ? null : node.reconstructSolution(), node.g);
            }
            closed.put(node, node.g);
            open.remove(node);
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dz = -1; dz <= 1; ++dz) {
                    if (dx != 0 || dz != 0) {
                        if (node.x + dx >= 0 && node.z + dz >= 0 && node.x + dx < 16) {
                            if (node.z + dz < 16) {
                                if (this.offsetWalkable(dx, dz)) {
                                    final ClusterNode neighbour = new ClusterNode(node.x + dx, node.z + dz);
                                    if (!closed.containsKey(neighbour)) {
                                        neighbour.parent = node;
                                        neighbour.g = (float)(node.g + Math.sqrt(Math.pow(node.x - neighbour.x, 2.0) + Math.pow(node.z - neighbour.z, 2.0)));
                                        neighbour.h = (float)Math.sqrt(Math.pow(neighbour.x - dest.x, 2.0) + Math.pow(neighbour.z - dest.z, 2.0));
                                        if (!open.containsKey(neighbour) || neighbour.g <= open.get(neighbour)) {
                                            open.put(neighbour, neighbour.g);
                                            frontier.add(neighbour);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new AStarSolution(null, Float.POSITIVE_INFINITY);
    }
    
    public void remove(final HPAGraphNode... nodes) {
        for (final HPAGraphNode node : nodes) {
            final List<List<HPAGraphEdge>> edges2 = node.edges;
            for (int i = 0; i < edges2.size(); ++i) {
                final List<HPAGraphEdge> edges3 = edges2.get(i);
                for (final HPAGraphEdge edge : edges3) {
                    edge.to.edges.get(i).remove(edge);
                }
            }
            this.nodes.remove(node);
        }
    }
    
    @Override
    public String toString() {
        return "C[" + this.level + "] (" + this.clusterX + "," + this.clusterY + "," + this.clusterZ + ")->(" + (this.clusterX + this.clusterSize - 1) + "," + this.clusterY + "," + (this.clusterZ + this.clusterSize - 1) + ")";
    }
}
