// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl;

interface ReplaceableMergeStack extends Container
{
    AbstractConfigValue makeReplacement(final ResolveContext p0, final int p1);
}
