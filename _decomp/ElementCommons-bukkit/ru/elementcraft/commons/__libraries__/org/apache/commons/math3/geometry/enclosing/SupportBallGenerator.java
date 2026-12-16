// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.enclosing;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Space;

public interface SupportBallGenerator<S extends Space, P extends Point<S>>
{
    EnclosingBall<S, P> ballOnSupport(final List<P> p0);
}
