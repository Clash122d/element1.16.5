// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import java.util.Queue;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.HashMap;
import net.citizensnpcs.api.astar.pathfinder.Path;
import net.citizensnpcs.api.astar.Plan;
import org.bukkit.Location;
import java.util.Collection;
import com.google.common.collect.Multimap;
import java.util.Iterator;
import com.google.common.collect.HashMultimap;
import net.citizensnpcs.api.util.Messaging;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import clib.phtree.PhTreeSolid;
import java.util.List;
import net.citizensnpcs.api.astar.pathfinder.BlockSource;

public class HPAGraph
{
    private final BlockSource blockSource;
    public List<List<HPACluster>> clusters;
    private final int cx;
    private final int cy;
    private final int cz;
    private final List<PhTreeSolid<HPACluster>> phtrees;
    private static int BASE_CLUSTER_SIZE;
    private static int MAX_CLUSTER_SIZE;
    private static int MAX_DEPTH;
    
    public HPAGraph(final BlockSource blockSource, final int cx, final int cy, final int cz) {
        this.clusters = Lists.newArrayList();
        this.phtrees = Lists.newArrayList();
        this.blockSource = blockSource;
        this.cx = cx;
        this.cy = cy;
        this.cz = cz;
        while (this.clusters.size() <= HPAGraph.MAX_DEPTH) {
            this.clusters.add(new ArrayList<HPACluster>());
            if (this.clusters.size() != this.phtrees.size()) {
                this.phtrees.add((PhTreeSolid<HPACluster>)PhTreeSolid.create(3));
            }
        }
    }
    
    public void addClusters(final int x, final int z) {
        final int baseX = HPAGraph.MAX_CLUSTER_SIZE * ((x - this.cx) / HPAGraph.MAX_CLUSTER_SIZE) + this.cx;
        final int baseZ = HPAGraph.MAX_CLUSTER_SIZE * ((z - this.cz) / HPAGraph.MAX_CLUSTER_SIZE) + this.cz;
        Messaging.log(baseX, baseZ);
        List<HPACluster> newClusters = new ArrayList<HPACluster>();
        if (this.phtrees.size() == 0) {
            this.phtrees.add((PhTreeSolid<HPACluster>)PhTreeSolid.create(3));
        }
        final PhTreeSolid<HPACluster> baseLevel = this.phtrees.get(0);
        int clusterSize = HPAGraph.BASE_CLUSTER_SIZE;
        for (int y = 0; y < 128; ++y) {
            for (int ci = 0; ci < HPAGraph.MAX_CLUSTER_SIZE; ci += clusterSize) {
                for (int cj = 0; cj < HPAGraph.MAX_CLUSTER_SIZE; cj += clusterSize) {
                    final HPACluster cluster = new HPACluster(this, 0, clusterSize, baseX + ci, y, baseZ + cj);
                    if (cluster.hasWalkableNodes()) {
                        newClusters.add(cluster);
                        baseLevel.put(new long[] { cluster.clusterX, cluster.clusterY, cluster.clusterZ }, new long[] { cluster.clusterX + clusterSize, cluster.clusterY, cluster.clusterZ + clusterSize }, (Object)cluster);
                        Messaging.log(cluster);
                    }
                }
            }
        }
        final Multimap<HPACluster, HPACluster> neighbours = (Multimap<HPACluster, HPACluster>)HashMultimap.create();
        for (final HPACluster cluster2 : newClusters) {
            final PhTreeSolid.PhQueryS<HPACluster> q = (PhTreeSolid.PhQueryS<HPACluster>)baseLevel.queryIntersect(new long[] { cluster2.clusterX - clusterSize, cluster2.clusterY - 1, cluster2.clusterZ - clusterSize }, new long[] { cluster2.clusterX + clusterSize, cluster2.clusterY + 1, cluster2.clusterZ + clusterSize });
            while (q.hasNext()) {
                final HPACluster neighbour = (HPACluster)q.nextValue();
                if (neighbour != cluster2) {
                    if (neighbours.get((Object)cluster2).contains(neighbour)) {
                        continue;
                    }
                    if (neighbour.clusterX - cluster2.clusterX != 0 && neighbour.clusterZ - cluster2.clusterZ != 0) {
                        continue;
                    }
                    final int dx = neighbour.clusterX - cluster2.clusterX;
                    final int dz = neighbour.clusterZ - cluster2.clusterZ;
                    Direction direction = null;
                    if (dx > 0) {
                        direction = Direction.EAST;
                    }
                    else if (dx < 0) {
                        direction = Direction.WEST;
                    }
                    else if (dz > 0) {
                        direction = Direction.NORTH;
                    }
                    else if (dz < 0) {
                        direction = Direction.SOUTH;
                    }
                    if (direction == null) {
                        continue;
                    }
                    cluster2.connect(neighbour, direction);
                    neighbours.get((Object)cluster2).add(neighbour);
                    neighbours.get((Object)neighbour).add(cluster2);
                    Messaging.log("CONNECTED", cluster2, neighbour);
                }
            }
        }
        for (final HPACluster cluster2 : newClusters) {
            cluster2.connectIntra();
        }
        this.addClustersAtDepth(0, newClusters);
        for (int depth = 1; depth <= HPAGraph.MAX_DEPTH; ++depth) {
            newClusters = new ArrayList<HPACluster>();
            clusterSize = (int)(HPAGraph.BASE_CLUSTER_SIZE * Math.pow(2.0, depth));
            for (int y2 = 0; y2 < 128; ++y2) {
                for (int ci2 = 0; ci2 < HPAGraph.MAX_CLUSTER_SIZE; ci2 += clusterSize) {
                    for (int cj2 = 0; cj2 < HPAGraph.MAX_CLUSTER_SIZE; cj2 += clusterSize) {
                        final HPACluster cluster3 = new HPACluster(this, depth, clusterSize, baseX + ci2, y2, baseZ + cj2);
                        final List<HPACluster> parentClusters = Lists.newArrayList((Iterator)this.phtrees.get(depth - 1).queryInclude(new long[] { cluster3.clusterX, cluster3.clusterY, cluster3.clusterZ }, new long[] { cluster3.clusterX + clusterSize, cluster3.clusterY, cluster3.clusterZ + clusterSize }));
                        if (parentClusters.size() != 0) {
                            cluster3.buildFrom(parentClusters);
                            this.phtrees.get(depth).put(new long[] { cluster3.clusterX, cluster3.clusterY, cluster3.clusterZ }, new long[] { cluster3.clusterX + clusterSize, cluster3.clusterY, cluster3.clusterZ + clusterSize }, (Object)cluster3);
                            Messaging.log(cluster3);
                            newClusters.add(cluster3);
                        }
                    }
                }
            }
            this.addClustersAtDepth(depth, newClusters);
        }
    }
    
    public void addClustersAtDepth(final int depth, final List<HPACluster> other) {
        this.clusters.get(depth).addAll(other);
    }
    
    public Plan findPath(final Location start, final Location goal) {
        final List<HPACluster> clustersToClean = new ArrayList<HPACluster>();
        final HPAGraphNode startNode = new HPAGraphNode(start.getBlockX(), start.getBlockY(), start.getBlockZ());
        final HPAGraphNode goalNode = new HPAGraphNode(goal.getBlockX(), goal.getBlockY(), goal.getBlockZ());
        final int i = 0;
        for (final PhTreeSolid<HPACluster> phtree : this.phtrees) {
            PhTreeSolid.PhQueryS<HPACluster> q = (PhTreeSolid.PhQueryS<HPACluster>)phtree.queryIntersect(new long[] { start.getBlockX(), start.getBlockY(), start.getBlockZ() }, new long[] { start.getBlockX(), start.getBlockY(), start.getBlockZ() });
            final HPACluster startCluster = q.hasNext() ? ((HPACluster)q.next()) : null;
            q = (PhTreeSolid.PhQueryS<HPACluster>)phtree.queryIntersect(new long[] { goal.getBlockX(), goal.getBlockY(), goal.getBlockZ() }, new long[] { goal.getBlockX(), goal.getBlockY(), goal.getBlockZ() });
            final HPACluster goalCluster = q.hasNext() ? ((HPACluster)q.next()) : null;
            Messaging.log(i, startCluster, goalCluster);
            startCluster.insert(startNode);
            goalCluster.insert(goalNode);
            clustersToClean.add(startCluster);
            clustersToClean.add(goalCluster);
        }
        final AStarSolution sln = this.pathfind(startNode, goalNode, 0);
        System.out.println(":" + start + "->" + goal + "@" + sln.cost);
        for (final HPACluster cluster : clustersToClean) {
            cluster.remove(startNode, goalNode);
        }
        return new Path(sln.convertToVectors());
    }
    
    AStarSolution pathfind(final HPAGraphNode start, final HPAGraphNode dest, final int level) {
        final Map<ReversableAStarNode, Float> open = new HashMap<ReversableAStarNode, Float>();
        final Map<ReversableAStarNode, Float> closed = new HashMap<ReversableAStarNode, Float>();
        final Queue<ReversableAStarNode> frontier = new PriorityQueue<ReversableAStarNode>();
        final ReversableAStarNode startNode = new HPAGraphAStarNode(start, null);
        frontier.add(startNode);
        open.put(startNode, startNode.g);
        while (!frontier.isEmpty()) {
            final HPAGraphAStarNode node = frontier.poll();
            final List<HPAGraphEdge> edges = node.node.getEdges(level);
            for (final HPAGraphEdge edge : edges) {
                if (edge.to.equals(dest)) {
                    return new AStarSolution(node.reconstructSolution(), node.g);
                }
            }
            if (start != node.node) {
                closed.put(node, node.g);
            }
            open.remove(node);
            for (final HPAGraphEdge edge : edges) {
                final HPAGraphAStarNode neighbour = new HPAGraphAStarNode(edge.to, edge);
                if (closed.containsKey(neighbour)) {
                    continue;
                }
                neighbour.parent = node;
                neighbour.g = node.g + edge.weight;
                neighbour.h = (float)Math.sqrt(Math.pow(edge.to.x - dest.x, 2.0) + Math.pow(edge.to.z - dest.z, 2.0));
                if (open.containsKey(neighbour)) {
                    if (neighbour.g > open.get(neighbour)) {
                        continue;
                    }
                    frontier.remove(neighbour);
                }
                open.put(neighbour, neighbour.g);
                frontier.add(neighbour);
            }
        }
        return new AStarSolution(null, Float.POSITIVE_INFINITY);
    }
    
    public boolean walkable(final int x, final int y, final int z) {
        return y != 0 && MinecraftBlockExaminer.canStandOn(this.blockSource.getWorld().getBlockAt(x, y - 1, z));
    }
    
    static {
        HPAGraph.BASE_CLUSTER_SIZE = (int)(2.0 * Math.pow(2.0, 3.0));
        HPAGraph.MAX_CLUSTER_SIZE = (int)(2.0 * Math.pow(2.0, 5.0));
        HPAGraph.MAX_DEPTH = 3;
    }
}
