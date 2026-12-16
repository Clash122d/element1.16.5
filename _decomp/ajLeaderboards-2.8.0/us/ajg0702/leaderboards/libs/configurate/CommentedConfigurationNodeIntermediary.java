// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate;

public interface CommentedConfigurationNodeIntermediary<N extends CommentedConfigurationNodeIntermediary<N>> extends ScopedConfigurationNode<N>
{
    String comment();
    
    N comment(final String comment);
    
    N commentIfAbsent(final String comment);
}
