package gg.mxr.client.ui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Initial ClickGUI shell. Its final layout and styling will be matched to the user's
 * concept images before the design is considered complete.
 */
public final class ClickGuiScreen extends Screen {
    private static final int BACKDROP = 0xA6000000;
    private static final int PANEL = 0xFF11141D;
    private static final int HEADER = 0xFF191E2A;
    private static final int MUTED = 0xFF9AA4B5;
    private static final int ACCENT = 0xFF9B7BFF;

    public ClickGuiScreen() {
        super(Component.translatable("screen.mxrclient.click_gui"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, BACKDROP);

        int panelWidth = Math.min(620, width - 40);
        int panelHeight = Math.min(390, height - 40);
        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;

        RoundedDrawing.fill(graphics, left, top, panelWidth, panelHeight, 14, PANEL);
        RoundedDrawing.fill(graphics, left, top, panelWidth, 52, 14, HEADER);
        graphics.fill(left, top + 40, left + panelWidth, top + 52, HEADER);

        graphics.drawString(font, "MXR CLIENT", left + 20, top + 19, 0xFFFFFFFF, false);
        graphics.drawString(font, "26.3  •  EARLY ACCESS", left + panelWidth - 148, top + 20, MUTED, false);

        RoundedDrawing.fill(graphics, left + 18, top + 70, 150, 34, 9, 0xFF222838);
        RoundedDrawing.fill(graphics, left + 176, top + 70, panelWidth - 194, 34, 9, 0xFF1B202C);
        graphics.drawString(font, "Search modules...", left + 30, top + 82, MUTED, false);

        graphics.drawString(font, "Welcome to MXR", left + 22, top + 132, 0xFFFFFFFF, false);
        graphics.drawString(font, "Your client workspace is being assembled.", left + 22, top + 151, MUTED, false);
        graphics.drawString(font, "Concept-matched interface styling will be applied from your reference images.",
                left + 22, top + 170, MUTED, false);

        RoundedDrawing.fill(graphics, left + 22, top + panelHeight - 48, 92, 28, 8, ACCENT);
        graphics.drawString(font, "SETTINGS", left + 38, top + panelHeight - 38, 0xFFFFFFFF, false);

        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
