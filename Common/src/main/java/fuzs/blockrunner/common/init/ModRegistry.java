package fuzs.blockrunner.common.init;

import fuzs.blockrunner.common.BlockRunner;
import fuzs.blockrunner.common.world.level.block.data.BlockSpeed;
import fuzs.multiloaderdataextensions.common.api.v2.DataMapRegistrar;
import fuzs.multiloaderdataextensions.common.api.v2.DataMapToken;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;

public class ModRegistry {
    public static final DataMapToken<Block, BlockSpeed> BLOCK_SPEED_DATA_MAP_TYPE = DataMapRegistrar.register(
            BlockRunner.id("block_speeds"),
            Registries.BLOCK,
            BlockSpeed.CODEC,
            BlockSpeed.SPEED_CODEC,
            true);

    public static void bootstrap() {
        // NO-OP
    }
}
