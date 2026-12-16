// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.MathHelper;
import net.royawesome.jlibnoise.module.Module;

public class RotatePoint extends Module
{
    public static final double DEFAULT_ROTATE_X = 0.0;
    public static final double DEFAULT_ROTATE_Y = 0.0;
    public static final double DEFAULT_ROTATE_Z = 0.0;
    double xAngle;
    double yAngle;
    double zAngle;
    double x1Matrix;
    double x2Matrix;
    double x3Matrix;
    double y1Matrix;
    double y2Matrix;
    double y3Matrix;
    double z1Matrix;
    double z2Matrix;
    double z3Matrix;
    
    public RotatePoint() {
        super(1);
        this.xAngle = 0.0;
        this.yAngle = 0.0;
        this.setAngles(this.zAngle = 0.0, 0.0, 0.0);
    }
    
    public void setAngles(final double x, final double y, final double z) {
        final double xCos = MathHelper.cos(x * 0.017453292519943295);
        final double yCos = MathHelper.cos(y * 0.017453292519943295);
        final double zCos = MathHelper.cos(z * 0.017453292519943295);
        final double xSin = MathHelper.sin(x * 0.017453292519943295);
        final double ySin = MathHelper.sin(y * 0.017453292519943295);
        final double zSin = MathHelper.sin(z * 0.017453292519943295);
        this.x1Matrix = ySin * xSin * zSin + yCos * zCos;
        this.y1Matrix = xCos * zSin;
        this.z1Matrix = ySin * zCos - yCos * xSin * zSin;
        this.x2Matrix = ySin * xSin * zCos - yCos * zSin;
        this.y2Matrix = xCos * zCos;
        this.z2Matrix = -yCos * xSin * zCos - ySin * zSin;
        this.x3Matrix = -ySin * xCos;
        this.y3Matrix = xSin;
        this.z3Matrix = yCos * xCos;
        this.xAngle = x;
        this.yAngle = y;
        this.zAngle = z;
    }
    
    public double getxAngle() {
        return this.xAngle;
    }
    
    public void setxAngle(final double xAngle) {
        this.setAngles(xAngle, this.yAngle, this.zAngle);
    }
    
    public double getyAngle() {
        return this.yAngle;
    }
    
    public void setyAngle(final double yAngle) {
        this.setAngles(this.xAngle, yAngle, this.zAngle);
    }
    
    public double getzAngle() {
        return this.zAngle;
    }
    
    public void setzAngle(final double zAngle) {
        this.setAngles(this.xAngle, this.yAngle, zAngle);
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
        final double nx = this.x1Matrix * x + this.y1Matrix * y + this.z1Matrix * z;
        final double ny = this.x2Matrix * x + this.y2Matrix * y + this.z2Matrix * z;
        final double nz = this.x3Matrix * x + this.y3Matrix * y + this.z3Matrix * z;
        return this.SourceModule[0].GetValue(nx, ny, nz);
    }
}
