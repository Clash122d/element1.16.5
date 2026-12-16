// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers;

import org.w3c.dom.Node;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;

public class DefaultValidationEventHandler implements ValidationEventHandler
{
    @Override
    public boolean handleEvent(final ValidationEvent event) {
        if (event == null) {
            throw new IllegalArgumentException();
        }
        String severity = null;
        boolean retVal = false;
        switch (event.getSeverity()) {
            case 0: {
                severity = Messages.format("DefaultValidationEventHandler.Warning");
                retVal = true;
                break;
            }
            case 1: {
                severity = Messages.format("DefaultValidationEventHandler.Error");
                retVal = false;
                break;
            }
            case 2: {
                severity = Messages.format("DefaultValidationEventHandler.FatalError");
                retVal = false;
                break;
            }
            default: {
                assert false : Messages.format("DefaultValidationEventHandler.UnrecognizedSeverity", event.getSeverity());
                break;
            }
        }
        final String location = this.getLocation(event);
        System.out.println(Messages.format("DefaultValidationEventHandler.SeverityMessage", severity, event.getMessage(), location));
        return retVal;
    }
    
    private String getLocation(final ValidationEvent event) {
        final StringBuilder msg = new StringBuilder();
        final ValidationEventLocator locator = event.getLocator();
        if (locator != null) {
            final URL url = locator.getURL();
            final Object obj = locator.getObject();
            final Node node = locator.getNode();
            final int line = locator.getLineNumber();
            if (url != null || line != -1) {
                msg.append("line ").append(line);
                if (url != null) {
                    msg.append(" of ").append(url);
                }
            }
            else if (obj != null) {
                msg.append(" obj: ").append(obj.toString());
            }
            else if (node != null) {
                msg.append(" node: ").append(node.toString());
            }
        }
        else {
            msg.append(Messages.format("DefaultValidationEventHandler.LocationUnavailable"));
        }
        return msg.toString();
    }
}
