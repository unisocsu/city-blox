/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.nokia.mid.ui.FullCanvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import com.nokia.mid.ui.FullCanvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public final class p
extends FullCanvas
implements m {
    protected GameMIDlet a = null;
    private boolean b = false;
    private boolean c = false;
    private Command d = null;
    private Command e = null;
    private Image f = null;
    private Image g = null;
    private Font h = Font.getFont((int)32, (int)1, (int)8);

    public final void a(GameMIDlet gameMIDlet) {
        this.a = gameMIDlet;
    }

    public final void paint(Graphics graphics) {
        try {
            this.a.d(graphics);
            this.a(graphics);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    protected final void keyPressed(int n2) {
        block9: {
            try {
                if (n2 == -6) {
                    if (this.d != null) {
                        this.a.b(this.d);
                        break block9;
                    }
                } else if (n2 == -7) {
                    if (this.e != null) {
                        this.a.b(this.e);
                        break block9;
                    }
                } else if (n2 != -11 && n2 != -12) {
                    this.a.m(n2);
                }
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    protected final void keyRepeated(int n2) {
        block4: {
            try {
                if (n2 != -6) {
                    if (n2 == -7) break block4;
                    this.a.n(n2);
                }
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    protected final void keyReleased(int n2) {
        block4: {
            try {
                if (n2 != -6) {
                    if (n2 == -7) break block4;
                    this.a.f(n2);
                }
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    protected final void hideNotify() {
        try {
            if (!this.c) {
                this.a.pauseApp();
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    protected final void showNotify() {
        try {
            if (!this.b) {
                this.a.s();
                return;
            }
            this.b = false;
        }
        catch (Throwable throwable) {}
    }

    public final void a(boolean bl) {
        if (bl) {
            this.c = false;
            this.b = true;
            Display.getDisplay((MIDlet)this.a).setCurrent((Displayable)this);
            return;
        }
        this.c = true;
    }

    public final void a(Command command, Image image) {
        switch (command.getCommandType()) {
            case 2: 
            case 3: 
            case 6: 
            case 7: {
                this.e = command;
                this.g = image;
                return;
            }
            case 1: 
            case 4: 
            case 5: 
            case 8: {
                this.d = command;
                this.f = image;
            }
        }
    }

    public final void a(Command command) {
        switch (command.getCommandType()) {
            case 2: 
            case 3: 
            case 6: 
            case 7: {
                this.e = null;
                this.g = null;
                return;
            }
            case 1: 
            case 4: 
            case 5: 
            case 8: {
                this.d = null;
                this.f = null;
            }
        }
    }

    private void a(Graphics graphics) {
        int n2;
        int n3 = GameMIDlet.F - 2;
        graphics.setClip(0, GameMIDlet.F - (this.h.getHeight() + 2 + 4), GameMIDlet.E, this.h.getHeight() + 2 + 4);
        graphics.setFont(this.h);
        if (this.d != null) {
            if (this.f != null) {
                graphics.drawImage(this.f, 2, n3, 36);
            } else {
                String string = this.d.getLabel();
                n2 = (GameMIDlet.E >> 1) - (this.h.stringWidth(string) >> 1);
                int n4 = n3 - 1;
                graphics.setColor(0);
                graphics.drawString(string, n2 - 1, n4, 36);
                graphics.drawString(string, n2, n4 - 1, 36);
                graphics.drawString(string, n2 + 1, n4, 36);
                graphics.drawString(string, n2, n4 + 1, 36);
                graphics.setColor(0xFFFFFF);
                graphics.drawString(string, n2, n4, 36);
            }
        }
        if (this.e != null) {
            if (this.g != null) {
                graphics.drawImage(this.g, GameMIDlet.E - 2, n3, 40);
                return;
            }
            int n5 = GameMIDlet.E - 3;
            n2 = n3 - 1;
            graphics.setColor(0);
            graphics.drawString(this.e.getLabel(), n5 - 1, n2, 40);
            graphics.drawString(this.e.getLabel(), n5, n2 - 1, 40);
            graphics.drawString(this.e.getLabel(), n5 + 1, n2, 40);
            graphics.drawString(this.e.getLabel(), n5, n2 + 1, 40);
            graphics.setColor(0xFFFFFF);
            graphics.drawString(this.e.getLabel(), n5, n2, 40);
        }
    }
}

