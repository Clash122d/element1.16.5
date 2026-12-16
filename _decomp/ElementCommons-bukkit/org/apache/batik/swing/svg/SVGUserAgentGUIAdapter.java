// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import javax.swing.Icon;
import org.apache.batik.util.gui.JErrorPane;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import java.awt.Component;

public class SVGUserAgentGUIAdapter extends SVGUserAgentAdapter
{
    public Component parentComponent;
    
    public SVGUserAgentGUIAdapter(final Component parentComponent) {
        this.parentComponent = parentComponent;
    }
    
    @Override
    public void displayError(final String message) {
        final JOptionPane pane = new JOptionPane(message, 0);
        final JDialog dialog = pane.createDialog(this.parentComponent, "ERROR");
        dialog.setModal(false);
        dialog.setVisible(true);
    }
    
    @Override
    public void displayError(final Exception ex) {
        final JErrorPane pane = new JErrorPane(ex, 0);
        final JDialog dialog = pane.createDialog(this.parentComponent, "ERROR");
        dialog.setModal(false);
        dialog.setVisible(true);
    }
    
    @Override
    public void displayMessage(final String message) {
    }
    
    @Override
    public void showAlert(final String message) {
        final String str = "Script alert:\n" + message;
        JOptionPane.showMessageDialog(this.parentComponent, str);
    }
    
    @Override
    public String showPrompt(final String message) {
        final String str = "Script prompt:\n" + message;
        return JOptionPane.showInputDialog(this.parentComponent, str);
    }
    
    @Override
    public String showPrompt(final String message, final String defaultValue) {
        final String str = "Script prompt:\n" + message;
        return (String)JOptionPane.showInputDialog(this.parentComponent, str, null, -1, null, null, defaultValue);
    }
    
    @Override
    public boolean showConfirm(final String message) {
        final String str = "Script confirm:\n" + message;
        return JOptionPane.showConfirmDialog(this.parentComponent, str, "Confirm", 0) == 0;
    }
}
