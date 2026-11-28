package gg.mxr.client.ui;

import java.util.List;
import gg.mxr.client.performance.PerformanceProfile;
import gg.mxr.client.performance.PerformanceSettings;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Rounded MXR interface. Performance presets apply real vanilla client video options. */
public final class ClickGuiScreen extends Screen {
    private static final int BACKDROP = 0xA9000000;
    private static final int PANEL = 0xFF141518;
    private static final int HEADER = 0xFF17181C;
    private static final int SURFACE = 0xFF1D1F24;
    private static final int HOVER = 0xFF292C35;
    private static final int TEXT = 0xFFE7E8EC;
    private static final int MUTED = 0xFF858891;
    private static final int ACCENT = 0xFF665BFF;
    private static final String[] TABS = {"Modules", "Config", "Friends", "HUD", "Performance"};
    private static final String[] CATEGORIES = {"Combat", "Movement", "Visuals", "Render", "Players", "Exploits"};
    private static final List<String> MODULES = List.of(
            "ElytraTarget", "AutoPotion", "AttackAura", "AutoSwap",
            "Wall Bypass", "Criticals", "AutoTotem", "FastBow Exploit",
            "Aim Assist", "Target HUD", "Combo Counter", "Reach Display"
    );
    private String tab = "Modules";
    private String category = "Combat";
    private int scroll;

    public ClickGuiScreen() { super(Component.translatable("screen.mxrclient.click_gui")); }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, width, height, BACKDROP);
        int pw = Math.min(1160, width - 36);
        int ph = Math.min(680, height - 36);
        int x = (width - pw) / 2;
        int y = (height - ph) / 2;

        RoundedDrawing.fill(g, x, y, pw, ph, 20, PANEL);
        RoundedDrawing.fill(g, x, y, pw, 52, 20, HEADER);
        g.fill(x, y + 35, x + pw, y + 52, HEADER);
        g.text(font, "MXR", x + 22, y + 18, TEXT, false);
        g.text(font, "◆", x + 64, y + 18, ACCENT, false);
        g.text(font, "♧", x + pw - 88, y + 18, MUTED, false);
        g.text(font, "⟳", x + pw - 61, y + 18, MUTED, false);
        g.text(font, "⚙", x + pw - 34, y + 18, MUTED, false);

        int navX = x + 22;
        int navY = y + 62;
        for (String item : TABS) {
            int tw = font.width(item);
            if (tab.equals(item)) RoundedDrawing.fill(g, navX - 8, navY - 7, tw + 20, 28, 8, SURFACE);
            g.text(font, item, navX, navY + 2, tab.equals(item) ? TEXT : MUTED, false);
            navX += tw + 34;
        }
        g.fill(x + 16, y + 99, x + pw - 16, y + 100, 0xFF24262B);

        int bodyTop = y + 116;
        if (tab.equals("Modules")) {
            int catX = x + 24;
            for (String item : CATEGORIES) {
                int cw = font.width(item) + 22;
                if (category.equals(item)) RoundedDrawing.fill(g, catX - 8, bodyTop - 5, cw, 27, 8, SURFACE);
                g.text(font, item, catX, bodyTop + 3, category.equals(item) ? TEXT : MUTED, false);
                catX += cw + 8;
            }
            g.text(font, "☆", x + pw - 34, bodyTop + 2, MUTED, false);
            if (category.equals("Render")) renderRows(g, x + 12, bodyTop + 40, pw - 24, mouseX, mouseY);
            else renderCards(g, x + 12, bodyTop + 40, pw - 24, mouseX, mouseY);
        } else if (tab.equals("Performance")) {
            renderPerformance(g, x + 22, bodyTop + 18, pw - 44, mouseX, mouseY);
        } else {
            RoundedDrawing.fill(g, x + 22, bodyTop + 18, pw - 44, 88, 13, SURFACE);
            g.text(font, tab + " workspace", x + 42, bodyTop + 40, TEXT, false);
            g.text(font, "This section is being added.", x + 42, bodyTop + 60, MUTED, false);
        }
        super.extractRenderState(g, mouseX, mouseY, partialTick);
    }

    private void renderCards(GuiGraphicsExtractor g, int x, int top, int availableWidth, int mx, int my) {
        int gap = 12;
        int columns = availableWidth >= 850 ? 4 : availableWidth >= 560 ? 3 : 2;
        int cardW = (availableWidth - gap * (columns - 1)) / columns;
        int cardH = 150;
        int index = 0;
        for (String name : MODULES) {
            int col = index % columns;
            int row = index / columns;
            int cx = x + col * (cardW + gap);
            int cy = top + row * (cardH + gap);
            RoundedDrawing.fill(g, cx, cy, cardW, cardH, 13,
                    inside(mx, my, cx, cy, cardW, cardH) ? HOVER : SURFACE);
            g.text(font, "ⓘ", cx + 15, cy + 17, MUTED, false);
            drawSwitch(g, cx + cardW - 62, cy + 15, false);
            g.text(font, "⋮", cx + cardW - 24, cy + 17, MUTED, false);
            g.text(font, name, cx + 16, cy + cardH - 30, TEXT, false);
            g.text(font, "☆", cx + cardW - 30, cy + cardH - 30, MUTED, false);
            index++;
        }
    }

    private void renderRows(GuiGraphicsExtractor g, int x, int top, int availableWidth, int mx, int my) {
        String[] rows = {"Animations", "Arrows", "Aspect Ratio", "BlockESP", "Chunk animator"};
        String[] details = {"Translucency: 85%, Glint: OFF, Bobbing: 0.3x",
                "Trajectory: ON, Color: #FF4444, Width: 1.2px",
                "Stretch: 1.35, FOV: 87°, Zoom: 1.1x",
                "Outline: #00FFAA, Fill: 30%, Depth: ON",
                "Easing: Cubic, Duration: 400ms, Opacity: 0.7"};
        for (int i = 0; i < rows.length; i++) {
            int yy = top + i * 82;
            RoundedDrawing.fill(g, x, yy, availableWidth, 74, 12,
                    inside(mx, my, x, yy, availableWidth, 74) ? HOVER : SURFACE);
            g.text(font, "ⓘ", x + 16, yy + 29, MUTED, false);
            g.text(font, rows[i], x + 48, yy + 29, TEXT, false);
            g.text(font, details[i], x + 260, yy + 29, MUTED, false);
            drawSwitch(g, x + availableWidth - 70, yy + 24, i == 0 || i == 2 || i == 4);
        }
    }

    private void renderPerformance(GuiGraphicsExtractor g, int x, int y, int w, int mx, int my) {
        g.text(font, "PERFORMANCE PROFILES", x + 4, y, TEXT, false);
        g.text(font, "Apply a preset to reduce client rendering and simulation workload.", x + 4, y + 20, MUTED, false);
        PerformanceProfile[] profiles = PerformanceProfile.values();
        for (int i = 0; i < profiles.length; i++) {
            PerformanceProfile p = profiles[i];
            int cy = y + 54 + i * 82;
            boolean selected = PerformanceSettings.active() == p;
            RoundedDrawing.fill(g, x, cy, w, 72, 12,
                    selected ? 0xFF25243A : (inside(mx, my, x, cy, w, 72) ? HOVER : SURFACE));
            g.text(font, p.label(), x + 18, cy + 15, selected ? 0xFFB8AEFF : TEXT, false);
            g.text(font, "Render " + p.renderDistance() + " chunks  •  Simulation " + p.simulationDistance()
                    + "  •  Entity range " + Math.round(p.entityDistance() * 100) + "%", x + 18, cy + 38, MUTED, false);
            if (selected) g.text(font, "ACTIVE", x + w - 64, cy + 27, ACCENT, false);
        }
        int infoY = y + 54 + profiles.length * 82 + 12;
        RoundedDrawing.fill(g, x, infoY, w, 66, 12, SURFACE);
        g.text(font, "More FPS controls", x + 18, infoY + 12, TEXT, false);
        g.text(font, "Disables clouds, shadows, VSync and mipmaps; reduces particles and biome blending.", x + 18, infoY + 34, MUTED, false);
    }

    private void drawSwitch(GuiGraphicsExtractor g, int x, int y, boolean enabled) {
        RoundedDrawing.fill(g, x, y, 40, 22, 11, enabled ? ACCENT : 0xFF292B31);
        RoundedDrawing.fill(g, x + (enabled ? 21 : 3), y + 3, 16, 16, 8, 0xFFF5F5F7);
    }

    private static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.buttonInfo().button() != 1) return super.mouseClicked(event, doubleClick);
        double mx = event.x(), my = event.y();
        int pw = Math.min(1160, width - 36);
        int ph = Math.min(680, height - 36);
        int x = (width - pw) / 2, y = (height - ph) / 2;
        int navX = x + 22, navY = y + 62;
        for (String item : TABS) {
            int tw = font.width(item);
            if (inside(mx, my, navX - 8, navY - 7, tw + 20, 28)) {
                tab = item; scroll = 0; return true;
            }
            navX += tw + 34;
        }
        if (tab.equals("Modules")) {
            int catX = x + 16, catY = y + 111;
            for (String item : CATEGORIES) {
                int cw = font.width(item) + 38;
                if (inside(mx, my, catX, catY - 5, cw, 27)) { category = item; scroll = 0; return true; }
                catX += cw + 0;
            }
        }
        if (tab.equals("Performance")) {
            int bodyY = y + 116 + 18 + 54;
            for (PerformanceProfile p : PerformanceProfile.values()) {
                if (inside(mx, my, x + 22, bodyY, pw - 44, 72)) {
                    PerformanceSettings.select(p);
                    return true;
                }
                bodyY += 82;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scroll = Math.max(0, scroll - (int) Math.signum(scrollY) * 2);
        return true;
    }

    @Override public boolean isPauseScreen() { return false; }
}
