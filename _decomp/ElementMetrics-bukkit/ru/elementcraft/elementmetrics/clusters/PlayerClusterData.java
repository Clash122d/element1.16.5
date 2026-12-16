// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.clusters;

import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.clustering.Cluster;

record PlayerClusterData(Cluster<PlayerCluster> cluster, Player player) {}
