package net.felipe.unusual_prehistory.entity.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.UniformInt;

public final class UP2ParticleUtils {
    private UP2ParticleUtils() { }
    public static void queueParticlesOnBlockFaces(ServerLevel level, BlockPos pos, ParticleOptions particle, UniformInt amount) {
        RandomSource random = level.getRandom();
        int count = amount.sample(random);
        for (int i = 0; i < count; i++) {
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + random.nextDouble();
            double z = pos.getZ() + random.nextDouble();
            switch (random.nextInt(6)) {
                case 0 -> x = pos.getX() - 0.02D;
                case 1 -> x = pos.getX() + 1.02D;
                case 2 -> y = pos.getY() - 0.02D;
                case 3 -> y = pos.getY() + 1.02D;
                case 4 -> z = pos.getZ() - 0.02D;
                default -> z = pos.getZ() + 1.02D;
            }
            level.sendParticles(particle, x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }
}
