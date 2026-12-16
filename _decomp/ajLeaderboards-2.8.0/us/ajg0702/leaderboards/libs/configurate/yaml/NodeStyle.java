// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.yaml;

import us.ajg0702.leaderboards.libs.snakeyaml.DumperOptions;

public enum NodeStyle
{
    BLOCK(DumperOptions.FlowStyle.BLOCK), 
    FLOW(DumperOptions.FlowStyle.FLOW);
    
    private final DumperOptions.FlowStyle snake;
    
    private NodeStyle(final DumperOptions.FlowStyle snake) {
        this.snake = snake;
    }
    
    static DumperOptions.FlowStyle asSnakeYaml(final NodeStyle style) {
        return (style == null) ? DumperOptions.FlowStyle.AUTO : style.snake;
    }
}
