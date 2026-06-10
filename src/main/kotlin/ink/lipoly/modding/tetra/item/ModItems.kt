package ink.lipoly.modding.tetra.item

import ink.lipoly.modding.tetra.Tetra
import ink.lipoly.modding.tetra.block.ModBlocks
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.neoforged.neoforge.registries.DeferredRegister

// THIS LINE IS REQUIRED FOR USING PROPERTY DELEGATES
import thedarkcolour.kotlinforforge.neoforge.forge.getValue

object ModItems {
    val REGISTRY: DeferredRegister.Items = DeferredRegister.createItems(Tetra.ID)

    val FakeGeode by REGISTRY.register("block_geode") { ->
        BlockItem(ModBlocks.FakeGeode, Item.Properties())
    }
}
