// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

interface ReplaceableMergeStack extends Container
{
    AbstractConfigValue makeReplacement(final ResolveContext p0, final int p1);
}
