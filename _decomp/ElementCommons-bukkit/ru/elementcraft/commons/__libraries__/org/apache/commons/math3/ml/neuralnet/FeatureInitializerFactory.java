// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.neuralnet;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.distribution.RealDistribution;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.function.Constant;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.distribution.UniformRealDistribution;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.random.RandomGenerator;

public class FeatureInitializerFactory
{
    private FeatureInitializerFactory() {
    }
    
    public static FeatureInitializer uniform(final RandomGenerator rng, final double min, final double max) {
        return randomize(new UniformRealDistribution(rng, min, max), function(new Constant(0.0), 0.0, 0.0));
    }
    
    public static FeatureInitializer uniform(final double min, final double max) {
        return randomize(new UniformRealDistribution(min, max), function(new Constant(0.0), 0.0, 0.0));
    }
    
    public static FeatureInitializer function(final UnivariateFunction f, final double init, final double inc) {
        return new FeatureInitializer() {
            private double arg = init;
            
            public double value() {
                final double result = f.value(this.arg);
                this.arg += inc;
                return result;
            }
        };
    }
    
    public static FeatureInitializer randomize(final RealDistribution random, final FeatureInitializer orig) {
        return new FeatureInitializer() {
            public double value() {
                return orig.value() + random.sample();
            }
        };
    }
}
