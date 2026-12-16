// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise.module.modifier;

import net.royawesome.jlibnoise.exception.NoModuleException;
import net.royawesome.jlibnoise.module.Module;

public class TranslatePoint extends Module
{
    public static final double DEFAULT_TRANSLATE_POINT_X = 0.0;
    public static final double DEFAULT_TRANSLATE_POINT_Y = 0.0;
    public static final double DEFAULT_TRANSLATE_POINT_Z = 0.0;
    double xTranslation;
    double yTranslation;
    double zTranslation;
    
    public TranslatePoint() {
        super(1);
        this.xTranslation = 0.0;
        this.yTranslation = 0.0;
        this.zTranslation = 0.0;
    }
    
    public double getXTranslation() {
        return this.xTranslation;
    }
    
    public void setXTranslation(final double xTranslation) {
        this.xTranslation = xTranslation;
    }
    
    public double getYTranslation() {
        return this.yTranslation;
    }
    
    public void setYTranslation(final double yTranslation) {
        this.yTranslation = yTranslation;
    }
    
    public double getZTranslation() {
        return this.zTranslation;
    }
    
    public void setZTranslation(final double zTranslation) {
        this.zTranslation = zTranslation;
    }
    
    public void setTranslations(final double x, final double y, final double z) {
        this.setXTranslation(x);
        this.setYTranslation(y);
        this.setZTranslation(z);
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
        return this.SourceModule[0].GetValue(x + this.xTranslation, y + this.yTranslation, z + this.zTranslation);
    }
}
