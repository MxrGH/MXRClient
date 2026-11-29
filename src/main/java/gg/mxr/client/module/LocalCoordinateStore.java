package gg.mxr.client.module;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import gg.mxr.client.MXRClient;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.loading.FMLPaths;

/** Persists local coordinate notes and markers; never sends data to a server. */
public final class LocalCoordinateStore {
    private static final Path DIRECTORY = FMLPaths.CONFIGDIR.get().resolve("mxrclient");
    private LocalCoordinateStore() {}

    public static void capture(String kind, String filename, String label) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null || minecraft.level == null) return;
        BlockPos position = player.blockPosition();
        String dimension = minecraft.level.dimension().toString();
        String line = Instant.now() + " | " + label + " | " + dimension + " | "
            + position.getX() + ", " + position.getY() + ", " + position.getZ()
            + System.lineSeparator();
        try {
            Files.createDirectories(DIRECTORY);
            Path file = DIRECTORY.resolve(filename).normalize();
            if (!file.startsWith(DIRECTORY.normalize())) throw new IOException("Invalid local data path");
            Files.writeString(file, line, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            MXRClient.LOGGER.info("Saved local {} coordinate to {}", kind, file);
        } catch (IOException exception) {
            MXRClient.LOGGER.warn("Could not save local {} coordinate.", kind, exception);
        }
    }

    public static void exportWaypoints() {
        Path source = DIRECTORY.resolve("waypoints.txt");
        Path target = DIRECTORY.resolve("waypoints-share.txt");
        try {
            Files.createDirectories(DIRECTORY);
            if (Files.exists(source)) Files.copy(source, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            else Files.writeString(target, "# No waypoints have been saved yet.\n", StandardCharsets.UTF_8);
            MXRClient.LOGGER.info("Exported local waypoints to {}", target);
        } catch (IOException exception) {
            MXRClient.LOGGER.warn("Could not export local waypoints.", exception);
        }
    }
}
