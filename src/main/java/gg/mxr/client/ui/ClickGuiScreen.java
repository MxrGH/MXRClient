package gg.mxr.client.ui;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * MXR ClickGUI based on the supplied dark, card-and-row interface references.
 * The UI is intentionally self-contained while module implementations are added.
 */
public final class ClickGuiScreen extends Screen {
    private static final int BACKDROP = 0xA9000000;
    private static final int PANEL = 0xFF141518;
    private static final int PANEL_TOP = 0xFF17181C;
    private static final int SURFACE = 0xFF1D1F24;
    private static final int SURFACE_HOVER = 0xFF252832;
    private static final int TEXT = 0xFFE7E8EC;
    private static final int MUTED = 0xFF858891;
    private static final int ACCENT = 0xFF665BFF;
    private static final int STAR = 0xFFE9ED63;

    private static final String[] MAIN_TABS = {"Modules", "Config", "Friends", "HUD"};
    private static final String[] CATEGORIES = {"Combat", "Movement", "Visuals", "Render", "Players", "Exploits"};
    private final List<Tile> tiles = new ArrayList<>();
    private String mainTab = "Modules";
    private String category = "Combat";
    private String search = "";
    private int scroll;
    private boolean listLayout;

    public ClickGuiScreen() {
        super(Component.translatable("screen.mxrclient.click_gui"));
        add("Combat", "ElytraTarget", "AutoPotion", "AttackAura", "AutoSwap",
                "Wall Bypass", "Criticals", "AutoTotem", "FastBow Exploit",
                "Aim Assist", "Target HUD", "Combo Counter", "Reach Display");
        add("Movement", "Toggle Sprint", "Toggle Sneak", "Freelook", "Freecam",
                "Safe Walk", "Motion HUD", "Speed Display", "Auto Jump");
        add("Visuals", "Fullbright", "Entity ESP", "Tracers", "Player ESP",
                "Mob ESP", "Chest ESP", "Nametag Customizer", "Damage Indicators");
        add("Render", "Animations", "Arrows", "Aspect Ratio", "BlockESP",
                "Chunk animator", "Camera", "No Fog", "Custom Crosshair",
                "Item Physics", "Particles", "Entity Culling");
        add("Players", "Auto Eat", "Auto Tool", "Inventory Manager", "Armor HUD",
                "Potion HUD", "Durability HUD", "Item Counter", "Inventory Preview");
        add("Exploits", "Anti-AFK", "FastBow Exploit", "Packet Diagnostics",
                "Server Permission Check", "Client Debug");
    }

    private void add(String group, String... names) {
        for (String name : names) {
            Tile tile = new Tile(group, name);
            if (name.equals("AutoPotion") || name.equals("AttackAura") ||
                    name.equals("Wall Bypass") || name.equals("AutoTotem") ||
                    name.equals("FastBow Exploit") || name.equals("Animations") ||
                    name.equals("Aspect Ratio") || name.equals("Chunk animator")) {
                tile.enabled = true;
            }
            if (name.equals("ElytraTarget") || name.equals("AutoTotem") || name.equals("Arrows")) {
                tile.favorite = name.equals("AutoTotem") || name.equals("Arrows");
                tile.pinned = name.equals("ElytraTarget");
            }
            tiles.add(tile);
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, width, height, BACKDROP);
        int pw = Math.min(1160, width - 36);
        int ph = Math.min(680, height - 36);
        int x = (width - pw) / 2;
        int y = (height - ph) / 2;

        RoundedDrawing.fill(g, x, y, pw, ph, 20, PANEL);
        RoundedDrawing.fill(g, x, y, pw, 52, 20, PANEL_TOP);
        g.fill(x, y + 34, x + pw, y + 52, PANEL_TOP);

        g.drawString(font, "MXR", x + 22, y + 17, TEXT, false);
        g.drawString(font, "◆", x + 64, y + 17, ACCENT, false);
        g.drawString(font, "♧", x + pw - 88, y + 18, MUTED, false);
        g.drawString(font, "⟳", x + pw - 61, y + 18, MUTED, false);
        g.drawString(font, "⚙", x + pw - 34, y + 18, MUTED, false);

        int navY = y + 55;
        int navX = x + 22;
        for (String tab : MAIN_TABS) {
            boolean selected = mainTab.equals(tab);
            if (selected) RoundedDrawing.fill(g, navX - 8, navY - 5, font.width(tab) + 24, 28, 8, SURFACE);
            g.drawString(font, tab, navX, navY + 4, selected ? TEXT : MUTED, false);
            navX += font.width(tab) + 34;
        }
        g.drawString(font, "⌕", x + pw - 30, navY + 3, MUTED, false);
        g.fill(x + 16, y + 91, x + pw - 16, y + 92, 0xFF24262B);

        int catY = y + 105;
        int catX = x + 24;
        for (String cat : CATEGORIES) {
            int cw = font.width(cat) + 22;
            if (category.equals(cat)) RoundedDrawing.fill(g, catX - 8, catY - 6, cw, 27, 8, SURFACE);
            g.drawString(font, cat, catX, catY + 2, category.equals(cat) ? TEXT : MUTED, false);
            catX += cw + 8;
        }
        g.drawString(font, "☆", x + pw - 34, catY + 1, MUTED, false);

        int bodyTop = y + 146;
        int bodyBottom = y + ph - 14;
        g.enableScissor(x + 10, bodyTop, x + pw - 10, bodyBottom);
        if (mainTab.equals("Modules")) {
            if (category.equals("Render") || listLayout) {
                renderRows(g, x + 12, bodyTop, pw - 24, mouseX, mouseY);
            } else {
                renderCards(g, x + 12, bodyTop, pw - 24, mouseX, mouseY);
            }
        } else {
            RoundedDrawing.fill(g, x + 24, bodyTop + 18, pw - 48, 84, 13, SURFACE);
            g.drawString(font, mainTab + " workspace", x + 44, bodyTop + 38, TEXT, false);
            g.drawString(font, "This section is being built into MXR Client.", x + 44, bodyTop + 58, MUTED, false);
        }
        g.disableScissor();
        super.render(g, mouseX, mouseY, partialTick);
    }

    private void renderCards(GuiGraphics g, int x, int top, int availableWidth, int mx, int my) {
        int gap = 12;
        int columns = availableWidth >= 850 ? 4 : availableWidth >= 560 ? 3 : 2;
        int cardW = (availableWidth - gap * (columns - 1)) / columns;
        int cardH = 164;
        List<Tile> visible = visibleTiles();
        int row = 0;
        int col = 0;
        for (int i = scroll; i < visible.size(); i++) {
            Tile tile = visible.get(i);
            int cx = x + col * (cardW + gap);
            int cy = top + row * (cardH + gap);
            boolean hover = inside(mx, my, cx, cy, cardW, cardH);
            RoundedDrawing.fill(g, cx, cy, cardW, cardH, 13, hover ? SURFACE_HOVER : SURFACE);
            g.drawString(font, "ⓘ", cx + 15, cy + 18, MUTED, false);
            drawSwitch(g, cx + cardW - 64, cy + 17, tile.enabled);
            g.drawString(font, "⋮", cx + cardW - 25, cy + 17, MUTED, false);
            g.drawString(font, tile.name, cx + 16, cy + cardH - 31, tile.enabled ? TEXT : MUTED, false);
            g.drawString(font, tile.pinned ? "◆" : " ", cx + cardW - 58, cy + cardH - 31, MUTED, false);
            g.drawString(font, tile.favorite ? "★" : "☆", cx + cardW - 32, cy + cardH - 31,
                    tile.favorite ? STAR : MUTED, false);
            col++;
            if (col == columns) { col = 0; row++; }
        }
    }

    private void renderRows(GuiGraphics g, int x, int top, int availableWidth, int mx, int my) {
        int rowH = 76;
        List<Tile> visible = visibleTiles();
        for (int i = scroll; i < visible.size(); i++) {
            Tile tile = visible.get(i);
            int yy = top + (i - scroll) * (rowH + 8);
            boolean hover = inside(mx, my, x, yy, availableWidth, rowH);
            RoundedDrawing.fill(g, x, yy, availableWidth, rowH, 12, hover ? SURFACE_HOVER : SURFACE);
            g.drawString(font, "ⓘ", x + 17, yy + 28, MUTED, false);
            g.drawString(font, tile.name, x + 48, yy + 27, tile.enabled ? TEXT : MUTED, false);
            String detail = tile.detail.isEmpty() ? "Settings: default  •  Configure module options" : tile.detail;
            g.drawString(font, detail, x + 250, yy + 27, MUTED, false);
            if (tile.pinned) g.drawString(font, "◆", x + availableWidth - 166, yy + 27, TEXT, false);
            g.drawString(font, tile.favorite ? "★" : "☆", x + availableWidth - 142, yy + 27,
                    tile.favorite ? STAR : MUTED, false);
            drawSwitch(g, x + availableWidth - 96, yy + 21, tile.enabled);
            g.drawString(font, "⋮", x + availableWidth - 25, yy + 27, MUTED, false);
        }
    }

    private void drawSwitch(GuiGraphics g, int x, int y, boolean on) {
        RoundedDrawing.fill(g, x, y, 40, 22, 11, on ? ACCENT : 0xFF292B31);
        RoundedDrawing.fill(g, x + (on ? 21 : 3), y + 3, 16, 16, 8, 0xFFF5F5F7);
    }

    private List<Tile> visibleTiles() {
        return tiles.stream()
                .filter(t -> t.group.equals(category))
                .filter(t -> search.isBlank() || t.name.toLowerCase().contains(search.toLowerCase()))
                .toList();
    }

    private static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int pw = Math.min(1160, width - 36);
        int ph = Math.min(680, height - 36);
        int x = (width - pw) / 2;
        int y = (height - ph) / 2;
        int navY = y + 55;
        int navX = x + 22;
        for (String tab : MAIN_TABS) {
            int w = font.width(tab) + 24;
            if (inside(mouseX, mouseY, navX - 8, navY - 5, w, 28)) {
                mainTab = tab;
                scroll = 0;
                return true;
            }
            navX += font.width(tab) + 34;
        }
        int catY = y + 105;
        int catX = x + 16;
        for (String cat : CATEGORIES) {
            int w = font.width(cat) + 38;
            if (inside(mouseX, mouseY, catX, catY - 6, w, 27)) {
                category = cat;
                scroll = 0;
                return true;
            }
            catX += w + 0;
        }

        int bodyTop = y + 146;
        int bodyX = x + 12;
        int bodyW = pw - 24;
        List<Tile> visible = visibleTiles();
        if (category.equals("Render") || listLayout) {
            for (int i = scroll; i < visible.size(); i++) {
                int yy = bodyTop + (i - scroll) * 84;
                if (inside(mouseX, mouseY, bodyX, yy, bodyW, 76)) {
                    Tile t = visible.get(i);
                    if (mouseX > bodyX + bodyW - 112 && mouseX < bodyX + bodyW - 35) t.enabled = !t.enabled;
                    else if (mouseX > bodyX + bodyW - 155 && mouseX < bodyX + bodyW - 112) t.favorite = !t.favorite;
                    else t.detail = t.detail.isEmpty() ? "Options panel opened" : "";
                    return true;
                }
            }
        } else {
            int gap = 12;
            int columns = bodyW >= 850 ? 4 : bodyW >= 560 ? 3 : 2;
            int cardW = (bodyW - gap * (columns - 1)) / columns;
            int cardH = 164;
            for (int i = scroll; i < visible.size(); i++) {
                int col = (i - scroll) % columns;
                int row = (i - scroll) / columns;
                int cx = bodyX + col * (cardW + gap);
                int cy = bodyTop + row * (cardH + gap);
                if (inside(mouseX, mouseY, cx, cy, cardW, cardH)) {
                    Tile t = visible.get(i);
                    if (mouseY < cy + 48 && mouseX > cx + cardW - 78) t.enabled = !t.enabled;
                    else if (mouseY > cy + cardH - 48 && mouseX > cx + cardW - 48) t.favorite = !t.favorite;
                    else if (mouseY > cy + cardH - 48 && mouseX > cx + cardW - 78) t.pinned = !t.pinned;
                    else t.detail = t.detail.isEmpty() ? "Options panel opened" : "";
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int count = visibleTiles().size();
        if (count > 0) scroll = Math.max(0, Math.min(count - 1, scroll - (int) Math.signum(scrollY) * 2));
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static final class Tile {
        private final String group;
        private final String name;
        private boolean enabled;
        private boolean favorite;
        private boolean pinned;
        private String detail = "";

        private Tile(String group, String name) {
            this.group = group;
            this.name = name;
        }
    }
}
