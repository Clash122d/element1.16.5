// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.neuralnet.twod.util;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.neuralnet.twod.NeuronSquareMesh2D;

public interface MapDataVisualization
{
    double[][] computeImage(final NeuronSquareMesh2D p0, final Iterable<double[]> p1);
}
