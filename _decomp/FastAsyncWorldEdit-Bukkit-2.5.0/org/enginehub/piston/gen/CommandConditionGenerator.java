// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.gen;

import org.enginehub.piston.Command;
import java.lang.reflect.Method;

public interface CommandConditionGenerator
{
    Command.Condition generateCondition(final Method p0);
}
