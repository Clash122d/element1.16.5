// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.yaml;

import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;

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
