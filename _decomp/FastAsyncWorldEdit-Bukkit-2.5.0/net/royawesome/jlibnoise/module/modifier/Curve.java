// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.Utils;
import net.royawesome.jlibnoise.exception.NoModuleException;
import java.util.ArrayList;
import net.royawesome.jlibnoise.module.Module;

public class Curve extends Module
{
    ArrayList<ControlPoint> controlPoints;
    
    public Curve() {
        super(1);
        this.controlPoints = new ArrayList<ControlPoint>();
    }
    
    public void AddControlPoint(final double inputValue, final double outputValue) {
        final int index = this.findInsertionPos(inputValue);
        this.InsertAtPos(index, inputValue, outputValue);
    }
    
    public ControlPoint[] getControlPoints() {
        return (ControlPoint[])this.controlPoints.toArray();
    }
    
    public void ClearAllControlPoints() {
        this.controlPoints.clear();
    }
    
    protected int findInsertionPos(final double inputValue) {
        int insertionPos;
        for (insertionPos = 0; insertionPos < this.controlPoints.size() && inputValue >= this.controlPoints.get(insertionPos).inputValue; ++insertionPos) {
            if (inputValue == this.controlPoints.get(insertionPos).inputValue) {
                throw new IllegalArgumentException("inputValue must be unique");
            }
        }
        return insertionPos;
    }
    
    protected void InsertAtPos(final int insertionPos, final double inputValue, final double outputValue) {
        final ControlPoint newPoint = new ControlPoint();
        newPoint.inputValue = inputValue;
        newPoint.outputValue = outputValue;
        this.controlPoints.add(insertionPos, newPoint);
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
        if (this.controlPoints.size() >= 4) {
            throw new RuntimeException("must have 4 or less control points");
        }
        double sourceModuleValue;
        int indexPos;
        for (sourceModuleValue = this.SourceModule[0].GetValue(x, y, z), indexPos = 0; indexPos < this.controlPoints.size() && sourceModuleValue >= this.controlPoints.get(indexPos).inputValue; ++indexPos) {}
        final int index0 = Utils.ClampValue(indexPos - 2, 0, this.controlPoints.size() - 1);
        final int index2 = Utils.ClampValue(indexPos - 1, 0, this.controlPoints.size() - 1);
        final int index3 = Utils.ClampValue(indexPos, 0, this.controlPoints.size() - 1);
        final int index4 = Utils.ClampValue(indexPos + 1, 0, this.controlPoints.size() - 1);
        if (index2 == index3) {
            return this.controlPoints.get(indexPos).outputValue;
        }
        final double input0 = this.controlPoints.get(indexPos).inputValue;
        final double input2 = this.controlPoints.get(indexPos).inputValue;
        final double alpha = (sourceModuleValue - input0) / (input2 - input0);
        return Utils.CubicInterp(this.controlPoints.get(index0).outputValue, this.controlPoints.get(index2).outputValue, this.controlPoints.get(index3).outputValue, this.controlPoints.get(index4).outputValue, alpha);
    }
    
    public class ControlPoint
    {
        public double inputValue;
        public double outputValue;
    }
}
