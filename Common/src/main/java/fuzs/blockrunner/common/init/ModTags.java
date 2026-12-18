package fuzs.blockrunner.common.init;

import fuzs.blockrunner.common.BlockRunner;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> VERY_SLOW_BLOCKS_BLOCK_TAG = register("very_slow_blocks");
        public static final TagKey<Block> SLOW_BLOCKS_BLOCK_TAG = register("slow_blocks");
        public static final TagKey<Block> SLIGHTLY_SLOW_BLOCKS_BLOCK_TAG = register("slightly_slow_blocks");
        public static final TagKey<Block> SLIGHTLY_QUICK_BLOCKS_BLOCK_TAG = register("slightly_quick_blocks");
        public static final TagKey<Block> QUICK_BLOCKS_BLOCK_TAG = register("quick_blocks");
        public static final TagKey<Block> VERY_QUICK_BLOCKS_BLOCK_TAG = register("very_quick_blocks");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, BlockRunner.id(name));
        }
    }
}
