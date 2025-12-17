package azizkhan314.technocraft.datagen;

import azizkhan314.technocraft.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;
import azizkhan314.technocraft.blocks.ModBlocks;
import java.util.concurrent.CompletableFuture;

public class BlockLootTableProvider extends FabricBlockLootTableProvider {
    protected BlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        drops(ModBlocks.URANIUM_ORE, ModItems.UNSTABLE_URANIUM);
        dropsWithSilkTouch(ModBlocks.URANIUM_ORE);
    }
}
