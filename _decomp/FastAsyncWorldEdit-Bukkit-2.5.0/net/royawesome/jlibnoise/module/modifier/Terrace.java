// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class Terrace extends Module
{
    int controlPointCount;
    boolean invertTerraces;
    double[] ControlPoints;
    
    public Terrace() {
        super(1);
        this.controlPointCount = 0;
        this.invertTerraces = false;
        this.ControlPoints = new double[0];
    }
    
    public boolean isInvertTerraces() {
        return this.invertTerraces;
    }
    
    public void setInvertTerraces(final boolean invertTerraces) {
        this.invertTerraces = invertTerraces;
    }
    
    public int getControlPointCount() {
        return this.controlPointCount;
    }
    
    public double[] getControlPoints() {
        return this.ControlPoints;
    }
    
    public void AddControlPoint(final double value) {
        final int insertionPos = this.FindInsertionPos(value);
        this.InsertAtPos(insertionPos, value);
    }
    
    public void ClearAllControlPoints() {
        this.ControlPoints = null;
        this.controlPointCount = 0;
    }
    
    public void MakeControlPoints(final int controlPointCount) {
        if (controlPointCount < 2) {
            throw new IllegalArgumentException("Must have more than 2 control points");
        }
        this.ClearAllControlPoints();
        final double terraceStep = 2.0 / (controlPointCount - 1.0);
        double curValue = -1.0;
        for (int i = 0; i < controlPointCount; ++i) {
            this.AddControlPoint(curValue);
            curValue += terraceStep;
        }
    }
    
    protected int FindInsertionPos(final double value) {
        int insertionPos;
        for (insertionPos = 0; insertionPos < this.controlPointCount && value >= this.ControlPoints[insertionPos]; ++insertionPos) {
            if (value == this.ControlPoints[insertionPos]) {
                throw new IllegalArgumentException("Value must be unique");
            }
        }
        return insertionPos;
    }
    
    protected void InsertAtPos(final int insertionPos, final double value) {
        final double[] newControlPoints = new double[this.controlPointCount + 1];
        for (int i = 0; i < this.controlPointCount; ++i) {
            if (i < insertionPos) {
                newControlPoints[i] = this.ControlPoints[i];
            }
            else {
                newControlPoints[i + 1] = this.ControlPoints[i];
            }
        }
        this.ControlPoints = newControlPoints;
        ++this.controlPointCount;
        this.ControlPoints[insertionPos] = value;
    }
    
    @Override
    public int GetSourceModuleCount() {
        return 1;
    }
    
    @Override
    public double GetValue(final double x, final double y, final double z) {
        if (this.SourceModule[0] == null) {
            throw new NoModuleException();
        }
        double sourceModuleValue;
        int indexPos;
        for (sourceModuleValue = this.SourceModule[0].GetValue(x, y, z), indexPos = 0; indexPos < this.controlPointCount && sourceModuleValue >= this.ControlPoints[indexPos]; ++indexPos) {}
        final int index0 = Utils.ClampValue(indexPos - 1, 0, this.controlPointCount - 1);
        final int index2 = Utils.ClampValue(indexPos, 0, this.controlPointCount - 1);
        if (index0 == index2) {
            return this.ControlPoints[index2];
        }
        double value0 = this.ControlPoints[index0];
        double value2 = this.ControlPoints[index2];
        double alpha = (sourceModuleValue - value0) / (value2 - value0);
        if (this.invertTerraces) {
            alpha = 1.0 - alpha;
            final double temp = value0;
            value0 = value2;
            value2 = temp;
        }
        alpha *= alpha;
        return Utils.LinearInterp(value0, value2, alpha);
    }
}
