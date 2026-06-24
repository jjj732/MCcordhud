package com.coordshud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CoordsScreen extends Screen {

    public CoordsScreen() {
        super(Text.literal("Coordinates HUD"));
    }

    @Override
    protected void init() {
        // Close button
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Close"),
            btn -> this.close()
        ).dimensions(this.width / 2 - 50, this.height - 40, 100, 20).build());

        // Copy to clipboard button
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Copy Coords"),
            btn -> copyCoords()
        ).dimensions(this.width / 2 - 50, this.height - 65, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Dim background
        this.renderBackground(context, mouseX, mouseY, delta);

        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;

        if (player == null) {
            context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("No player data available."),
                this.width / 2, this.height / 2, 0xFF5555);
            super.render(context, mouseX, mouseY, delta);
            return;
        }

        // Panel dimensions
        int panelW = 260;
        int panelH = 230;
        int panelX = (this.width - panelW) / 2;
        int panelY = (this.height - panelH) / 2 - 20;

        // Draw panel background
        context.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xCC000000);
        // Panel border
        context.fill(panelX, panelY, panelX + panelW, panelY + 1, 0xFF55FFFF);
        context.fill(panelX, panelY + panelH - 1, panelX + panelW, panelY + panelH, 0xFF55FFFF);
        context.fill(panelX, panelY, panelX + 1, panelY + panelH, 0xFF55FFFF);
        context.fill(panelX + panelW - 1, panelY, panelX + panelW, panelY + panelH, 0xFF55FFFF);

        int cx = panelX + panelW / 2;
        int y = panelY + 10;

        // Title
        context.drawCenteredTextWithShadow(this.textRenderer,
            Text.literal("§b§l✦ Coordinates HUD ✦"), cx, y, 0xFFFFFF);
        y += 18;

        // Divider
        context.fill(panelX + 10, y, panelX + panelW - 10, y + 1, 0xFF555555);
        y += 8;

        double x = player.getX();
        double yPos = player.getY();
        double z = player.getZ();
        BlockPos blockPos = player.getBlockPos();

        World world = player.getWorld();
        String dimension = "Unknown";
        if (world != null) {
            String dimKey = world.getRegistryKey().getValue().toString();
            if (dimKey.contains("overworld")) dimension = "§aOverworld";
            else if (dimKey.contains("the_nether")) dimension = "§cNether";
            else if (dimKey.contains("the_end")) dimension = "§5The End";
            else dimension = "§7" + dimKey;
        }

        // Exact coordinates
        context.drawTextWithShadow(this.textRenderer,
            Text.literal("§7Exact Position:"), panelX + 12, y, 0xAAAAAA);
        y += 12;
        context.drawTextWithShadow(this.textRenderer,
            Text.literal(String.format("§f  X: §e%.4f", x)), panelX + 12, y, 0xFFFFFF);
        y += 11;
        context.drawTextWithShadow(this.textRenderer,
            Text.literal(String.format("§f  Y: §e%.4f", yPos)), panelX + 12, y, 0xFFFFFF);
        y += 11;
        context.drawTextWithShadow(this.textRenderer,
            Text.literal(String.format("§f  Z: §e%.4f", z)), panelX + 12, y, 0xFFFFFF);
        y += 16;

        // Block position
        context.drawTextWithShadow(this.textRenderer,
            Text.literal("§7Block Position:"), panelX + 12, y, 0xAAAAAA);
        y += 12;
        context.drawTextWithShadow(this.textRenderer,
            Text.literal(String.format("§f  X: §a%d  §fY: §a%d  §fZ: §a%d",
                blockPos.getX(), blockPos.getY(), blockPos.getZ())),
            panelX + 12, y, 0xFFFFFF);
        y += 16;

        // Chunk position
        int chunkX = blockPos.getX() >> 4;
        int chunkZ = blockPos.getZ() >> 4;
        context.drawTextWithShadow(this.textRenderer,
            Text.literal(String.format("§7Chunk: §d%d, %d", chunkX, chunkZ)),
            panelX + 12, y, 0xFFFFFF);
        y += 14;

        // Nether portal coords
        context.drawTextWithShadow(this.textRenderer,
            Text.literal(String.format("§7Nether Portal: §c%.1f, %.1f",
                x / 8.0, z / 8.0)),
            panelX + 12, y, 0xFFFFFF);
        y += 14;

        // Facing direction
        String facing = getFacing(player.getYaw());
        context.drawTextWithShadow(this.textRenderer,
            Text.literal("§7Facing: §f" + facing
                + String.format(" §8(%.1f°)", player.getYaw())),
            panelX + 12, y, 0xFFFFFF);
        y += 14;

        // Dimension
        context.drawTextWithShadow(this.textRenderer,
            Text.literal("§7Dimension: " + dimension),
            panelX + 12, y, 0xFFFFFF);
        y += 14;

        // Biome
        if (world != null) {
            var biome = world.getBiome(blockPos);
            String biomeName = biome.getKey()
                .map(k -> k.getValue().getPath().replace("_", " "))
                .orElse("Unknown");
            biomeName = capitalize(biomeName);
            context.drawTextWithShadow(this.textRenderer,
                Text.literal("§7Biome: §b" + biomeName),
                panelX + 12, y, 0xFFFFFF);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    private void copyCoords() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;
        double x = client.player.getX();
        double y = client.player.getY();
        double z = client.player.getZ();
        String text = String.format("X: %.2f, Y: %.2f, Z: %.2f", x, y, z);
        client.keyboard.setClipboard(text);
    }

    private String getFacing(float yaw) {
        yaw = yaw % 360;
        if (yaw < 0) yaw += 360;
        if (yaw < 22.5 || yaw >= 337.5) return "§fSouth (-Z) §8▼";
        if (yaw < 67.5) return "§fSouth-West §8◣";
        if (yaw < 112.5) return "§fWest (-X) §8◄";
        if (yaw < 157.5) return "§fNorth-West §8◤";
        if (yaw < 202.5) return "§fNorth (+Z) §8▲";
        if (yaw < 247.5) return "§fNorth-East §8◥";
        if (yaw < 292.5) return "§fEast (+X) §8►";
        return "§fSouth-East §8◢";
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty()) sb.append(Character.toUpperCase(w.charAt(0)))
                .append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    @Override
    public boolean shouldPause() {
        return false; // Don't pause the game
    }
}
