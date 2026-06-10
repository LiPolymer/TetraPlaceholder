package ink.lipoly.modding.tetra.block

import ink.lipoly.modding.tetra.Tetra
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.neoforged.neoforge.registries.DeferredRegister

// THIS LINE IS REQUIRED FOR USING PROPERTY DELEGATES
import thedarkcolour.kotlinforforge.neoforge.forge.getValue

object ModBlocks {
    val REGISTRY: DeferredRegister.Blocks = DeferredRegister.createBlocks(Tetra.ID)
    // If you get an "overload resolution ambiguity" error, include the arrow at the start of the closure.
    val FakeGeode: Block by REGISTRY.register("block_geode") { ->
        Block(BlockBehaviour.Properties.of().strength(3.0f))
    }
}
