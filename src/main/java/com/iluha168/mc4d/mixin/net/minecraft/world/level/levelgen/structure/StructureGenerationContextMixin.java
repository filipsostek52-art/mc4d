package com.iluha168.mc4d.mixin.net.minecraft.world.level.levelgen.structure;

import com.iluha168.mc4d.api.net.minecraft.world.level.ChunkPos4;
import com.iluha168.mc4d.api.net.minecraft.world.level.levelgen.WorldgenRandom4;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Structure.GenerationContext.class)
abstract class StructureGenerationContextMixin {

    @Redirect(
        method = "makeRandom(JLnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/WorldgenRandom;",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/levelgen/WorldgenRandom;setLargeFeatureSeed(JII)V"
        ),
        require = 1
    )
    private static void mc4d$setLargeFeatureSeed(
        WorldgenRandom random,
        long seed,
        int chunkX,
        int chunkZ,
        @Local(argsOnly = true) ChunkPos chunkPos
    ) {
        ((WorldgenRandom4) random).setLargeFeatureSeed(
            seed,
            chunkX,
            chunkZ,
            ChunkPos4.as(chunkPos).w()
        );
    }
}
