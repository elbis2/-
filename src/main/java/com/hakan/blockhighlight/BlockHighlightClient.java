package com.hakan.blockhighlight;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.level.block.state.BlockState;
import org.lwjgl.glfw.GLFW;

public class BlockHighlightClient implements ClientModInitializer {
    private static boolean enabled = true;
    private static KeyMapping toggleKey;
    private static final int HORIZONTAL_RADIUS = 2;
    private static final int VERTICAL_RADIUS = 1;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.blockvurgulama.toggle",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) enabled = !enabled;
            if (!enabled || client.level == null || client.player == null || client.levelRenderer == null) return;

            // 1.21.11'in yerleşik Gizmos sistemi, her tick için güvenli çizim toplar.
            try (var ignored = client.levelRenderer.startDrawingGizmos()) {
                BlockPos origin = client.player.blockPosition();
                for (int x = -HORIZONTAL_RADIUS; x <= HORIZONTAL_RADIUS; x++) {
                    for (int y = -VERTICAL_RADIUS; y <= VERTICAL_RADIUS; y++) {
                        for (int z = -HORIZONTAL_RADIUS; z <= HORIZONTAL_RADIUS; z++) {
                            BlockPos candidate = origin.offset(x, y, z);
                            BlockState state = client.level.getBlockState(candidate);
                            if (!state.canBeReplaced()) continue;
                            if (findSupport(client, candidate) == null) continue;

                            int color = colorFor(client, candidate, origin);
                            int fill = (color & 0x00FFFFFF) | 0x28000000;
                            Gizmos.cuboid(candidate, new GizmoStyle(color, 2.2f, fill));
                        }
                    }
                }
            }
        });
    }

    private static Direction findSupport(Minecraft client, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockPos neighbour = pos.relative(direction);
            BlockState neighbourState = client.level.getBlockState(neighbour);
            if (!neighbourState.isAir()
                    && neighbourState.getCollisionShape(client.level, neighbour).isEmpty() == false) {
                return direction;
            }
        }
        return null;
    }

    private static int colorFor(Minecraft client, BlockPos pos, BlockPos origin) {
        int dy = pos.getY() - origin.getY();
        if (dy < 0) return 0xFF39E75F; // ayak altı: yeşil

        double lookX = client.player.getLookAngle().x;
        double lookZ = client.player.getLookAngle().z;
        double dx = pos.getX() - origin.getX();
        double dz = pos.getZ() - origin.getZ();
        double dot = lookX * dx + lookZ * dz;
        if (dot > 0.15) return 0xFF28C9FF; // ön: mavi
        double cross = lookX * dz - lookZ * dx;
        if (cross > 0) return 0xFFFFA12B; // bir yan: turuncu
        return 0xFFB66CFF; // diğer yan: mor
    }
}
