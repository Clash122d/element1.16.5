// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.processor;

import ru.cwcode.tkach.minedi.processing.event.Event;
import revxrsal.asm.BoundMethodCaller;
import java.lang.reflect.Method;
import ru.cwcode.tkach.ipmc.paper.IPMC;
import revxrsal.asm.MethodCaller;
import ru.cwcode.tkach.ipmc.Packet;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.minedi.common.cwcode.ipmc.PacketListener;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.extension.paper.PaperExtension;
import ru.cwcode.tkach.minedi.processing.event.CustomMethodAnnotationEvent;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;

public class PacketListenerAnnotationProcessor extends EventProcessor<CustomMethodAnnotationEvent>
{
    private final PaperExtension extension;
    
    public PacketListenerAnnotationProcessor(final PaperExtension extension) {
        super(CustomMethodAnnotationEvent.class);
        this.extension = extension;
    }
    
    @Override
    public void process(final CustomMethodAnnotationEvent event, final DiApplication application) {
        if (!event.getAnnotation().annotationType().equals(PacketListener.class)) {
            return;
        }
        final Method method = event.getMethod();
        method.setAccessible(true);
        final Class<?> first = method.getParameterTypes()[0];
        final Class<?> second = (method.getParameterTypes().length == 2) ? method.getParameterTypes()[1] : null;
        final int playerIndex = Player.class.isAssignableFrom(first) ? 0 : (Player.class.isAssignableFrom(second) ? 1 : -1);
        final int packetIndex = Packet.class.isAssignableFrom(first) ? 0 : (Packet.class.isAssignableFrom(second) ? 1 : -1);
        if (packetIndex == -1) {
            this.extension.getPlugin().getLogger().warning("Cannot register packet listener due to no packet class parameter");
            return;
        }
        final BoundMethodCaller boundMethodCaller = MethodCaller.wrap(method).bindTo(event.getBean());
        IPMC.packetManager().registerIncomingPacket((Class)((packetIndex == 0) ? first : second), (pl, packet) -> {
            Object response;
            if (playerIndex == -1) {
                response = boundMethodCaller.call(new Object[] { packet });
            }
            else {
                response = boundMethodCaller.call(new Object[] { (packetIndex == 0) ? packet : pl, (packetIndex == 1) ? packet : pl });
            }
            if (response instanceof final Packet responsePacket) {
                if (IPMC.packetManager().isAwaitingResponse(packet)) {
                    IPMC.packetManager().sendResponse(packet, responsePacket);
                }
                else {
                    IPMC.packetManager().send(responsePacket, (Object)pl);
                }
            }
        });
    }
}
