package com.nova.client.mixin;

import com.nova.client.NovaClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Shadow public abstract void render(DrawContext context, float tickCounter);

    @Inject(method = "render", at = @At("TAIL"))
    private void nova$renderHud(DrawContext g, float tickCounter, CallbackInfo ci) {
        var c = NovaClient.CONFIG;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        int a = c.background ? (c.alpha & 255) << 24 : 0;
        int bg = a | 0x171020;
        int fg = 0xFFF2E9FF;
        int x = c.x, y = c.y;
        int line = 11;

        if (c.brand || c.stats || c.server || c.coordinates) {
            int width = 250;
            g.fill(x - 4, y - 4, x + width, y + 70, bg);

            if (c.brand) {
                g.drawText(mc.textRenderer, Text.literal("✦ NOVA CLIENT"), x, y, 0xFFCE8CFF, true);
                y += line;
            }

            if (c.stats) {
                int ping = -1;
                if (mc.getNetworkHandler() != null) {
                    PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                    if (e != null) ping = e.getLatency();
                }

                String time = LocalTime.now(ZoneId.of("Europe/Istanbul"))
                    .format(DateTimeFormatter.ofPattern("HH:mm:ss"));

                g.drawText(mc.textRenderer,
                    Text.literal("FPS " + mc.getCurrentFps() + "  |  Ping "
                    + (ping < 0 ? "N/A" : ping + "ms") + "  |  TR " + time),
                    x, y, fg, false);
                y += line;
            }

            if (c.coordinates) {
                BlockPos p = mc.player.getBlockPos();
                g.drawText(mc.textRenderer,
                    Text.literal("XYZ  " + p.getX() + " / " + p.getY() + " / " + p.getZ()),
                    x, y, fg, false);
                y += line;
            }

            if (c.server) {
                String ip = mc.getCurrentServerEntry() == null
                    ? "Singleplayer" : mc.getCurrentServerEntry().address;
                int players = mc.getNetworkHandler() == null
                    ? 1 : mc.getNetworkHandler().getPlayerList().size();

                g.drawText(mc.textRenderer,
                    Text.literal("SERVER " + ip + "  |  ONLINE " + players + "  |  TPS N/A"),
                    x, y, fg, false);
                y += line;
            }
        }

        int bottom = g.getScaledWindowHeight() - 58;

        if (c.armor) {
            int ax = 8, ay = bottom - 78;
            g.fill(ax - 3, ay - 3, ax + 24, ay + 74, bg);

            EquipmentSlot[] slots = {
                EquipmentSlot.HEAD,
                EquipmentSlot.CHEST,
                EquipmentSlot.LEGS,
                EquipmentSlot.FEET
            };

            for (int i = 0; i < slots.length; i++) {
                ItemStack s = mc.player.getEquippedStack(slots[i]);
                g.drawItem(s, ax, ay + i * 18);

                if (!s.isEmpty()) {
                    int durability = s.getMaxDamage() <= 0 ? 100
                        : Math.max(0, 100 - (int)(100.0 * s.getDamage() / s.getMaxDamage()));

                    g.drawText(mc.textRenderer,
                        Text.literal(durability + "%"),
                        ax + 18, ay + i * 18 + 5, fg, true);
                }
            }
        }

        if (c.hotbar) {
            int hx = (g.getScaledWindowWidth() - 9 * 20) / 2;
            int hy = g.getScaledWindowHeight() - 24;

            for (int i = 0; i < 9; i++) {
                ItemStack s = mc.player.getInventory().getStack(i);
                int itemX = hx + i * 20;

                g.drawItem(s, itemX + 2, hy);

                if (i == mc.player.getInventory().getSelectedSlot()) {
                    int color = 0xFFCE8CFF;
                    g.fill(itemX, hy - 2, itemX + 20, hy - 1, color);
                    g.fill(itemX, hy + 18, itemX + 20, hy + 19, color);
                    g.fill(itemX, hy - 1, itemX + 1, hy + 18, color);
                    g.fill(itemX + 19, hy - 1, itemX + 20, hy + 18, color);
                }
            }
        }

        if (c.inventory) {
            int ix = g.getScaledWindowWidth() - 126;
            int iy = g.getScaledWindowHeight() - 112;

            g.fill(ix - 4, iy - 4, ix + 122, iy + 108, bg);
            g.drawText(mc.textRenderer, Text.literal("INVENTORY"),
                ix, iy - 1, 0xFFCE8CFF, true);

            for (int i = 0; i < 27; i++) {
                ItemStack s = mc.player.getInventory().getStack(i + 9);
                int col = i % 9;
                int row = i / 9;
                g.drawItem(s, ix + col * 13, iy + 12 + row * 17);
            }
        }

        if (c.spotify) {
            int sx = g.getScaledWindowWidth() - 168;
            int sy = g.getScaledWindowHeight() - 142;

            g.fill(sx - 4, sy - 4, sx + 164, sy + 23, bg);
            g.drawText(mc.textRenderer,
                Text.literal("♫ Spotify: bağlantı gerekli"),
                sx, sy + 3, fg, false);
        }

        if (c.watcher) {
            g.fill(x - 4, 82, x + 175, 101, bg);
            g.drawText(mc.textRenderer,
                Text.literal("◉ Yetkili izleme: Bilinmiyor"),
                x, 87, 0xFFFFD38A, false);
        }
    }
}
