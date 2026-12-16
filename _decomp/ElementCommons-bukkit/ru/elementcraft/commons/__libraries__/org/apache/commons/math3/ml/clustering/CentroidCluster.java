// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.clustering;

public class CentroidCluster<T extends Clusterable> extends Cluster<T>
{
    private static final long serialVersionUID = -3075288519071812288L;
    private final Clusterable center;
    
    public CentroidCluster(final Clusterable center) {
        this.center = center;
    }
    
    public Clusterable getCenter() {
        return this.center;
    }
}
