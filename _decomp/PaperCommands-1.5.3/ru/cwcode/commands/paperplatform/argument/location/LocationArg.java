// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument.location;

import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ComplexArg;

public class LocationArg
{
    public static ComplexArg xyz;
    public static ComplexArg xyzw;
    
    static {
        LocationArg.xyz = new ComplexArg(new Argument[] { new TargetXArg(LocationPart.X), new TargetXArg(LocationPart.Y), new TargetXArg(LocationPart.Z) });
        LocationArg.xyzw = new ComplexArg(new Argument[] { new TargetXArg(LocationPart.X), new TargetXArg(LocationPart.Y), new TargetXArg(LocationPart.Z), new TargetXArg(LocationPart.WORLD) });
    }
}
