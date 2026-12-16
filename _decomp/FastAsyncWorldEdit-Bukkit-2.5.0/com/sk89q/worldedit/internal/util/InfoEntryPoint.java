// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.util;

import javax.swing.border.Border;
import java.net.URISyntaxException;
import java.io.IOException;
import java.awt.Desktop;
import javax.swing.event.HyperlinkEvent;
import javax.swing.UIManager;
import javax.swing.text.EditorKit;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.StyledDocument;
import javax.swing.text.html.HTMLDocument;
import javax.swing.JTextPane;
import java.awt.Component;
import javax.swing.JOptionPane;
import com.sk89q.worldedit.WorldEditManifest;

public class InfoEntryPoint
{
    private static final String INSTALL_URL = "https://intellectualsites.github.io/fastasyncworldedit-documentation/";
    private static final String SUPPORT_URL = "https://discord.gg/intellectualsites";
    
    private static String getMessage(final boolean html) {
        final WorldEditManifest manifest = WorldEditManifest.load();
        return "To install FastAsyncWorldEdit, place it in the " + manifest.getWorldEditKind().folderName + " folder.\nFor more detailed instructions, see " + formatLink("https://intellectualsites.github.io/fastasyncworldedit-documentation/", html) + "\nFor further help, check out our support Discord at " + formatLink("https://discord.gg/intellectualsites", html) + "\n\nVersion: " + manifest.getWorldEditVersion();
    }
    
    private static String formatLink(final String url, final boolean html) {
        return html ? String.format("<a href=\"%1$s\">%1$s</a>", url) : url;
    }
    
    public static void main(final String[] args) {
        if (System.console() != null) {
            System.err.println(getMessage(false));
        }
        else {
            System.setProperty("awt.useSystemAAFontSettings", "lcd");
            JOptionPane.showMessageDialog(null, new NavigableEditorPane(getMessage(true)), "FastAsyncWorldEdit", 1);
        }
        System.exit(1);
    }
    
    private static class NavigableEditorPane extends JTextPane
    {
        public NavigableEditorPane(final String htmlBody) {
            super(new HTMLDocument());
            this.setEditorKit(new HTMLEditorKit());
            this.setText(htmlBody.replace("\n", "<br>"));
            this.setBackground(UIManager.getColor("Panel.background"));
            this.addHyperlinkListener(e -> {
                if (e.getEventType().equals(HyperlinkEvent.EventType.ACTIVATED)) {
                    try {
                        Desktop.getDesktop().browse(e.getURL().toURI());
                    }
                    catch (final IOException | URISyntaxException ex) {
                        ex.printStackTrace();
                    }
                }
                return;
            });
            this.setEditable(false);
            this.setBorder(null);
        }
    }
}
