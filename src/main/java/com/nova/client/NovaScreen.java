package com.nova.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class NovaScreen extends Screen {
    private int page = 0;

    public NovaScreen() {
        super(Text.literal("NOVA CLIENT"));
    }

    @Override
    protected void init() {
        clearChildren();
        int left = width / 2 - 150;
        int top = height / 2 - 105;

        String[] pages = {"HUD", "Display", "About"};

        for (int i = 0; i < pages.length; i++) {
            final int p = i;
            addDrawableChild(ButtonWidget.builder(
                Text.literal(pages[i]),
                b -> {
                    page = p;
                    clearAndInit();
                }
            ).dimensions(left + i * 101, top, 96, 20).build());
        }

        if (page == 0) {
            addToggle("NOVA adı", 0, top + 30,
                () -> NovaClient.CONFIG.brand = !NovaClient.CONFIG.brand,
                NovaClient.CONFIG.brand);

            addToggle("FPS / Ping / Türkiye saati", 1, top + 54,
                () -> NovaClient.CONFIG.stats = !NovaClient.CONFIG.stats,
                NovaClient.CONFIG.stats);

            addToggle("Sunucu / Online / TPS", 2, top + 78,
                () -> NovaClient.CONFIG.server = !NovaClient.CONFIG.server,
                NovaClient.CONFIG.server);

            addToggle("Koordinatlar", 3, top + 102,
                () -> NovaClient.CONFIG.coordinates = !NovaClient.CONFIG.coordinates,
                NovaClient.CONFIG.coordinates);

            addToggle("Zırh paneli", 4, top + 126,
                () -> NovaClient.CONFIG.armor = !NovaClient.CONFIG.armor,
                NovaClient.CONFIG.armor);

            addToggle("9 slot hotbar", 5, top + 150,
                () -> NovaClient.CONFIG.hotbar = !NovaClient.CONFIG.hotbar,
                NovaClient.CONFIG.hotbar);

            addToggle("Envanter paneli", 6, top + 174,
                () -> NovaClient.CONFIG.inventory = !NovaClient.CONFIG.inventory,
                NovaClient.CONFIG.inventory);

            addToggle("Spotify paneli", 7, top + 198,
                () -> NovaClient.CONFIG.spotify = !NovaClient.CONFIG.spotify,
                NovaClient.CONFIG.spotify);

            addToggle("Yetkili izleme göstergesi", 8, top + 222,
                () -> NovaClient.CONFIG.watcher = !NovaClient.CONFIG.watcher,
                NovaClient.CONFIG.watcher);

        } else if (page == 1) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal("Arka plan: " + (NovaClient.CONFIG.background ? "Açık" : "Kapalı")),
                b -> {
                    NovaClient.CONFIG.background = !NovaClient.CONFIG.background;
                    clearAndInit();
                }
            ).dimensions(left, top + 35, 190, 20).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Şeffaflık: " + NovaClient.CONFIG.alpha),
                b -> {
                    NovaClient.CONFIG.alpha = NovaClient.CONFIG.alpha >= 240
                        ? 40 : NovaClient.CONFIG.alpha + 40;
                    clearAndInit();
                }
            ).dimensions(left, top + 62, 190, 20).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD boyutu: " + NovaClient.CONFIG.scale + "%"),
                b -> {
                    NovaClient.CONFIG.scale = NovaClient.CONFIG.scale >= 125
                        ? 75 : NovaClient.CONFIG.scale + 25;
                    clearAndInit();
                }
            ).dimensions(left, top + 89, 190, 20).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD konumunu sıfırla"),
                b -> {
                    NovaClient.CONFIG.x = 8;
                    NovaClient.CONFIG.y = 8;
                }
            ).dimensions(left, top + 116, 190, 20).build());

        } else {
            addDrawableChild(ButtonWidget.builder(
                Text.literal("Right Shift: Menüyü aç/kapat"),
                b -> {}
            ).dimensions(left, top + 40, 220, 20).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("NOVA CLIENT 0.3.0"),
                b -> {}
            ).dimensions(left, top + 68, 220, 20).build());
        }

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Kapat"),
            b -> close()
        ).dimensions(left + 204, top + 222, 96, 20).build());
    }

    private void addToggle(String label, int id, int y,
                           Runnable action, boolean enabled) {
        int left = width / 2 - 150;

        addDrawableChild(ButtonWidget.builder(
            Text.literal(label + ": " + (enabled ? "AÇIK" : "KAPALI")),
            b -> {
                action.run();
                clearAndInit();
            }
        ).dimensions(left + (id % 2) * 153, y, 147, 20).build());
    }

    @Override
    public void render(DrawContext g, int mouseX, int mouseY, float delta) {
        // Blur çağrısı yok: yalnızca düz arka plan çizilir.
        g.fill(0, 0, width, height, 0x99000000);

        int l = width / 2 - 160;
        int t = height / 2 - 115;

        g.fill(l, t, l + 320, t + 260, 0xEE120D1C);
        g.fill(l, t, l + 320, t + 3, 0xFFB65CFF);

        g.drawCenteredTextWithShadow(
            textRenderer,
            "N O V A   C L I E N T",
            width / 2,
            t + 8,
            0xFFE2B6FF
        );

        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
