// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NoDataException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NullArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.Array2DRowRealMatrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealMatrix;

public class DefaultMeasurementModel implements MeasurementModel
{
    private RealMatrix measurementMatrix;
    private RealMatrix measurementNoise;
    
    public DefaultMeasurementModel(final double[][] measMatrix, final double[][] measNoise) throws NullArgumentException, NoDataException, DimensionMismatchException {
        this(new Array2DRowRealMatrix(measMatrix), new Array2DRowRealMatrix(measNoise));
    }
    
    public DefaultMeasurementModel(final RealMatrix measMatrix, final RealMatrix measNoise) {
        this.measurementMatrix = measMatrix;
        this.measurementNoise = measNoise;
    }
    
    public RealMatrix getMeasurementMatrix() {
        return this.measurementMatrix;
    }
    
    public RealMatrix getMeasurementNoise() {
        return this.measurementNoise;
    }
}
