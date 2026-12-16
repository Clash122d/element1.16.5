// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.velocity;

import com.sekwah.advancedportals.velocity.connector.MinecraftToAnsi;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;
import com.sekwah.advancedportals.core.util.InfoLogger;

public class VelocityInfoLogger extends InfoLogger
{
    private final Logger logger;
    private final ProxyServer proxy;
    private final LegacyComponentSerializer serializer;
    
    public VelocityInfoLogger(final Logger logger, final ProxyServer proxy) {
        this.serializer = LegacyComponentSerializer.builder().character('&').hexCharacter('#').hexColors().build();
        this.logger = logger;
        this.proxy = proxy;
    }
    
    @Override
    public void warning(final String s) {
        this.logger.warn(MinecraftToAnsi.convert(s));
    }
    
    @Override
    public void info(final String s) {
        this.logger.info(MinecraftToAnsi.convert(s));
    }
    
    @Override
    public void error(final Exception e) {
        this.logger.error(MinecraftToAnsi.convert("§c" + e.getMessage()), (Throwable)e);
    }
}
